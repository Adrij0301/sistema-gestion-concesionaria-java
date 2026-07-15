package clases;

import database.conexion;

public class pruebas extends conexion {

    public static void main(String[] args) {
        System.out.println(verTarjeta("3741937826394638"));

    }

    public static String verTarjeta(String noTarjeta) {
        int longitud = noTarjeta.length();
        String tarjetaOculta = "**** **** **** " + noTarjeta.substring(longitud - 4);
        return tarjetaOculta;

    }

}
