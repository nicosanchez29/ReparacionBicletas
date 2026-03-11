package co.edu.uniquindio.poo.model;

import java.util.ArrayList;

public class Mecanico {

    //ATRIBUTOS

    private String nombre;
    private String identificacion;
    private String salario;

    //RELACIONES

    private Taller ownedByTaller;
    private ArrayList<OrdenServicio> ListaOrdenesServicios;

    //METODO CONSTRUCTOR (sorbrecarga)


    public Mecanico(String nombre, String identificacion, String salario, Taller ownedByTaller) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.salario = salario;
        this.ownedByTaller = ownedByTaller;
        this.ListaOrdenesServicios = new ArrayList<>();
    }

    public Mecanico() {

    }

    public Mecanico(String nombre, String identificacion) {
        this.nombre = nombre;
        this.identificacion = identificacion;
    }

    //SETS Y GETS


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getSalario() {
        return salario;
    }

    public void setSalario(String salario) {
        this.salario = salario;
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
        return "Mecanico{" +
                "nombre='" + nombre + '\'' +
                ", identificacion='" + identificacion + '\'' +
                ", salario='" + salario + '\'' +
                ", ownedByTaller=" + ownedByTaller +
                ", ListaOrdenesServicios=" + ListaOrdenesServicios +
                '}';
    }
}
