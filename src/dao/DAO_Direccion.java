package dao;

import clases.Validaciones;
import database.conexion;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelos.Direccion;

public class DAO_Direccion extends conexion implements I_Direccion {

    private String ultimoError = "";

    public String getUltimoError() {
        return ultimoError;
    }

    @Override
    public void createDireccion(Direccion direccion) {

        if (registrarDireccion(direccion)) {

            JOptionPane.showMessageDialog(
                    null,
                    "Dirección registrada correctamente.",
                    "Registro completado",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    ultimoError,
                    "No se pudo registrar la dirección",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public boolean registrarDireccion(
            Direccion direccion
    ) {
        ultimoError = "";

        try {
            validarDireccion(
                    direccion,
                    false
            );

            conectar();

            if (existeDireccionDuplicada(
                    direccion,
                    0
            )) {
                throw new IllegalArgumentException(
                        "El cliente ya tiene registrada "
                        + "esa dirección."
                );
            }

            String sql = """
                    INSERT INTO direcciones(
                        calle,
                        numero,
                        ciudad,
                        cp,
                        colonia,
                        id_cliente
                    )
                    VALUES (?, ?, ?, ?, ?, ?)
                    """;

            try (
                    PreparedStatement ps
                    = conexion.prepareStatement(
                            sql,
                            Statement.RETURN_GENERATED_KEYS
                    )) {
                        ps.setString(
                                1,
                                direccion.getCalle()
                        );

                        ps.setInt(
                                2,
                                direccion.getNumero()
                        );

                        ps.setString(
                                3,
                                direccion.getCiudad()
                        );

                        ps.setInt(
                                4,
                                direccion.getCp()
                        );

                        ps.setString(
                                5,
                                direccion.getColonia()
                        );

                        ps.setInt(
                                6,
                                direccion.getId_cliente()
                        );

                        int filas = ps.executeUpdate();

                        if (filas == 0) {
                            throw new SQLException(
                                    "MySQL no insertó la dirección."
                            );
                        }

                        try (
                                ResultSet claves
                                = ps.getGeneratedKeys()) {
                            if (claves.next()) {
                                direccion.setId(
                                        claves.getInt(1)
                                );
                            }
                        }
                    }

                    return true;

        } catch (IllegalArgumentException e) {

            ultimoError = e.getMessage();
            return false;

        } catch (SQLException e) {

            ultimoError
                    = "Ocurrió un error en la base de datos "
                    + "y la dirección no fue registrada.";

            e.printStackTrace();
            return false;

        } catch (Exception e) {

            ultimoError
                    = "Ocurrió un error inesperado "
                    + "y la dirección no fue registrada.";

            e.printStackTrace();
            return false;

        } finally {

            cerrarConexion();
        }
    }

    @Override
    public Direccion readDireccion(int id) {
        ultimoError = "";

        if (id <= 0) {
            ultimoError
                    = "El identificador de la dirección "
                    + "no es válido.";

            return null;
        }

        String sql = """
                SELECT
                    id,
                    calle,
                    numero,
                    ciudad,
                    cp,
                    colonia,
                    id_cliente
                FROM direcciones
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
                        return crearDireccion(
                                rs
                        );
                    }
                }
            }

            ultimoError
                    = "No se encontró la dirección seleccionada.";

        } catch (Exception e) {

            ultimoError
                    = "No se pudo consultar la dirección.";

            e.printStackTrace();

        } finally {

            cerrarConexion();
        }

        return null;
    }

    @Override
    public DefaultComboBoxModel<Direccion> listaDireccion(
            int idCliente
    ) {
        DefaultComboBoxModel<Direccion> modelo
                = new DefaultComboBoxModel<>();

        for (Direccion direccion
                : consultarDirecciones(idCliente)) {

            modelo.addElement(direccion);
        }

        return modelo;
    }

    @Override
    public void updateDireccion(
            Direccion direccion
    ) {
        if (actualizarDireccion(direccion)) {

            JOptionPane.showMessageDialog(
                    null,
                    "Dirección actualizada correctamente.",
                    "Actualización completada",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    ultimoError,
                    "No se pudo actualizar la dirección",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public boolean actualizarDireccion(
            Direccion direccion
    ) {
        ultimoError = "";

        try {
            validarDireccion(
                    direccion,
                    true
            );

            conectar();

            if (!existeDireccionPorId(
                    direccion.getId()
            )) {
                throw new IllegalArgumentException(
                        "La dirección seleccionada ya no existe."
                );
            }

            if (existeDireccionDuplicada(
                    direccion,
                    direccion.getId()
            )) {
                throw new IllegalArgumentException(
                        "El cliente ya tiene registrada "
                        + "otra dirección con esos datos."
                );
            }

            String sql = """
                    UPDATE direcciones
                    SET calle = ?,
                        numero = ?,
                        ciudad = ?,
                        cp = ?,
                        colonia = ?,
                        id_cliente = ?
                    WHERE id = ?
                    """;

            try (
                    PreparedStatement ps
                    = conexion.prepareStatement(sql)) {
                ps.setString(
                        1,
                        direccion.getCalle()
                );

                ps.setInt(
                        2,
                        direccion.getNumero()
                );

                ps.setString(
                        3,
                        direccion.getCiudad()
                );

                ps.setInt(
                        4,
                        direccion.getCp()
                );

                ps.setString(
                        5,
                        direccion.getColonia()
                );

                ps.setInt(
                        6,
                        direccion.getId_cliente()
                );

                ps.setInt(
                        7,
                        direccion.getId()
                );

                ps.executeUpdate();
            }

            return true;

        } catch (IllegalArgumentException e) {

            ultimoError = e.getMessage();
            return false;

        } catch (SQLException e) {

            ultimoError
                    = "Ocurrió un error en la base de datos "
                    + "y la dirección no fue actualizada.";

            e.printStackTrace();
            return false;

        } catch (Exception e) {

            ultimoError
                    = "Ocurrió un error inesperado "
                    + "y la dirección no fue actualizada.";

            e.printStackTrace();
            return false;

        } finally {

            cerrarConexion();
        }
    }

    @Override
    public void deleteDireccion(int id) {

        if (eliminarDireccion(id)) {

            JOptionPane.showMessageDialog(
                    null,
                    "Dirección eliminada correctamente.",
                    "Eliminación completada",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    ultimoError,
                    "No se pudo eliminar la dirección",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public boolean eliminarDireccion(int id) {
        ultimoError = "";

        if (id <= 0) {
            ultimoError
                    = "Selecciona una dirección válida.";

            return false;
        }

        String sql = """
                DELETE FROM direcciones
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
                            = "La dirección seleccionada "
                            + "ya no existe.";

                    return false;
                }
            }

            return true;

        } catch (SQLException e) {

            if (e.getErrorCode() == 1451) {

                ultimoError
                        = "La dirección no puede eliminarse "
                        + "porque está asociada a una venta.";

            } else {

                ultimoError
                        = "Ocurrió un error en la base de datos "
                        + "y la dirección no fue eliminada.";
            }

            e.printStackTrace();
            return false;

        } catch (Exception e) {

            ultimoError
                    = "Ocurrió un error inesperado "
                    + "y la dirección no fue eliminada.";

            e.printStackTrace();
            return false;

        } finally {

            cerrarConexion();
        }
    }

