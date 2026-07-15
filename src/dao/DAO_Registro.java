package dao;

import database.conexion;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelos.Registro;

public class DAO_Registro extends conexion
        implements I_Registro {

    private String ultimoError = "";

    public String getUltimoError() {
        return ultimoError;
    }

    @Override
    public void registroCreateAuto(
            Registro registro
    ) {
        insertarConReferencia(
                registro,
                "id_auto",
                "automóvil"
        );
    }

    @Override
    public void regitroUpdateAuto(
            Registro registro
    ) {
        insertarConReferencia(
                registro,
                "id_auto",
                "automóvil"
        );
    }

    @Override
    public void registroCreateCliente(
            Registro registro
    ) {
        insertarConReferencia(
                registro,
                "id_cliente",
                "cliente"
        );
    }

    @Override
    public void registroUpdateCliente(
            Registro registro
    ) {
        insertarConReferencia(
                registro,
                "id_cliente",
                "cliente"
        );
    }

    @Override
    public void registroCreateVentas(
            Registro registro
    ) {
        insertarConReferencia(
                registro,
                "id_ventas",
                "venta"
        );
    }

    @Override
    public void registroDelete(
            Registro registro
    ) {
        ultimoError = "";

        try {
            validarRegistro(
                    registro,
                    false
            );

            conectar();

            String sql = """
                    INSERT INTO registro(
                        id_administrador,
                        accion
                    )
                    VALUES (?, ?)
                    """;

            try (
                    PreparedStatement ps
                    = conexion.prepareStatement(sql)) {
                ps.setInt(
                        1,
                        registro.getId_administrador()
                );

                ps.setString(
                        2,
                        normalizarAccion(
                                registro.getAccion()
                        )
                );

                int filas
                        = ps.executeUpdate();

                if (filas == 0) {
                    throw new SQLException(
                            "MySQL no insertó el registro."
                    );
                }
            }

        } catch (IllegalArgumentException e) {

            ultimoError = e.getMessage();

            mostrarError();

        } catch (SQLException e) {

            ultimoError
                    = "La operación fue realizada, pero no "
                    + "se pudo guardar su registro.";

            e.printStackTrace();

            mostrarError();

        } catch (Exception e) {

            ultimoError
                    = "Ocurrió un error inesperado al "
                    + "guardar el registro.";

            e.printStackTrace();

            mostrarError();

        } finally {

            cerrarConexion();
        }
    }

    private void insertarConReferencia(
            Registro registro,
            String columnaReferencia,
            String nombreReferencia
    ) {
        ultimoError = "";

        try {
            validarColumnaReferencia(
                    columnaReferencia
            );

            validarRegistro(
                    registro,
                    true
            );

            conectar();

            String sql
                    = "INSERT INTO registro("
                    + "id_administrador, "
                    + "accion, "
                    + columnaReferencia
                    + ") VALUES (?, ?, ?)";

            try (
                    PreparedStatement ps
                    = conexion.prepareStatement(sql)) {
                ps.setInt(
                        1,
                        registro.getId_administrador()
                );

                ps.setString(
                        2,
                        normalizarAccion(
                                registro.getAccion()
                        )
                );

                ps.setInt(
                        3,
                        registro.getId_tabla()
                );

                int filas
                        = ps.executeUpdate();

                if (filas == 0) {
                    throw new SQLException(
                            "MySQL no insertó el registro."
                    );
                }
            }

        } catch (IllegalArgumentException e) {

            ultimoError = e.getMessage();

            mostrarError();

        } catch (SQLException e) {

            ultimoError
                    = "La operación fue realizada, pero no "
                    + "se pudo registrar el "
                    + nombreReferencia
                    + ".";

            e.printStackTrace();

            mostrarError();

        } catch (Exception e) {

            ultimoError
                    = "Ocurrió un error inesperado al "
                    + "guardar el registro.";

            e.printStackTrace();

            mostrarError();

        } finally {

            cerrarConexion();
        }
    }

    @Override
    public DefaultTableModel tablaRegistro() {
        ultimoError = "";

        DefaultTableModel modelo
                = new DefaultTableModel(
                        new Object[]{
                            "ID",
                            "Administrador",
                            "Acción",
                            "Automóvil",
                            "Cliente",
                            "ID Venta",
                            "Fecha"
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
                    registro.id,

                    administrador.nombre
                        AS administrador,

                    registro.accion,

                    COALESCE(
                        NULLIF(
                            TRIM(
                                CONCAT_WS(
                                    ' ',
                                    auto_directo.marca,
                                    auto_directo.modelo
                                )
                            ),
                            ''
                        ),
                        NULLIF(
                            TRIM(
                                CONCAT_WS(
                                    ' ',
                                    auto_venta.marca,
                                    auto_venta.modelo
                                )
                            ),
                            ''
                        ),
                        '—'
                    ) AS auto,

                    COALESCE(
                        NULLIF(
                            TRIM(
                                CONCAT_WS(
                                    ' ',
                                    cliente_directo.nombre,
                                    cliente_directo.apellido
                                )
                            ),
                            ''
                        ),
                        NULLIF(
                            TRIM(
                                CONCAT_WS(
                                    ' ',
                                    cliente_venta.nombre,
                                    cliente_venta.apellido
                                )
                            ),
                            ''
                        ),
                        '—'
                    ) AS cliente,

                    registro.id_ventas
                        AS venta,

                    registro.fecha

                FROM registro

                INNER JOIN administrador
                    ON registro.id_administrador =
                       administrador.id

                LEFT JOIN autos AS auto_directo
                    ON registro.id_auto =
                       auto_directo.id

                LEFT JOIN cliente AS cliente_directo
                    ON registro.id_cliente =
                       cliente_directo.id

                LEFT JOIN ventas
                    ON registro.id_ventas =
                       ventas.id

                LEFT JOIN autos AS auto_venta
                    ON ventas.id_auto =
                       auto_venta.id

                LEFT JOIN cliente AS cliente_venta
                    ON ventas.id_cliente =
                       cliente_venta.id

                ORDER BY
                    registro.fecha DESC,
                    registro.id DESC
                """;

        try {
            conectar();

            try (
                    PreparedStatement ps
                    = conexion.prepareStatement(sql); ResultSet rs
                    = ps.executeQuery()) {
                while (rs.next()) {
                    Object idVenta
                            = rs.getObject("venta");

                    if (idVenta == null) {
                        idVenta = "—";
                    }

                    String fecha
                            = rs.getString("fecha");

                    if (fecha == null
                            || fecha.isBlank()) {

                        fecha = "—";
                    }

                    String accion
                            = rs.getString("accion");

                    if (accion == null
                            || accion.isBlank()) {

                        accion = "—";
                    }

                    modelo.addRow(
                            new Object[]{
                                rs.getInt("id"),
                                valorSeguro(
                                        rs.getString(
                                                "administrador"
                                        )
                                ),
                                accion,
                                valorSeguro(
                                        rs.getString("auto")
                                ),
                                valorSeguro(
                                        rs.getString("cliente")
                                ),
                                idVenta,
                                fecha
                            }
                    );
                }
            }

        } catch (SQLException e) {

            ultimoError
                    = "No se pudo consultar el registro "
                    + "de actividades.";

            e.printStackTrace();

        } catch (Exception e) {

            ultimoError
                    = "Ocurrió un error inesperado al "
                    + "consultar el registro.";

            e.printStackTrace();

        } finally {

            cerrarConexion();
        }

        return modelo;
    }

    private void validarRegistro(
            Registro registro,
            boolean validarReferencia
    ) {
        if (registro == null) {
            throw new IllegalArgumentException(
                    "No se recibieron los datos "
                    + "del registro."
            );
        }

        if (registro.getId_administrador() <= 0) {
            throw new IllegalArgumentException(
                    "El administrador del registro "
                    + "no es válido."
            );
        }

        String accion
                = normalizarAccion(
                        registro.getAccion()
                );

        if (accion.isEmpty()) {
            throw new IllegalArgumentException(
                    "La acción del registro "
                    + "es obligatoria."
            );
        }

        if (accion.length() > 50) {
            throw new IllegalArgumentException(
                    "La descripción de la acción no puede "
                    + "superar 50 caracteres."
            );
        }

        if (validarReferencia
                && registro.getId_tabla() <= 0) {

            throw new IllegalArgumentException(
                    "La referencia del registro "
                    + "no es válida."
            );
        }
    }

    private void validarColumnaReferencia(
            String columna
    ) {
        boolean columnaValida
                = "id_auto".equals(columna)
                || "id_cliente".equals(columna)
                || "id_ventas".equals(columna);

        if (!columnaValida) {
            throw new IllegalArgumentException(
                    "La referencia del registro "
                    + "no es válida."
            );
        }
    }

    private String normalizarAccion(
            String accion
    ) {
        if (accion == null) {
            return "";
        }

        return accion
                .trim()
                .replaceAll("\\s+", " ");
    }

    private String valorSeguro(
            String valor
    ) {
        if (valor == null
                || valor.isBlank()) {

            return "—";
        }

        return valor;
    }

    private void mostrarError() {
        if (ultimoError == null
                || ultimoError.isBlank()) {

            return;
        }

        JOptionPane.showMessageDialog(
                null,
                ultimoError,
                "Error de registro",
                JOptionPane.ERROR_MESSAGE
        );
    }

    private void cerrarConexion() {
        try {
            cerrar();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
