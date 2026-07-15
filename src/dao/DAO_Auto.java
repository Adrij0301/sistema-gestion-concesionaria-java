package dao;

import database.conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelos.Administrador;
import modelos.Auto;

public class DAO_Auto extends conexion implements I_Auto {

    @Override
    public boolean createAuto(
            Auto auto,
            Administrador administrador
    ) {
        Connection conn = null;

        String sqlAuto = """
                INSERT INTO autos(marca, modelo, precio)
                VALUES (?, ?, ?)
                """;

        String sqlAlmacen = """
                INSERT INTO almacen(id_auto, cantidad)
                VALUES (?, ?)
                """;

        String sqlRegistro = """
                INSERT INTO registro(
                    id_administrador,
                    accion,
                    id_auto
                )
                VALUES (?, ?, ?)
                """;

        try {
            conectar();
            conn = conexion;
            conn.setAutoCommit(false);

            int idAuto;

            try (
                    PreparedStatement psAuto = conn.prepareStatement(
                            sqlAuto,
                            Statement.RETURN_GENERATED_KEYS
                    )) {
                        psAuto.setString(1, auto.getMarca());
                        psAuto.setString(2, auto.getModelo());
                        psAuto.setBigDecimal(
                                3,
                                auto.getPrecioDecimal()
                        );

                        int filasAuto = psAuto.executeUpdate();

                        if (filasAuto == 0) {
                            throw new SQLException(
                                    "MySQL no insertó el automóvil."
                            );
                        }

                        try (ResultSet claves = psAuto.getGeneratedKeys()) {
                            if (!claves.next()) {
                                throw new SQLException(
                                        "No se pudo obtener el ID del automóvil."
                                );
                            }

                            idAuto = claves.getInt(1);
                            auto.setId(idAuto);
                        }
                    }

                    try (
                            PreparedStatement psAlmacen
                            = conn.prepareStatement(sqlAlmacen)) {
                        psAlmacen.setInt(1, idAuto);
                        psAlmacen.setInt(2, auto.getStock());

                        int filasAlmacen = psAlmacen.executeUpdate();

                        if (filasAlmacen == 0) {
                            throw new SQLException(
                                    "No se pudo registrar el stock."
                            );
                        }
                    }

                    if (administrador != null) {
                        try (
                                PreparedStatement psRegistro
                                = conn.prepareStatement(sqlRegistro)) {
                            psRegistro.setInt(
                                    1,
                                    administrador.getId()
                            );

                            psRegistro.setString(
                                    2,
                                    "Creó un automóvil"
                            );

                            psRegistro.setInt(3, idAuto);
                            psRegistro.executeUpdate();
                        }
                    }

                    conn.commit();

                    JOptionPane.showMessageDialog(
                            null,
                            "Automóvil guardado correctamente.\n"
                            + "ID: " + idAuto + "\n"
                            + "Stock: " + auto.getStock(),
                            "Automóvil registrado",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    return true;

        } catch (Exception e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackError) {
                    System.err.println(
                            "Error al revertir la operación: "
                            + rollbackError.getMessage()
                    );
                }
            }

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "No se pudo guardar el automóvil.\n\n"
                    + e.getMessage(),
                    "Error al guardar",
                    JOptionPane.ERROR_MESSAGE
            );

