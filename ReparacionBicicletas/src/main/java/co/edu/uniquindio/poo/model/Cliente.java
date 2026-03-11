package co.edu.uniquindio.poo.model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Cliente {

    //ATRIBUTOS

    private String identificacion;
    private String nombre;
    private String direccion;
    private String telefono;
    private LocalDate fechaNacimiento;
    private int numeroBicicletas;

    //RELACIONES

    private Taller ownedByTaller;
    private ArrayList<Bicicleta> ListaBicicletas;
    private ArrayList<OrdenServicio> ListaOrdenesServicios;

    //METODO CONSTRUCTOR (sobrecarga del constructor)

    public Cliente(String identificacion, String nombre, String direccion, String telefono, LocalDate fechaNacimiento, int numeroBicicletas, Taller ownedByTaller) {
        this.identificacion = identificacion;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.fechaNacimiento = fechaNacimiento;
        this.numeroBicicletas = numeroBicicletas;
        this.ownedByTaller = ownedByTaller;
        this.ListaBicicletas =  new ArrayList<>();
        this.ListaOrdenesServicios = new ArrayList<>();
    }

    public Cliente() {

    }

    public Cliente(String identificacion, String nombre) {
        this.identificacion = identificacion;
        this.nombre = nombre;
    }

    //SET Y GETS


    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public int getNumeroBicicletas() {
        return numeroBicicletas;
    }

    public void setNumeroBicicletas(int numeroBicicletas) {
        this.numeroBicicletas = numeroBicicletas;
    }

    public Taller getOwnedByTaller() {
        return ownedByTaller;
    }

    public void setOwnedByTaller(Taller ownedByTaller) {
        this.ownedByTaller = ownedByTaller;
    }

    public ArrayList<Bicicleta> getListaBicicletas() {
        return ListaBicicletas;
    }

    public void setListaBicicletas(ArrayList<Bicicleta> listaBicicletas) {
        ListaBicicletas = listaBicicletas;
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
        return "Cliente{" +
                "nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", telefono='" + telefono + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                ", numeroBicicletas=" + numeroBicicletas +
                ", ownedByTaller=" + ownedByTaller +
                ", ListaBicicletas=" + ListaBicicletas +
                ", ListaOrdenesServicios=" + ListaOrdenesServicios +
                '}';
    }
}
