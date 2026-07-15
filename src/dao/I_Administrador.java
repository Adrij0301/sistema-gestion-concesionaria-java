package dao;

import modelos.Administrador;

public interface I_Administrador {

    public void createAdministrador(Administrador a);

    public Administrador sesionAdministrador(String correo, String contraseña);

    public void updateAdministrador(Administrador a);

}
