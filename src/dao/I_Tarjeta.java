package dao;

import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;
import modelos.Tarjeta;

public interface I_Tarjeta {

    public void createTarjeta(Tarjeta t);

    public Tarjeta readTarjeta(int id);

    public DefaultComboBoxModel listaTarjeta(int id_cliente);

    public DefaultTableModel tablaTarjeta(int id_cliente);

    public void updateTarjeta(Tarjeta t);

    public void deleteTarjeta(int id);
}
