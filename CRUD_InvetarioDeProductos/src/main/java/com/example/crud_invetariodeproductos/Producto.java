package com.example.crud_invetariodeproductos;

public class Producto {

        //vamos a empezar por declarar las variables que nos piden
        private String codigo;
        private String nombre;
        private double precio;
        private int stock;
        private String categoria;


        public Producto(String codigo, String nombre, double precio, int stock, String categoria) {
            this.codigo = codigo;
            this.nombre = nombre;
            this.precio = precio;
            this.stock = stock;
            this.categoria = categoria;
        }

        // Getters necesarios para que el TableView de JavaFX pueda leer los datos que pusimos
        public String getCodigo() {
            return codigo;
        }
        public String getNombre() {
            return nombre;
        }
        public double getPrecio() {
            return precio;
        }
        public int getStock() {
            return stock;
        }
        public String getCategoria() {
            return categoria;
        }

        // Setters para cuando querramos actualizar los productos
        public void setCodigo(String codigo) {
            this.codigo = codigo;
        }
        public void setNombre(String nombre) {
            this.nombre = nombre;
        }
        public void setPrecio(double precio) {
            this.precio = precio;
        }
        public void setStock(int stock) {
            this.stock = stock;
        }
        public void setCategoria(String categoria) {
            this.categoria = categoria;
        }

        // Este formato será el que se guarde en el archivo .csv
        @Override
        public String toString() {
            return codigo + "," + nombre + "," + precio + "," + stock + "," + categoria;
        }
    }
