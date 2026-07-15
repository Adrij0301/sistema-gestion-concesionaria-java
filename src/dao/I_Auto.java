package dao;

import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;
import modelos.Administrador;
import modelos.Auto;

public interface I_Auto {

    boolean createAuto(Auto auto, Administrador administrador);

    Auto readAuto(int id);

    DefaultComboBoxModel<Auto> listaAutos();

    DefaultTableModel tablaAutos();

    void updateAuto(Auto auto, Administrador administrador);

    void deleteAuto(int id, Administrador administrador);
}
