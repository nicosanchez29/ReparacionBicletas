package co.edu.uniquindio.poo.model;

import java.util.ArrayList;

public class Repuesto {

    //ATRIBUTOS

    private String nombre;
    private int cantidad;
    private Double costo;

    //RELACIONES

    private Taller ownedByTaller;
    private ArrayList<OrdenServicio> ListaOrdenesServicios;

    //METODO CONSTRUCTOR


    public Repuesto(String nombre, int cantidad, Double costo, Taller ownedByTaller) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.costo = costo;
        this.ownedByTaller = ownedByTaller;
        this.ListaOrdenesServicios = new ArrayList<>();
    }

    //SETS Y GETS


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Double getCosto() {
        return costo;
    }

    public void setCosto(Double costo) {
        this.costo = costo;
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
        return "Repuesto{" +
                "nombre='" + nombre + '\'' +
                ", cantidad=" + cantidad +
                ", costo=" + costo +
                ", ownedByTaller=" + ownedByTaller +
                ", ListaOrdenesServicios=" + ListaOrdenesServicios +
                '}';
    }
}