            return false;

        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException ignored) {
                }
            }

            try {
                cerrar();
            } catch (SQLException e) {
                System.err.println(
                        "Error al cerrar la conexión: "
                        + e.getMessage()
                );
            }
        }
    }

    @Override
    public Auto readAuto(int id) {
        Auto auto = null;

        String sql = """
                SELECT
                    autos.id,
                    autos.marca,
                    autos.modelo,
                    autos.precio,
                    COALESCE(almacen.cantidad, 0) AS cantidad
                FROM autos
                LEFT JOIN almacen
                    ON autos.id = almacen.id_auto
                WHERE autos.id = ?
                """;

        try {
            conectar();

            try (
                    PreparedStatement ps
                    = conexion.prepareStatement(sql)) {
                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        auto = new Auto();

                        auto.setId(rs.getInt("id"));
                        auto.setMarca(rs.getString("marca"));
                        auto.setModelo(rs.getString("modelo"));
                        auto.setPrecio(rs.getBigDecimal("precio"));
                        auto.setStock(rs.getInt("cantidad"));
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "No se pudo consultar el automóvil.\n"
                    + e.getMessage(),
                    "Error de consulta",
                    JOptionPane.ERROR_MESSAGE
            );

        } finally {
            try {
                cerrar();
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }

        return auto;
    }

    @Override
    public void updateAuto(
            Auto auto,
            Administrador administrador
    ) {
        Connection conn = null;

        String sqlAuto = """
                UPDATE autos
                SET marca = ?,
                    modelo = ?,
                    precio = ?
                WHERE id = ?
                """;

        String sqlStock = """
                UPDATE almacen
                SET cantidad = ?
                WHERE id_auto = ?
                """;

        String sqlCrearStock = """
                INSERT INTO almacen(id_auto, cantidad)
                VALUES (?, ?)
                """;

        String sqlRegistro = """
                INSERT INTO registro(
                    id_administrador,
                    accion,
                    id_auto
                )
                VALUES (?, ?, ?)
                """;

        try {
            conectar();
            conn = conexion;
            conn.setAutoCommit(false);

            try (
                    PreparedStatement ps
                    = conn.prepareStatement(sqlAuto)) {
                ps.setString(1, auto.getMarca());
                ps.setString(2, auto.getModelo());
                ps.setBigDecimal(
                        3,
                        auto.getPrecioDecimal()
                );
                ps.setInt(4, auto.getId());

                int filas = ps.executeUpdate();

                if (filas == 0) {
                    throw new SQLException(
                            "No existe el automóvil seleccionado."
                    );
                }
            }

            int stockActualizado;

            try (
                    PreparedStatement ps
                    = conn.prepareStatement(sqlStock)) {
                ps.setInt(1, auto.getStock());
                ps.setInt(2, auto.getId());

                stockActualizado = ps.executeUpdate();
            }

            if (stockActualizado == 0) {
                try (
                        PreparedStatement ps
                        = conn.prepareStatement(sqlCrearStock)) {
                    ps.setInt(1, auto.getId());
                    ps.setInt(2, auto.getStock());
                    ps.executeUpdate();
                }
            }

            if (administrador != null) {
                try (
                        PreparedStatement ps
                        = conn.prepareStatement(sqlRegistro)) {
                    ps.setInt(
                            1,
                            administrador.getId()
                    );

                    ps.setString(
                            2,
                            "Actualizó un automóvil"
                    );

                    ps.setInt(3, auto.getId());
                    ps.executeUpdate();
                }
            }

            conn.commit();

            JOptionPane.showMessageDialog(
                    null,
                    "Automóvil actualizado correctamente.",
                    "Actualización completada",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ignored) {
                }
            }

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "No se pudo actualizar el automóvil.\n"
                    + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException ignored) {
                }
            }

            try {
                cerrar();
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
    }

    @Override
    public void deleteAuto(
            int id,
            Administrador administrador
    ) {
        Connection conn = null;

        String sqlAuto = """
                DELETE FROM autos
                WHERE id = ?
                """;

        String sqlRegistro = """
                INSERT INTO registro(
                    id_administrador,
                    accion
                )
                VALUES (?, ?)
                """;

        try {
            conectar();
            conn = conexion;
            conn.setAutoCommit(false);

            try (
                    PreparedStatement ps
                    = conn.prepareStatement(sqlAuto)) {
                ps.setInt(1, id);

                int filas = ps.executeUpdate();

                if (filas == 0) {
                    throw new SQLException(
                            "No existe el automóvil seleccionado."
                    );
                }
            }

            if (administrador != null) {
                try (
                        PreparedStatement ps
                        = conn.prepareStatement(sqlRegistro)) {
                    ps.setInt(
                            1,
                            administrador.getId()
                    );

                    ps.setString(
                            2,
                            "Eliminó un automóvil"
                    );

                    ps.executeUpdate();
                }
            }

            conn.commit();

            JOptionPane.showMessageDialog(
                    null,
                    "Automóvil eliminado correctamente.",
                    "Eliminación completada",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ignored) {
                }
            }

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "No se pudo eliminar el automóvil.\n"
                    + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException ignored) {
                }
            }

            try {
                cerrar();
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
    }

    @Override
    public DefaultComboBoxModel<Auto> listaAutos() {
        DefaultComboBoxModel<Auto> modelo
                = new DefaultComboBoxModel<>();

        for (Auto auto : readAutos()) {
            modelo.addElement(auto);
        }

        return modelo;
    }

    @Override
    public DefaultTableModel tablaAutos() {
        DefaultTableModel modelo
                = new DefaultTableModel(
                        new Object[]{
                            "ID",
                            "Marca",
                            "Modelo",
                            "Precio",
                            "Stock"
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

        for (Auto auto : readAutos()) {
            modelo.addRow(
                    new Object[]{
                        auto.getId(),
                        auto.getMarca(),
                        auto.getModelo(),
                        auto.getPrecioDecimal(),
                        auto.getStock()
                    }
            );
        }

        return modelo;
    }

    private ArrayList<Auto> readAutos() {
        ArrayList<Auto> autos = new ArrayList<>();

        String sql = """
                SELECT
                    autos.id,
                    autos.marca,
                    autos.modelo,
                    autos.precio,
                    COALESCE(almacen.cantidad, 0) AS cantidad
                FROM autos
                LEFT JOIN almacen
                    ON autos.id = almacen.id_auto
                ORDER BY autos.id DESC
                """;

        try {
            conectar();

            try (
                    PreparedStatement ps
                    = conexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Auto auto = new Auto();

                    auto.setId(rs.getInt("id"));
                    auto.setMarca(rs.getString("marca"));
                    auto.setModelo(rs.getString("modelo"));
                    auto.setPrecio(rs.getBigDecimal("precio"));
                    auto.setStock(rs.getInt("cantidad"));

                    autos.add(auto);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "No se pudieron consultar los automóviles.\n"
                    + e.getMessage(),
                    "Error de consulta",
                    JOptionPane.ERROR_MESSAGE
            );

        } finally {
            try {
                cerrar();
            } catch (SQLException ex) {
                Logger.getLogger(
                        DAO_Auto.class.getName()
                ).log(
                        Level.SEVERE,
                        null,
                        ex
                );
            }
        }

        return autos;
    }

    public List<Auto> getAutos() {
        return new ArrayList<>(readAutos());
    }
}
