package dao;

import javax.swing.table.DefaultTableModel;
import modelos.Registro;

public interface I_Registro {

    public void registroCreateAuto(Registro r);

    public void registroDelete(Registro r);

    public void regitroUpdateAuto(Registro r);

    public void registroCreateCliente(Registro r);

    public void registroUpdateCliente(Registro r);

    public void registroCreateVentas(Registro r);

    public DefaultTableModel tablaRegistro();

}
