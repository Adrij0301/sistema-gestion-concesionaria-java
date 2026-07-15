package modelos;

import java.math.BigDecimal;

public class Auto {

    private int id;
    private BigDecimal precio;
    private String marca;
    private String modelo;
    private int stock;

    public Auto() {
        this.precio = BigDecimal.ZERO;
    }

    public Auto(
            int id,
            float precio,
            String marca,
            String modelo,
            int stock
    ) {
        this.id = id;
        this.precio = BigDecimal.valueOf(precio);
        this.marca = marca;
        this.modelo = modelo;
        this.stock = stock;
    }

    public Auto(
            float precio,
            String marca,
            String modelo,
            int stock
    ) {
        this.precio = BigDecimal.valueOf(precio);
        this.marca = marca;
        this.modelo = modelo;
        this.stock = stock;
    }

    public Auto(
            int id,
            BigDecimal precio,
            String marca,
            String modelo,
            int stock
    ) {
        this.id = id;
        this.precio = precio;
        this.marca = marca;
        this.modelo = modelo;
        this.stock = stock;
    }

    public Auto(
            BigDecimal precio,
            String marca,
            String modelo,
            int stock
    ) {
        this.precio = precio;
        this.marca = marca;
        this.modelo = modelo;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public float getPrecio() {
        if (precio == null) {
            return 0;
        }

        return precio.floatValue();
    }


    public BigDecimal getPrecioDecimal() {
        if (precio == null) {
            return BigDecimal.ZERO;
        }

        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = BigDecimal.valueOf(precio);
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio == null
                ? BigDecimal.ZERO
                : precio;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return marca + " - " + modelo;
    }
}