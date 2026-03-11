package co.edu.uniquindio.poo.model;

public class Tarea {

    //ATRIBUTOS

    private String nombre;
    private Double costo;
    private String codigo;

    //RELACIONES

    private OrdenServicio ordenServicio;

    //METODO CONSTRUCTOR


    public Tarea(String nombre, Double costo, String codigo, OrdenServicio ordenServicio) {
        this.nombre = nombre;
        this.costo = costo;
        this.codigo = codigo;
        this.ordenServicio = ordenServicio;
    }

    //SETS Y GETS


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getCosto() {
        return costo;
    }

    public void setCosto(Double costo) {
        this.costo = costo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public OrdenServicio getOrdenServicio() {
        return ordenServicio;
    }

    public void setOrdenServicio(OrdenServicio ordenServicio) {
        this.ordenServicio = ordenServicio;
    }

    //METODO toString


    @Override
    public String toString() {
        return "Tarea{" +
                "nombre='" + nombre + '\'' +
                ", costo=" + costo +
                ", codigo='" + codigo + '\'' +
                ", ordenServicio=" + ordenServicio +
                '}';
    }
}
