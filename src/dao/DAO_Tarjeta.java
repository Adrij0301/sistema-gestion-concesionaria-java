package dao;

import database.conexion;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelos.Tarjeta;

public class DAO_Tarjeta extends conexion implements I_Tarjeta {

    private String ultimoError = "";

    public String getUltimoError() {
        return ultimoError;
    }

    public static String normalizarNumeroTarjeta(
            String numeroTarjeta
    ) {

        if (numeroTarjeta == null) {
            return "";
        }

        return numeroTarjeta
                .trim()
                .replaceAll("[\\s-]", "");
    }

    public static String normalizarBanco(
            String banco
    ) {

        if (banco == null) {
            return "";
        }

        return banco
                .trim()
                .replaceAll("\\s+", " ");
    }

    public static String ocultarNumeroTarjeta(
            String numeroTarjeta
    ) {

        String numeroNormalizado
                = normalizarNumeroTarjeta(
                        numeroTarjeta
                );

        if (numeroNormalizado.length() < 4) {
            return "**** **** **** ****";
        }

        return "**** **** **** "
                + numeroNormalizado.substring(
                        numeroNormalizado.length() - 4
                );
    }

    @Override
    public void createTarjeta(Tarjeta tarjeta) {

        if (registrarTarjeta(tarjeta)) {

            JOptionPane.showMessageDialog(
                    null,
                    "Tarjeta registrada correctamente.",
                    "Registro completado",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    ultimoError,
                    "No se pudo registrar la tarjeta",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public boolean registrarTarjeta(
            Tarjeta tarjeta
    ) {

        ultimoError = "";

        try {
            validarTarjeta(tarjeta, false);

            conectar();

            if (existeTarjetaDuplicada(
                    tarjeta.getId_cliente(),
                    tarjeta.getNoTarjeta(),
                    0
            )) {

                throw new TarjetaException(
                        "Este cliente ya tiene registrada "
                        + "esa tarjeta."
                );
            }

            String sql = """
                    INSERT INTO tarjetas(
                        noTarjeta,
                        banco,
                        id_cliente
                    )
                    VALUES (?, ?, ?)
                    """;

            try (
                    PreparedStatement ps
                    = conexion.prepareStatement(
                            sql,
                            Statement.RETURN_GENERATED_KEYS
                    )) {

                        ps.setString(
                                1,
                                tarjeta.getNoTarjeta()
                        );

                        ps.setString(
                                2,
                                tarjeta.getBanco()
                        );

                        ps.setInt(
                                3,
                                tarjeta.getId_cliente()
                        );

                        int filas = ps.executeUpdate();

                        if (filas == 0) {
                            throw new SQLException(
                                    "MySQL no insertó la tarjeta."
                            );
                        }

                        try (
                                ResultSet claves
                                = ps.getGeneratedKeys()) {

                            if (claves.next()) {
                                tarjeta.setId(
                                        claves.getInt(1)
                                );
                            }
                        }
                    }

                    return true;

        } catch (TarjetaException e) {

            ultimoError = e.getMessage();
            return false;

        } catch (SQLException e) {

            if (esRegistroDuplicado(e)) {

                ultimoError
                        = "Este cliente ya tiene registrada "
                        + "esa tarjeta.";

            } else {

                ultimoError
                        = "Ocurrió un error en la base de datos "
                        + "y la tarjeta no fue registrada.";
            }

            e.printStackTrace();
            return false;

        } catch (Exception e) {

            ultimoError
                    = "Ocurrió un error inesperado "
                    + "y la tarjeta no fue registrada.";

            e.printStackTrace();
            return false;

        } finally {

            cerrarConexion();
        }
    }

    @Override
    public Tarjeta readTarjeta(int id) {

        ultimoError = "";

        if (id <= 0) {
            ultimoError
                    = "El identificador de la tarjeta "
                    + "no es válido.";

            return null;
        }

        String sql = """
                SELECT
                    id,
                    noTarjeta,
                    banco,
                    id_cliente
                FROM tarjetas
                WHERE id = ?
                """;

        try {
            conectar();

            try (
                    PreparedStatement ps
                    = conexion.prepareStatement(sql)) {

                ps.setInt(1, id);

                try (
                        ResultSet rs
                        = ps.executeQuery()) {

                    if (rs.next()) {

                        Tarjeta tarjeta
                                = new Tarjeta();

                        tarjeta.setId(
                                rs.getInt("id")
                        );

                        tarjeta.setNoTarjeta(
                                rs.getString(
                                        "noTarjeta"
                                )
                        );

                        tarjeta.setBanco(
                                rs.getString(
                                        "banco"
                                )
                        );

                        tarjeta.setId_cliente(
                                rs.getInt(
                                        "id_cliente"
                                )
                        );

                        return tarjeta;
                    }
                }
            }

            ultimoError
                    = "No se encontró la tarjeta seleccionada.";

        } catch (Exception e) {

            ultimoError
                    = "No se pudo consultar la tarjeta.";

            e.printStackTrace();

        } finally {

            cerrarConexion();
        }

        return null;
    }

    @Override
    public DefaultComboBoxModel<Tarjeta> listaTarjeta(
            int idCliente
    ) {

        DefaultComboBoxModel<Tarjeta> modelo
                = new DefaultComboBoxModel<>();

        for (Tarjeta tarjeta
                : consultarTarjetas(idCliente)) {

            modelo.addElement(tarjeta);
        }

        return modelo;
    }

    @Override
    public void updateTarjeta(Tarjeta tarjeta) {

        if (actualizarTarjeta(tarjeta)) {

            JOptionPane.showMessageDialog(
                    null,
                    "Tarjeta actualizada correctamente.",
                    "Actualización completada",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    ultimoError,
                    "No se pudo actualizar la tarjeta",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /*
     * Este método lo utilizará DLG_UpdateTarjeta.
     */
    public boolean actualizarTarjeta(
            Tarjeta tarjeta
    ) {

        ultimoError = "";

        try {
            validarTarjeta(tarjeta, true);

            conectar();

            if (!existeTarjetaPorId(
                    tarjeta.getId()
            )) {

                throw new TarjetaException(
                        "La tarjeta seleccionada ya no existe."
                );
            }

            if (existeTarjetaDuplicada(
                    tarjeta.getId_cliente(),
                    tarjeta.getNoTarjeta(),
                    tarjeta.getId()
            )) {

                throw new TarjetaException(
                        "Este cliente ya tiene registrada "
                        + "esa tarjeta."
                );
            }

            String sql = """
                    UPDATE tarjetas
                    SET noTarjeta = ?,
                        banco = ?,
                        id_cliente = ?
                    WHERE id = ?
                    """;

            try (
                    PreparedStatement ps
                    = conexion.prepareStatement(sql)) {

                ps.setString(
                        1,
                        tarjeta.getNoTarjeta()
                );

                ps.setString(
                        2,
                        tarjeta.getBanco()
                );

                ps.setInt(
                        3,
                        tarjeta.getId_cliente()
                );

                ps.setInt(
                        4,
                        tarjeta.getId()
                );

                ps.executeUpdate();
            }

            return true;

        } catch (TarjetaException e) {

            ultimoError = e.getMessage();
            return false;

        } catch (SQLException e) {

            if (esRegistroDuplicado(e)) {

                ultimoError
                        = "Este cliente ya tiene registrada "
                        + "esa tarjeta.";

            } else {

                ultimoError
                        = "Ocurrió un error en la base de datos "
                        + "y la tarjeta no fue actualizada.";
            }

            e.printStackTrace();
            return false;

        } catch (Exception e) {

            ultimoError
                    = "Ocurrió un error inesperado "
                    + "y la tarjeta no fue actualizada.";

            e.printStackTrace();
            return false;

        } finally {

            cerrarConexion();
        }
    }

    @Override
    public void deleteTarjeta(int id) {

        if (eliminarTarjeta(id)) {

            JOptionPane.showMessageDialog(
                    null,
                    "Tarjeta eliminada correctamente.",
                    "Eliminación completada",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    ultimoError,
                    "No se pudo eliminar la tarjeta",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public boolean eliminarTarjeta(int id) {

        ultimoError = "";

        if (id <= 0) {

            ultimoError
                    = "Selecciona una tarjeta válida.";

            return false;
        }

        String sql = """
                DELETE FROM tarjetas
                WHERE id = ?
                """;

        try {
            conectar();

            try (
                    PreparedStatement ps
                    = conexion.prepareStatement(sql)) {

                ps.setInt(1, id);

                int filas = ps.executeUpdate();

                if (filas == 0) {

                    ultimoError
                            = "La tarjeta seleccionada "
                            + "ya no existe.";

                    return false;
                }
            }

            return true;

        } catch (SQLException e) {

            /*
             * Código de MySQL cuando un registro
             * está siendo utilizado por una llave foránea.
             */
            if (e.getErrorCode() == 1451) {

                ultimoError
                        = "La tarjeta no puede eliminarse "
                        + "porque está asociada a una venta.";

            } else {

                ultimoError
                        = "Ocurrió un error en la base de datos "
                        + "y la tarjeta no fue eliminada.";
            }

            e.printStackTrace();
            return false;

        } catch (Exception e) {

            ultimoError
                    = "Ocurrió un error inesperado "
                    + "y la tarjeta no fue eliminada.";

            e.printStackTrace();
            return false;

        } finally {

            cerrarConexion();
        }
    }

    @Override
    public DefaultTableModel tablaTarjeta(
            int idCliente
    ) {

        DefaultTableModel modelo
                = new DefaultTableModel(
                        new Object[]{
                            "ID",
                            "Banco",
                            "No. Tarjeta"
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

        if (idCliente <= 0) {
            return modelo;
        }

        String sql = """
                SELECT
                    id,
                    banco,
                    CONCAT(
                        '**** **** **** ',
                        RIGHT(noTarjeta, 4)
                    ) AS tarjeta_oculta
                FROM tarjetas
                WHERE id_cliente = ?
                ORDER BY banco, id
                """;

        try {
            conectar();

            try (
                    PreparedStatement ps
                    = conexion.prepareStatement(sql)) {

                ps.setInt(1, idCliente);

                try (
                        ResultSet rs
                        = ps.executeQuery()) {

                    while (rs.next()) {

                        modelo.addRow(
                                new Object[]{
                                    rs.getInt("id"),
                                    rs.getString("banco"),
                                    rs.getString(
                                            "tarjeta_oculta"
                                    )
                                }
                        );
                    }
                }
            }

        } catch (Exception e) {

            ultimoError
                    = "No se pudieron consultar "
                    + "las tarjetas.";

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    ultimoError,
                    "Error de consulta",
                    JOptionPane.ERROR_MESSAGE
            );

        } finally {

            cerrarConexion();
        }

        return modelo;
    }

    private ArrayList<Tarjeta> consultarTarjetas(
            int idCliente
    ) {

        ArrayList<Tarjeta> tarjetas
                = new ArrayList<>();

        if (idCliente <= 0) {
            return tarjetas;
        }

        String sql = """
                SELECT
                    id,
                    noTarjeta,
                    banco,
                    id_cliente
                FROM tarjetas
                WHERE id_cliente = ?
                ORDER BY banco, id
                """;

        try {
            conectar();

            try (
                    PreparedStatement ps
                    = conexion.prepareStatement(sql)) {

                ps.setInt(1, idCliente);

                try (
                        ResultSet rs
                        = ps.executeQuery()) {

                    while (rs.next()) {

                        Tarjeta tarjeta
                                = new Tarjeta();

                        tarjeta.setId(
                                rs.getInt("id")
                        );

                        tarjeta.setNoTarjeta(
                                rs.getString(
                                        "noTarjeta"
                                )
                        );

                        tarjeta.setBanco(
                                rs.getString(
                                        "banco"
                                )
                        );

                        tarjeta.setId_cliente(
                                rs.getInt(
                                        "id_cliente"
                                )
                        );

                        tarjetas.add(tarjeta);
                    }
                }
            }

        } catch (Exception e) {

            ultimoError
                    = "No se pudieron consultar "
                    + "las tarjetas del cliente.";

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    ultimoError,
                    "Error de consulta",
                    JOptionPane.ERROR_MESSAGE
            );

        } finally {

            cerrarConexion();
        }

        return tarjetas;
    }

    private void validarTarjeta(
            Tarjeta tarjeta,
            boolean validarId
    ) throws TarjetaException {

        if (tarjeta == null) {

            throw new TarjetaException(
                    "No se recibieron los datos "
                    + "de la tarjeta."
            );
        }

        if (validarId
                && tarjeta.getId() <= 0) {

            throw new TarjetaException(
                    "Selecciona una tarjeta válida."
            );
        }

        if (tarjeta.getId_cliente() <= 0) {

            throw new TarjetaException(
                    "Selecciona un cliente válido."
            );
        }

        String bancoNormalizado
                = normalizarBanco(
                        tarjeta.getBanco()
                );

        String numeroNormalizado
                = normalizarNumeroTarjeta(
                        tarjeta.getNoTarjeta()
                );

        if (bancoNormalizado.isEmpty()) {

            throw new TarjetaException(
                    "Escribe el nombre del banco."
            );
        }

        if (bancoNormalizado.length() > 30) {

            throw new TarjetaException(
                    "El nombre del banco no puede "
                    + "superar 30 caracteres."
            );
        }

        if (!numeroNormalizado.matches("\\d{16}")) {

            throw new TarjetaException(
                    "El número de tarjeta debe contener "
                    + "exactamente 16 dígitos."
            );
        }

        tarjeta.setBanco(
                bancoNormalizado
        );

        tarjeta.setNoTarjeta(
                numeroNormalizado
        );
    }

    private boolean existeTarjetaDuplicada(
            int idCliente,
            String numeroTarjeta,
            int idExcluir
    ) throws SQLException {

        String sql;

        if (idExcluir > 0) {

            sql = """
                    SELECT id
                    FROM tarjetas
                    WHERE id_cliente = ?
                      AND noTarjeta = ?
                      AND id <> ?
                    LIMIT 1
                    """;

        } else {

            sql = """
                    SELECT id
                    FROM tarjetas
                    WHERE id_cliente = ?
                      AND noTarjeta = ?
                    LIMIT 1
                    """;
        }

        try (
                PreparedStatement ps
                = conexion.prepareStatement(sql)) {

            ps.setInt(1, idCliente);
            ps.setString(2, numeroTarjeta);

            if (idExcluir > 0) {
                ps.setInt(3, idExcluir);
            }

            try (
                    ResultSet rs
                    = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private boolean existeTarjetaPorId(
            int id
    ) throws SQLException {

        String sql = """
                SELECT id
                FROM tarjetas
                WHERE id = ?
                LIMIT 1
                """;

        try (
                PreparedStatement ps
                = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (
                    ResultSet rs
                    = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private boolean esRegistroDuplicado(
            SQLException e
    ) {

        return e.getErrorCode() == 1062
                || "23000".equals(
                        e.getSQLState()
                );
    }

    private void cerrarConexion() {

        try {
            cerrar();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static class TarjetaException
            extends Exception {

        public TarjetaException(
                String mensaje
        ) {
            super(mensaje);
        }
    }
}
