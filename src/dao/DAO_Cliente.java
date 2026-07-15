package dao;

import clases.Validaciones;
import database.conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelos.Administrador;
import modelos.Cliente;

public class DAO_Cliente extends conexion implements I_Cliente {

    private String ultimoError = "";

    public String getUltimoError() {
        return ultimoError;
    }

    @Override
    public void createCliente(
            Cliente cliente,
            Administrador administrador
    ) {
        if (registrarCliente(cliente, administrador)) {

            JOptionPane.showMessageDialog(
                    null,
                    "Cliente registrado correctamente.",
                    "Registro completado",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    ultimoError,
                    "No se pudo registrar el cliente",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public boolean registrarCliente(
            Cliente cliente,
            Administrador administrador
    ) {
        ultimoError = "";

        Connection conn = null;

        try {
            validarCliente(
                    cliente,
                    administrador,
                    false
            );

            conectar();

            conn = conexion;
            conn.setAutoCommit(false);

            String sqlCliente = """
                    INSERT INTO cliente(
                        nombre,
                        apellido
                    )
                    VALUES (?, ?)
                    """;

            int idCliente;

            try (
                    PreparedStatement psCliente
                    = conn.prepareStatement(
                            sqlCliente,
                            Statement.RETURN_GENERATED_KEYS
                    )) {
                        psCliente.setString(
                                1,
                                cliente.getNombre()
                        );

                        psCliente.setString(
                                2,
                                cliente.getApellido()
                        );

                        int filas
                                = psCliente.executeUpdate();

                        if (filas == 0) {
                            throw new SQLException(
                                    "MySQL no insertó el cliente."
                            );
                        }

                        try (
                                ResultSet claves
                                = psCliente.getGeneratedKeys()) {
                            if (!claves.next()) {
                                throw new SQLException(
                                        "No se pudo obtener el ID "
                                        + "del cliente."
                                );
                            }

                            idCliente = claves.getInt(1);
                        }
                    }

                    String sqlRegistro = """
                    INSERT INTO registro(
                        id_administrador,
                        accion,
                        id_cliente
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
                                        "Creó un cliente"
                                );

                                psRegistro.setInt(
                                        3,
                                        idCliente
                                );

                                int filasRegistro
                                        = psRegistro.executeUpdate();

                                if (filasRegistro == 0) {
                                    throw new SQLException(
                                            "No se pudo crear el registro "
                                            + "del cliente."
                                    );
                                }
                            }

                            conn.commit();

                            cliente.setId(idCliente);

                            return true;

        } catch (IllegalArgumentException e) {

            rollbackSilencioso(conn);

            ultimoError = e.getMessage();

            return false;

        } catch (SQLException e) {

            rollbackSilencioso(conn);

            ultimoError
                    = "Ocurrió un error en la base de datos "
                    + "y el cliente no fue registrado.";

            e.printStackTrace();

            return false;

        } catch (Exception e) {

            rollbackSilencioso(conn);

            ultimoError
                    = "Ocurrió un error inesperado "
                    + "y el cliente no fue registrado.";

            e.printStackTrace();

            return false;

        } finally {

            restaurarYCerrar(conn);
        }
    }

    @Override
    public Cliente readCliente(int id) {
        ultimoError = "";

        if (id <= 0) {
            ultimoError
                    = "El identificador del cliente "
                    + "no es válido.";

            return null;
        }

        String sql = """
                SELECT
                    id,
                    nombre,
                    apellido
                FROM cliente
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
                        Cliente cliente
                                = new Cliente();

                        cliente.setId(
                                rs.getInt("id")
                        );

                        cliente.setNombre(
                                rs.getString("nombre")
                        );

                        cliente.setApellido(
                                rs.getString("apellido")
                        );

                        return cliente;
                    }
                }
            }

            ultimoError
                    = "No se encontró el cliente seleccionado.";

        } catch (Exception e) {

            ultimoError
                    = "No se pudo consultar el cliente.";

            e.printStackTrace();

        } finally {

            cerrarConexion();
        }

        return null;
    }

