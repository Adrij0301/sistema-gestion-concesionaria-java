package dao;

import database.conexion;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelos.Administrador;
import modelos.Venta;

public class DAO_Ventas extends conexion implements I_Venta {

    private String ultimoError = "";

    public String getUltimoError() {
        return ultimoError;
    }

    @Override
    public void createVentas(Venta venta, Administrador administrador) {

        boolean guardada = registrarVenta(
                venta,
                administrador
        );

        if (guardada) {
            JOptionPane.showMessageDialog(
                    null,
                    "Venta registrada correctamente.",
                    "Venta completada",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            JOptionPane.showMessageDialog(
                    null,
                    ultimoError,
                    "No se pudo registrar la venta",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public boolean registrarVenta(
            Venta venta,
            Administrador administrador
    ) {

        ultimoError = "";

        Connection conn = null;

        try {
            validarDatosVenta(
                    venta,
                    administrador
            );

            conectar();

            conn = conexion;
            conn.setAutoCommit(false);

            validarDireccionDelCliente(
                    conn,
                    venta.getId_direccion(),
                    venta.getId_cliente()
            );

            validarTarjetaDelCliente(
                    conn,
                    venta.getId_tarjeta(),
                    venta.getId_cliente()
            );

            BigDecimal precioAuto;
            int stockDisponible;

            String sqlConsultarInventario = """
                    SELECT
                        autos.precio,
                        almacen.cantidad
                    FROM autos
                    INNER JOIN almacen
                        ON autos.id = almacen.id_auto
                    WHERE autos.id = ?
                    FOR UPDATE
                    """;

            try (
                    PreparedStatement psInventario
                    = conn.prepareStatement(
                            sqlConsultarInventario
                    )) {

                        psInventario.setInt(
                                1,
                                venta.getId_auto()
                        );

                        try (
                                ResultSet rs
                                = psInventario.executeQuery()) {

                            if (!rs.next()) {
                                throw new VentaException(
                                        "El automóvil seleccionado no existe "
                                        + "o no tiene un registro de inventario."
                                );
                            }

                            precioAuto
                                    = rs.getBigDecimal("precio");

                            stockDisponible
                                    = rs.getInt("cantidad");
                        }
                    }

                    if (precioAuto == null
                            || precioAuto.compareTo(BigDecimal.ZERO) <= 0) {

                        throw new VentaException(
                                "El automóvil seleccionado no tiene "
                                + "un precio válido."
                        );
                    }

                    if (stockDisponible <= 0) {
                        throw new VentaException(
                                "El automóvil seleccionado no tiene "
                                + "unidades disponibles."
                        );
                    }

                    if (venta.getCantidad() > stockDisponible) {
                        throw new VentaException(
                                "La cantidad solicitada supera el inventario.\n"
                                + "Unidades disponibles: "
                                + stockDisponible
                        );
                    }

                    BigDecimal subtotal = precioAuto
                            .multiply(
                                    BigDecimal.valueOf(
                                            venta.getCantidad()
                                    )
                            )
                            .setScale(
                                    2,
                                    RoundingMode.HALF_UP
                            );

                    int idVenta;

                    String sqlVenta = """
                    INSERT INTO ventas(
                        id_administrador,
                        id_cliente,
                        id_auto,
                        cantidad,
                        subtotal,
                        id_direccion,
                        id_tarjeta
                    )
                    VALUES (?, ?, ?, ?, ?, ?, ?)
                    """;

                    try (
                            PreparedStatement psVenta
                            = conn.prepareStatement(
                                    sqlVenta,
                                    Statement.RETURN_GENERATED_KEYS
                            )) {

                                psVenta.setInt(
                                        1,
                                        administrador.getId()
                                );

                                psVenta.setInt(
                                        2,
                                        venta.getId_cliente()
                                );

                                psVenta.setInt(
                                        3,
                                        venta.getId_auto()
                                );

                                psVenta.setInt(
                                        4,
                                        venta.getCantidad()
                                );

                                psVenta.setBigDecimal(
                                        5,
                                        subtotal
                                );

                                psVenta.setInt(
                                        6,
                                        venta.getId_direccion()
                                );

                                psVenta.setInt(
                                        7,
                                        venta.getId_tarjeta()
                                );

                                int filasVenta
                                        = psVenta.executeUpdate();

                                if (filasVenta == 0) {
                                    throw new SQLException(
                                            "MySQL no insertó la venta."
                                    );
                                }

                                try (
                                        ResultSet claves
                                        = psVenta.getGeneratedKeys()) {

                                    if (!claves.next()) {
                                        throw new SQLException(
                                                "No se pudo obtener el ID "
                                                + "de la venta."
                                        );
                                    }

                                    idVenta = claves.getInt(1);
                                }
                            }

                            String sqlActualizarStock = """
                    UPDATE almacen
                    SET cantidad = cantidad - ?
                    WHERE id_auto = ?
                      AND cantidad >= ?
                    """;

                            try (
                                    PreparedStatement psStock
                                    = conn.prepareStatement(
                                            sqlActualizarStock
                                    )) {

                                        psStock.setInt(
                                                1,
                                                venta.getCantidad()
                                        );

                                        psStock.setInt(
                                                2,
                                                venta.getId_auto()
                                        );

                                        psStock.setInt(
                                                3,
                                                venta.getCantidad()
                                        );

                                        int filasStock
                                                = psStock.executeUpdate();

                                        if (filasStock == 0) {
                                            throw new VentaException(
                                                    "El inventario cambió antes de completar "
                                                    + "la venta. Vuelve a intentarlo."
                                            );
                                        }
                                    }

                                    String sqlRegistro = """
                    INSERT INTO registro(
                        id_administrador,
                        accion,
                        id_ventas
                    )
                    VALUES (?, ?, ?)
                    """;

                                    try (
                                            PreparedStatement psRegistro
                                            = conn.prepareStatement(
                                                    sqlRegistro
                                            )) {

                                                psRegistro.setInt(
                                                        1,
                                                        administrador.getId()
                                                );

                                                psRegistro.setString(
                                                        2,
                                                        "Creó una venta"
                                                );

                                                psRegistro.setInt(
                                                        3,
                                                        idVenta
                                                );

                                                int filasRegistro
                                                        = psRegistro.executeUpdate();

                                                if (filasRegistro == 0) {
                                                    throw new SQLException(
                                                            "No se pudo crear el registro "
                                                            + "de la venta."
                                                    );
                                                }
                                            }

                                            conn.commit();

                                            venta.setId(idVenta);

                                            venta.setId_administrador(
                                                    administrador.getId()
                                            );

                                            venta.setSubtotal(
                                                    subtotal.floatValue()
                                            );

                                            return true;

        } catch (VentaException e) {

            rollbackSilencioso(conn);

            ultimoError = e.getMessage();

            return false;

        } catch (SQLException e) {

            rollbackSilencioso(conn);

            ultimoError
                    = "Ocurrió un error en la base de datos "
                    + "y la venta no fue registrada.";

            e.printStackTrace();

            return false;

        } catch (Exception e) {

            rollbackSilencioso(conn);

            ultimoError
                    = "Ocurrió un error inesperado "
                    + "y la venta no fue registrada.";

            e.printStackTrace();

            return false;

        } finally {

            if (conn != null) {
                try {
                    if (!conn.isClosed()) {
                        conn.setAutoCommit(true);
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }

            try {
                cerrar();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    private void validarDatosVenta(
            Venta venta,
            Administrador administrador
    ) throws VentaException {

        if (venta == null) {
            throw new VentaException(
                    "No se recibieron los datos de la venta."
            );
        }

        if (administrador == null
                || administrador.getId() <= 0) {

            throw new VentaException(
                    "No se pudo identificar al administrador."
            );
        }

        if (venta.getId_cliente() <= 0) {
            throw new VentaException(
                    "Selecciona un cliente válido."
            );
        }

        if (venta.getId_auto() <= 0) {
            throw new VentaException(
                    "Selecciona un automóvil válido."
            );
        }

        if (venta.getId_direccion() <= 0) {
            throw new VentaException(
                    "Selecciona una dirección válida."
            );
        }

        if (venta.getId_tarjeta() <= 0) {
            throw new VentaException(
                    "Selecciona una tarjeta válida."
            );
        }

        if (venta.getCantidad() <= 0) {
            throw new VentaException(
                    "La cantidad debe ser mayor que cero."
            );
        }
    }

    private void validarDireccionDelCliente(
            Connection conn,
            int idDireccion,
            int idCliente
    ) throws SQLException, VentaException {

        String sql = """
                SELECT id
                FROM direcciones
                WHERE id = ?
                  AND id_cliente = ?
                """;

        try (
                PreparedStatement ps
                = conn.prepareStatement(sql)) {

            ps.setInt(1, idDireccion);
            ps.setInt(2, idCliente);

            try (ResultSet rs = ps.executeQuery()) {

                if (!rs.next()) {
                    throw new VentaException(
                            "La dirección seleccionada no pertenece "
                            + "al cliente."
                    );
                }
            }
        }
    }

    private void validarTarjetaDelCliente(
            Connection conn,
            int idTarjeta,
            int idCliente
    ) throws SQLException, VentaException {

        String sql = """
                SELECT id
                FROM tarjetas
                WHERE id = ?
                  AND id_cliente = ?
                """;

        try (
                PreparedStatement ps
                = conn.prepareStatement(sql)) {

            ps.setInt(1, idTarjeta);
            ps.setInt(2, idCliente);

            try (ResultSet rs = ps.executeQuery()) {

                if (!rs.next()) {
                    throw new VentaException(
                            "La tarjeta seleccionada no pertenece "
                            + "al cliente."
                    );
                }
            }
        }
    }

    private void rollbackSilencioso(
            Connection conn
    ) {

        if (conn == null) {
            return;
        }

        try {
            if (!conn.isClosed()) {
                conn.rollback();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public DefaultTableModel tablaVentas() {

        DefaultTableModel modelo
                = new DefaultTableModel(
                        new Object[]{
                            "ID",
                            "Administrador",
                            "Cliente",
                            "Calle",
                            "No. Tarjeta",
                            "Marca",
                            "Cantidad",
                            "Subtotal"
                        },
                        0
                ) {
            @Override
            public boolean isCellEditable(
                    int row,
                    int column
            ) {
                return false;
            }
        };

        String sql = """
                SELECT
                    ventas.id,
                    administrador.nombre
                        AS administrador,
                    cliente.nombre
                        AS cliente,
                    direcciones.calle,
                    CASE
                        WHEN tarjetas.noTarjeta IS NULL
                            THEN 'Sin tarjeta'
                        ELSE CONCAT(
                            '**** **** **** ',
                            RIGHT(
                                REPLACE(
                                    REPLACE(
                                        tarjetas.noTarjeta,
                                        ' ',
                                        ''
                                    ),
                                    '-',
                                    ''
                                ),
                                4
                            )
                        )
                    END AS tarjeta_oculta,
                    autos.marca,
                    ventas.cantidad,
                    ventas.subtotal
                FROM ventas
                LEFT JOIN administrador
                    ON ventas.id_administrador =
                       administrador.id
                LEFT JOIN cliente
                    ON ventas.id_cliente =
                       cliente.id
                LEFT JOIN direcciones
                    ON ventas.id_direccion =
                       direcciones.id
                LEFT JOIN tarjetas
                    ON ventas.id_tarjeta =
                       tarjetas.id
                LEFT JOIN autos
                    ON ventas.id_auto =
                       autos.id
                ORDER BY ventas.fecha DESC,
                         ventas.id DESC
                """;

        try {
            conectar();

            try (
                    PreparedStatement ps
                    = conexion.prepareStatement(sql); ResultSet rs
                    = ps.executeQuery()) {

                while (rs.next()) {

                    BigDecimal subtotal
                            = rs.getBigDecimal("subtotal");

                    String subtotalTexto
                            = subtotal == null
                                    ? "0.00"
                                    : subtotal
                                            .setScale(
                                                    2,
                                                    RoundingMode.HALF_UP
                                            )
                                            .toPlainString();

                    modelo.addRow(
                            new Object[]{
                                rs.getInt("id"),
                                rs.getString(
                                        "administrador"
                                ),
                                rs.getString(
                                        "cliente"
                                ),
                                rs.getString(
                                        "calle"
                                ),
                                rs.getString(
                                        "tarjeta_oculta"
                                ),
                                rs.getString(
                                        "marca"
                                ),
                                rs.getInt(
                                        "cantidad"
                                ),
                                subtotalTexto
                            }
                    );
                }
            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "No se pudieron consultar las ventas.",
                    "Error de consulta",
                    JOptionPane.ERROR_MESSAGE
            );

        } finally {

            try {
                cerrar();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return modelo;
    }

    private static class VentaException
            extends Exception {

        public VentaException(String mensaje) {
            super(mensaje);
        }
    }
}
