package co.edu.uniquindio.poo.model;

import java.time.LocalDate;
import java.util.ArrayList;

public class OrdenServicio {

    //ATRIBUTOS

    private LocalDate fechaIngreso;
    private LocalDate fechaSalida;
    private String descripcion;
    private String codigo;
    private double costo;

    //RELACIONES

    private Taller taller;
    private Bicicleta bicicleta;
    private EstadoOrden estadoOrden;
    private ArrayList<Mecanico> listaMecanicos;
    private ArrayList<Tarea> listaTareas;
    private ArrayList<Repuesto> listaRepuestos;


    //METODO CONSTRUCTOR


    public OrdenServicio(LocalDate fechaIngreso, LocalDate fechaSalida, String descripcion, String codigo, double costo, Taller taller, Bicicleta bicicleta, EstadoOrden estadoOrden) {
        this.fechaIngreso = fechaIngreso;
        this.fechaSalida = fechaSalida;
        this.descripcion = descripcion;
        this.codigo = codigo;
        this.costo = costo;
        this.taller = taller;
        this.bicicleta = bicicleta;
        this.estadoOrden = estadoOrden;
        this.listaMecanicos = new ArrayList<>();
        this.listaTareas = new ArrayList<>();
        this.listaRepuestos = new ArrayList<>();
    }

    //SETS Y GETS


    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public Taller getTaller() {
        return taller;
    }

    public void setTaller(Taller taller) {
        this.taller = taller;
    }

    public Bicicleta getBicicleta() {
        return bicicleta;
    }

    public void setBicicleta(Bicicleta bicicleta) {
        this.bicicleta = bicicleta;
    }

    public EstadoOrden getEstadoOrden() {
        return estadoOrden;
    }

    public void setEstadoOrden(EstadoOrden estadoOrden) {
        this.estadoOrden = estadoOrden;
    }

    public ArrayList<Mecanico> getListaMecanicos() {
        return listaMecanicos;
    }

    public void setListaMecanicos(ArrayList<Mecanico> listaMecanicos) {
        this.listaMecanicos = listaMecanicos;
    }

    public ArrayList<Tarea> getListaTareas() {
        return listaTareas;
    }

    public void setListaTareas(ArrayList<Tarea> listaTareas) {
        this.listaTareas = listaTareas;
    }

    public ArrayList<Repuesto> getListaRepuestos() {
        return listaRepuestos;
    }

    public void setListaRepuestos(ArrayList<Repuesto> listaRepuestos) {
        this.listaRepuestos = listaRepuestos;
    }

    //METODO toString


    @Override
    public String toString() {
        return "OrdenServicio{" +
                "fechaIngreso=" + fechaIngreso +
                ", fechaSalida=" + fechaSalida +
                ", descripcion='" + descripcion + '\'' +
                ", codigo='" + codigo + '\'' +
                ", costo=" + costo +
                ", taller=" + taller +
                ", bicicleta=" + bicicleta +
                ", estadoOrden=" + estadoOrden +
                ", listaMecanicos=" + listaMecanicos +
                ", listaTareas=" + listaTareas +
                ", listaRepuestos=" + listaRepuestos +
                '}';
    }

    //CRUD DE TAREA

    /**
     * Este metodo sirve para registrar una tarea
     * @param nombre
     * @param costo
     * @param codigo
     * @param ordenServicio
     * @return
     */

    public String registrarTarea(String nombre, Double costo, String codigo, OrdenServicio ordenServicio){

        String resultado="";

        Tarea tareaEncontrada = buscarTarea(codigo);

        if(tareaEncontrada != null){
            resultado="La tarea ya existe";
        }else{

            Tarea tarea = new Tarea(nombre, costo, codigo, this);
            listaTareas.add(tarea);

            resultado="Tarea registrada correctamente";
        }

        return resultado;
    }


    /**
     * Este metodo sirve para buscar una tarea
     * @param codigo
     * @return
     */
    private Tarea buscarTarea(String codigo){

        for(Tarea aux : listaTareas){
            if(aux.getCodigo().equals(codigo)){
                return aux;
            }
        }

        return null;
    }


    /**
     * Este metodo sirve para actualizar la infromacion de una tarea
     * @param codigo
     * @param nombre
     * @param costo
     * @return
     */

    public String actualizarTarea(String codigo, String nombre, double costo){

        String resultado="";

        Tarea tareaEncontrada = buscarTarea(codigo);

        if(tareaEncontrada == null){
            resultado="La tarea no existe";
        }else{

            tareaEncontrada.setNombre(nombre);
            tareaEncontrada.setCosto(costo);

            resultado="Tarea actualizada";
        }

        return resultado;
    }


    /**
     * Este metodo sirve para eliminar una tarea
     * @param codigo
     * @return
     */

    public String eliminarTarea(String codigo){

        String resultado="";

        Tarea tareaEncontrada = buscarTarea(codigo);

        if(tareaEncontrada != null){

            listaTareas.remove(tareaEncontrada);
            resultado="Tarea eliminada";

        }else{
            resultado="La tarea no existe";
        }

        return resultado;
    }



}
