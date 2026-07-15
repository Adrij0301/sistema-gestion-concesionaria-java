package dao;

import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;
import modelos.Direccion;

public interface I_Direccion {

    public void createDireccion(Direccion d);

    public Direccion readDireccion(int id);

    public DefaultComboBoxModel listaDireccion(int id_cliente);

    public DefaultTableModel tablaDireccion(int id_cliente);

    public void updateDireccion(Direccion d);

    public void deleteDireccion(int id);
}