    @Override
    public void updateCliente(
            Cliente cliente,
            Administrador administrador
    ) {
        if (actualizarCliente(cliente, administrador)) {

            JOptionPane.showMessageDialog(
                    null,
                    "Cliente actualizado correctamente.",
                    "Actualización completada",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    ultimoError,
                    "No se pudo actualizar el cliente",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /*
     * Este método lo utilizará DLG_UpdateCliente.
     */
    public boolean actualizarCliente(
            Cliente cliente,
            Administrador administrador
    ) {
        ultimoError = "";

        Connection conn = null;

        try {
            validarCliente(
                    cliente,
                    administrador,
                    true
            );

            conectar();

            conn = conexion;
            conn.setAutoCommit(false);

            if (!existeCliente(
                    conn,
                    cliente.getId()
            )) {
                throw new IllegalArgumentException(
                        "El cliente seleccionado ya no existe."
                );
            }

            String sqlCliente = """
                    UPDATE cliente
                    SET nombre = ?,
                        apellido = ?
                    WHERE id = ?
                    """;

            try (
                    PreparedStatement psCliente
                    = conn.prepareStatement(
                            sqlCliente
                    )) {
                        psCliente.setString(
                                1,
                                cliente.getNombre()
                        );

                        psCliente.setString(
                                2,
                                cliente.getApellido()
                        );

                        psCliente.setInt(
                                3,
                                cliente.getId()
                        );

                        psCliente.executeUpdate();
                    }

                    String sqlRegistro = """
                    INSERT INTO registro(
                        id_administrador,
                        accion,
                        id_cliente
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
                                        "Actualizó un cliente"
                                );

                                psRegistro.setInt(
                                        3,
                                        cliente.getId()
                                );

                                int filasRegistro
                                        = psRegistro.executeUpdate();

                                if (filasRegistro == 0) {
                                    throw new SQLException(
                                            "No se pudo registrar "
                                            + "la actualización."
                                    );
                                }
                            }

                            conn.commit();

                            return true;

        } catch (IllegalArgumentException e) {

            rollbackSilencioso(conn);

            ultimoError = e.getMessage();

            return false;

        } catch (SQLException e) {

            rollbackSilencioso(conn);

            ultimoError
                    = "Ocurrió un error en la base de datos "
                    + "y el cliente no fue actualizado.";

            e.printStackTrace();

            return false;

        } catch (Exception e) {

            rollbackSilencioso(conn);

            ultimoError
                    = "Ocurrió un error inesperado "
                    + "y el cliente no fue actualizado.";

            e.printStackTrace();

            return false;

        } finally {

            restaurarYCerrar(conn);
        }
    }

    @Override
    public void deleteCliente(
            int id,
            Administrador administrador
    ) {
        if (eliminarCliente(id, administrador)) {

            JOptionPane.showMessageDialog(
                    null,
                    "Cliente eliminado correctamente.",
                    "Eliminación completada",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    ultimoError,
                    "No se pudo eliminar el cliente",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public boolean eliminarCliente(
            int id,
            Administrador administrador
    ) {
        ultimoError = "";

        Connection conn = null;

        if (id <= 0) {
            ultimoError
                    = "Selecciona un cliente válido.";

            return false;
        }

        if (administrador == null
                || administrador.getId() <= 0) {

            ultimoError
                    = "No se pudo identificar al administrador.";

            return false;
        }

        try {
            conectar();

            conn = conexion;
            conn.setAutoCommit(false);

            String nombreCompleto
                    = obtenerNombreCliente(
                            conn,
                            id
                    );

            if (nombreCompleto == null) {
                throw new IllegalArgumentException(
                        "El cliente seleccionado ya no existe."
                );
            }

            String sqlEliminar = """
                    DELETE FROM cliente
                    WHERE id = ?
                    """;

            try (
                    PreparedStatement psEliminar
                    = conn.prepareStatement(
                            sqlEliminar
                    )) {
                        psEliminar.setInt(1, id);

                        int filas
                                = psEliminar.executeUpdate();

                        if (filas == 0) {
                            throw new SQLException(
                                    "MySQL no eliminó el cliente."
                            );
                        }
                    }

                    /*
             * El registro se crea sin id_cliente porque el
             * cliente ya fue eliminado.
                     */
                    String sqlRegistro = """
                    INSERT INTO registro(
                        id_administrador,
                        accion
                    )
                    VALUES (?, ?)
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

                                String accion
                                        = "Eliminó un cliente";

                                psRegistro.setString(
                                        2,
                                        accion
                                );

                                int filasRegistro
                                        = psRegistro.executeUpdate();

                                if (filasRegistro == 0) {
                                    throw new SQLException(
                                            "No se pudo registrar "
                                            + "la eliminación."
                                    );
                                }
                            }

                            conn.commit();

                            return true;

        } catch (IllegalArgumentException e) {

            rollbackSilencioso(conn);

            ultimoError = e.getMessage();

            return false;

        } catch (SQLException e) {

            rollbackSilencioso(conn);

            ultimoError
                    = "Ocurrió un error en la base de datos "
                    + "y el cliente no fue eliminado.";

            e.printStackTrace();

            return false;

        } catch (Exception e) {

            rollbackSilencioso(conn);

            ultimoError
                    = "Ocurrió un error inesperado "
                    + "y el cliente no fue eliminado.";

            e.printStackTrace();

            return false;

        } finally {

            restaurarYCerrar(conn);
        }
    }

    @Override
    public DefaultTableModel tablaClientes() {
        DefaultTableModel modelo
                = new DefaultTableModel(
                        new Object[]{
                            "ID",
                            "Nombre",
                            "Apellido"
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

        for (Cliente cliente : readClientes()) {
            modelo.addRow(
                    new Object[]{
                        cliente.getId(),
                        cliente.getNombre(),
                        cliente.getApellido()
                    }
            );
        }

        return modelo;
    }

    @Override
    public DefaultComboBoxModel<Cliente> listaClientes() {
        DefaultComboBoxModel<Cliente> modelo
                = new DefaultComboBoxModel<>();

        for (Cliente cliente : readClientes()) {
            modelo.addElement(cliente);
        }

        return modelo;
    }

    private ArrayList<Cliente> readClientes() {
        ArrayList<Cliente> clientes
                = new ArrayList<>();

        String sql = """
                SELECT
                    id,
                    nombre,
                    apellido
                FROM cliente
                ORDER BY nombre, apellido, id
                """;

        try {
            conectar();

            try (
                    PreparedStatement ps
                    = conexion.prepareStatement(sql); ResultSet rs
                    = ps.executeQuery()) {
                while (rs.next()) {
                    Cliente cliente
                            = new Cliente();

                    cliente.setId(
                            rs.getInt("id")
                    );

                    cliente.setNombre(
                            rs.getString("nombre")
                    );

                    cliente.setApellido(
                            rs.getString("apellido")
                    );

                    clientes.add(cliente);
                }
            }

        } catch (Exception e) {

            ultimoError
                    = "No se pudieron consultar los clientes.";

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

        return clientes;
    }

    private void validarCliente(
            Cliente cliente,
            Administrador administrador,
            boolean validarId
    ) {
        if (cliente == null) {
            throw new IllegalArgumentException(
                    "No se recibieron los datos del cliente."
            );
        }

        if (validarId
                && cliente.getId() <= 0) {

            throw new IllegalArgumentException(
                    "Selecciona un cliente válido."
            );
        }

        if (administrador == null
                || administrador.getId() <= 0) {

            throw new IllegalArgumentException(
                    "No se pudo identificar al administrador."
            );
        }

        String nombre
                = Validaciones.validarNombre(
                        cliente.getNombre(),
                        "Nombre"
                );

        String apellido
                = Validaciones.validarNombre(
                        cliente.getApellido(),
                        "Apellido"
                );

        cliente.setNombre(nombre);
        cliente.setApellido(apellido);
    }

    private boolean existeCliente(
            Connection conn,
            int id
    ) throws SQLException {
        String sql = """
                SELECT id
                FROM cliente
                WHERE id = ?
                LIMIT 1
                """;

        try (
                PreparedStatement ps
                = conn.prepareStatement(sql)) {
            ps.setInt(1, id);

            try (
                    ResultSet rs
                    = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private String obtenerNombreCliente(
            Connection conn,
            int id
    ) throws SQLException {
        String sql = """
                SELECT
                    nombre,
                    apellido
                FROM cliente
                WHERE id = ?
                LIMIT 1
                """;

        try (
                PreparedStatement ps
                = conn.prepareStatement(sql)) {
            ps.setInt(1, id);

            try (
                    ResultSet rs
                    = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("nombre")
                            + " "
                            + rs.getString("apellido");
                }
            }
        }

        return null;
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

    private void restaurarYCerrar(
            Connection conn
    ) {
        if (conn != null) {
            try {
                if (!conn.isClosed()) {
                    conn.setAutoCommit(true);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        cerrarConexion();
    }

    private void cerrarConexion() {
        try {
            cerrar();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
