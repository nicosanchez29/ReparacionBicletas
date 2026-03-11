package co.edu.uniquindio.poo.model;

import java.util.ArrayList;

public class Bicicleta {

    //ATRIBUTOS

    private String marca;
    private String serial;
    private String color;

    //RELACIONES

    private Taller ownedByTaller;
    private Cliente cliente;
    private ArrayList<OrdenServicio> ListaOrdenesServicios;

    //METODO CONSTRUCTOR


    public Bicicleta(String marca, String serial, String color, Cliente cliente, Taller ownedByTaller) {
        this.marca = marca;
        this.serial = serial;
        this.color = color;
        this.ownedByTaller = ownedByTaller;
        this.cliente = cliente;
        this.ListaOrdenesServicios = new ArrayList<>();
    }

    //SETS Y GETS


    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getSerial() {
        return serial;
    }

    public void setSerial(String serial) {
        this.serial = serial;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Taller getOwnedByTaller() {
        return ownedByTaller;
    }

    public void setOwnedByTaller(Taller ownedByTaller) {
        this.ownedByTaller = ownedByTaller;
    }

    public ArrayList<OrdenServicio> getListaOrdenesServicios() {
        return ListaOrdenesServicios;
    }

    public void setListaOrdenesServicios(ArrayList<OrdenServicio> listaOrdenesServicios) {
        ListaOrdenesServicios = listaOrdenesServicios;
    }

    //METODO toString


    @Override
    public String toString() {
        return "Bicicleta{" +
                "marca='" + marca + '\'' +
                ", serial='" + serial + '\'' +
                ", color='" + color + '\'' +
                ", ownedByTaller=" + ownedByTaller +
                ", ListaOrdenesServicios=" + ListaOrdenesServicios +
                '}';
    }
}