    @Override
    public DefaultTableModel tablaDireccion(
            int idCliente
    ) {
        DefaultTableModel modelo
                = new DefaultTableModel(
                        new Object[]{
                            "ID",
                            "Calle",
                            "Número",
                            "Código Postal",
                            "Ciudad",
                            "Colonia"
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

        for (Direccion direccion
                : consultarDirecciones(idCliente)) {

            String numero
                    = direccion.getNumero() == 0
                    ? "S/N"
                    : String.valueOf(
                            direccion.getNumero()
                    );

            String cp
                    = String.format(
                            "%05d",
                            direccion.getCp()
                    );

            modelo.addRow(
                    new Object[]{
                        direccion.getId(),
                        direccion.getCalle(),
                        numero,
                        cp,
                        direccion.getCiudad(),
                        direccion.getColonia()
                    }
            );
        }

        return modelo;
    }

    private ArrayList<Direccion> consultarDirecciones(
            int idCliente
    ) {
        ArrayList<Direccion> direcciones
                = new ArrayList<>();

        if (idCliente <= 0) {
            return direcciones;
        }

        String sql = """
                SELECT
                    id,
                    calle,
                    numero,
                    ciudad,
                    cp,
                    colonia,
                    id_cliente
                FROM direcciones
                WHERE id_cliente = ?
                ORDER BY calle, numero, id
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
                        direcciones.add(
                                crearDireccion(rs)
                        );
                    }
                }
            }

        } catch (Exception e) {

            ultimoError
                    = "No se pudieron consultar "
                    + "las direcciones del cliente.";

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

        return direcciones;
    }

    private Direccion crearDireccion(
            ResultSet rs
    ) throws SQLException {
        Direccion direccion
                = new Direccion();

        direccion.setId(
                rs.getInt("id")
        );

        direccion.setCalle(
                rs.getString("calle")
        );

        direccion.setNumero(
                rs.getInt("numero")
        );

        direccion.setCiudad(
                rs.getString("ciudad")
        );

        direccion.setCp(
                rs.getInt("cp")
        );

        direccion.setColonia(
                rs.getString("colonia")
        );

        direccion.setId_cliente(
                rs.getInt("id_cliente")
        );

        return direccion;
    }

    private void validarDireccion(
            Direccion direccion,
            boolean validarId
    ) {
        if (direccion == null) {
            throw new IllegalArgumentException(
                    "No se recibieron los datos "
                    + "de la dirección."
            );
        }

        if (validarId
                && direccion.getId() <= 0) {
            throw new IllegalArgumentException(
                    "Selecciona una dirección válida."
            );
        }

        if (direccion.getId_cliente() <= 0) {
            throw new IllegalArgumentException(
                    "Selecciona un cliente válido."
            );
        }

        if (direccion.getNumero() < 0) {
            throw new IllegalArgumentException(
                    "El número exterior no puede "
                    + "ser negativo."
            );
        }

        if (direccion.getCp() < 0
                || direccion.getCp() > 99999) {
            throw new IllegalArgumentException(
                    "El código postal no es válido."
            );
        }

        String calle
                = Validaciones.validarTextoObligatorio(
                        direccion.getCalle(),
                        "Calle",
                        50
                );

        String ciudad
                = Validaciones.validarTextoObligatorio(
                        direccion.getCiudad(),
                        "Ciudad",
                        50
                );

        String colonia
                = Validaciones.validarTextoObligatorio(
                        direccion.getColonia(),
                        "Colonia",
                        50
                );

        direccion.setCalle(calle);
        direccion.setCiudad(ciudad);
        direccion.setColonia(colonia);
    }

    private boolean existeDireccionPorId(
            int id
    ) throws SQLException {
        String sql = """
                SELECT id
                FROM direcciones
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

    private boolean existeDireccionDuplicada(
            Direccion direccion,
            int idExcluir
    ) throws SQLException {
        String sql;

        if (idExcluir > 0) {
            sql = """
                    SELECT id
                    FROM direcciones
                    WHERE id_cliente = ?
                      AND LOWER(calle) = LOWER(?)
                      AND numero = ?
                      AND cp = ?
                      AND LOWER(ciudad) = LOWER(?)
                      AND LOWER(colonia) = LOWER(?)
                      AND id <> ?
                    LIMIT 1
                    """;
        } else {
            sql = """
                    SELECT id
                    FROM direcciones
                    WHERE id_cliente = ?
                      AND LOWER(calle) = LOWER(?)
                      AND numero = ?
                      AND cp = ?
                      AND LOWER(ciudad) = LOWER(?)
                      AND LOWER(colonia) = LOWER(?)
                    LIMIT 1
                    """;
        }

        try (
                PreparedStatement ps
                = conexion.prepareStatement(sql)) {
            ps.setInt(
                    1,
                    direccion.getId_cliente()
            );

            ps.setString(
                    2,
                    direccion.getCalle()
            );

            ps.setInt(
                    3,
                    direccion.getNumero()
            );

            ps.setInt(
                    4,
                    direccion.getCp()
            );

            ps.setString(
                    5,
                    direccion.getCiudad()
            );

            ps.setString(
                    6,
                    direccion.getColonia()
            );

            if (idExcluir > 0) {
                ps.setInt(
                        7,
                        idExcluir
                );
            }

            try (
                    ResultSet rs
                    = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private void cerrarConexion() {
        try {
            cerrar();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
