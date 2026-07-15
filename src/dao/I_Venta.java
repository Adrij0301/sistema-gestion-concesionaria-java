package dao;

import javax.swing.table.DefaultTableModel;
import modelos.Administrador;
import modelos.Venta;

public interface I_Venta {

    public void createVentas(Venta v, Administrador ad);

    public DefaultTableModel tablaVentas();

}
