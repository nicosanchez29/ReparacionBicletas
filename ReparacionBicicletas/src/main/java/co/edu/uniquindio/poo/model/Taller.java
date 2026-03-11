package co.edu.uniquindio.poo.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Taller {

    //ATRIBUTOS
    private String nombre;
    private String direccion;

    //RELACIONES
    private List<Cliente> ListaClientes;
    private List<Bicicleta> ListaBicicletas;
    private ArrayList<Mecanico> ListaMecanicos;
    private ArrayList<OrdenServicio> ListaOrdenesServicios;
    private ArrayList<Repuesto> ListaRepuestos;

    //METODO CONSTRUCTOR

    public Taller(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.ListaClientes = new ArrayList<>();
        this.ListaBicicletas = new ArrayList<>();
        this.ListaMecanicos = new ArrayList<>();
        this.ListaOrdenesServicios = new ArrayList<>();
        this.ListaRepuestos = new ArrayList<>();
    }

    //SETS Y GETS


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

    public List<Cliente> getListaClientes() {
        return ListaClientes;
    }

    public void setListaClientes(List<Cliente> listaClientes) {
        ListaClientes = listaClientes;
    }

    public List<Bicicleta> getListaBicicletas() {
        return ListaBicicletas;
    }

    public void setListaBicicletas(List<Bicicleta> listaBicicletas) {
        ListaBicicletas = listaBicicletas;
    }

    public ArrayList<Mecanico> getListaMecanicos() {
        return ListaMecanicos;
    }

    public void setListaMecanicos(ArrayList<Mecanico> listaMecanicos) {
        ListaMecanicos = listaMecanicos;
    }

    public ArrayList<OrdenServicio> getListaOrdenesServicios() {
        return ListaOrdenesServicios;
    }

    public void setListaOrdenesServicios(ArrayList<OrdenServicio> listaOrdenesServicios) {
        ListaOrdenesServicios = listaOrdenesServicios;
    }

    public ArrayList<Repuesto> getListaRepuestos() {
        return ListaRepuestos;
    }

    public void setListaRepuestos(ArrayList<Repuesto> listaRepuestos) {
        ListaRepuestos = listaRepuestos;
    }

    //METODO toString

    @Override
    public String toString() {
        return "Taller{" +
                "nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", ListaClientes=" + ListaClientes +
                ", ListaBicicletas=" + ListaBicicletas +
                ", ListaMecanicos=" + ListaMecanicos +
                ", ListaOrdenesServicios=" + ListaOrdenesServicios +
                ", ListaRepuestos=" + ListaRepuestos +
                '}';
    }

    //CRUD CLIENTE

    /**
     * Este metodo permite registrar un cliente nuevo (C)
     *
     * @param nombre
     * @param direccion
     * @param telefono
     * @param fechaNacimiento
     * @param numeroBicicletas
     * @return
     */
    public String registrarCliente(String nombre, String identificacion, String direccion, String telefono, LocalDate fechaNacimiento, int numeroBicicletas) {


        String resultado = "";

        //1. verificar si el cliente esta registrado
        //2. crear al cliente
        //3. agregarlo a la lista
        //4. notificar que se registro

        Cliente clienteEncontrado = buscarCliente(identificacion);

        if (clienteEncontrado != null) {
            resultado = "No se puede agregar ya existe";
        } else {

            Cliente cliente = new Cliente(identificacion, nombre, direccion, telefono, fechaNacimiento, numeroBicicletas, this);
            ListaClientes.add(cliente);
            resultado = "El cliente fue registrado exitosamente";

        }

        return resultado;
    }


    /**
     * Este metodo sirve para buscar un cliente (R)
     *
     * @param identificacion
     * @return
     */
    private Cliente buscarCliente(String identificacion){

        for(Cliente aux : ListaClientes){
            if(aux.getIdentificacion().equals(identificacion)){
                return aux;
            }
        }

        return null;
    }

    /**
     * Este metodo sirve para actualizar la informacion de un cliente (U)
     *
     * @param nombre
     * @param identificacion
     * @param direccion
     * @param telefono
     * @param fechaNacimiento
     * @param numeroBicicletas
     * @return
     */

    public String actualizarCliente(String nombre, String identificacion, String direccion, String telefono, LocalDate fechaNacimiento, int numeroBicicletas) {


        String resultado = "";


        Cliente clienteEncontrado = buscarCliente(identificacion);

        if (clienteEncontrado == null) {
            resultado = "No existe ese cliente";
        } else {
            clienteEncontrado.setNombre(nombre);
            clienteEncontrado.setDireccion(direccion);
            resultado = "El cliente fue registrado exitosamente";

        }

        return resultado;

    }

    /**
     * Este metodo sirve para eliminar clientes (D)
     *
     * @param idenficacion
     * @return
     */

    public String eliminarCliente(String idenficacion) {

        String resultado = "";

        Cliente clienteEncontrado = buscarCliente(idenficacion);

        if (clienteEncontrado != null) {
            getListaClientes().remove(clienteEncontrado);
            resultado = "Cliente eliminado";
        } else {
            resultado = "El cliente que se desea eliminar no existe";
        }

        return resultado;
    }

    //CRUD DE BICICLETA

    /**
     * Este metodo sirve para registrar una bicicleta (C)
     *
     * @param serial
     * @param marca
     * @param color
     * @param cliente
     * @return
     */

    public String registrarBicicleta(String serial, String marca, String color, Cliente cliente) {

        String resultado = "";

        Bicicleta biciEncontrada = buscarBicicleta(serial);

        if (biciEncontrada != null) {
            resultado = "La bicicleta ya existe";
        } else {

            Bicicleta bicicleta = new Bicicleta(serial, marca, color, cliente, this);
            ListaBicicletas.add(bicicleta);

            resultado = "Bicicleta registrada";
        }

        return resultado;
    }

    /**
     * Este metodo sirve para buscar una bicicleta (R)
     *
     * @param serial
     * @return
     */

    private Bicicleta buscarBicicleta(String serial){

        for(Bicicleta aux : ListaBicicletas){
            if(aux.getSerial().equals(serial)){
                return aux;
            }
        }

        return null;
    }

    /**
     * Este metodo sirve para actualizar la informacion de una bicicleta (U)
     *
     * @param serial
     * @param marca
     * @param color
     * @return
     */

    public String actualizarBicicleta(String serial, String marca, String color) {

        String resultado = "";

        Bicicleta bicicletaEncontrada = buscarBicicleta(serial);

        if (bicicletaEncontrada == null) {
            resultado = "La bicicleta no existe";
        } else {

            bicicletaEncontrada.setMarca(marca);
            bicicletaEncontrada.setColor(color);

            resultado = "Bicicleta actualizada correctamente";
        }

        return resultado;
    }

    /**
     * Este metodo sirve para eliminar bicilcetas (D)
     *
     * @param serial
     * @return
     */

    public String eliminarBicicleta(String serial) {

        String resultado = "";

        Bicicleta bicicletaEncontrada = buscarBicicleta(serial);

        if (bicicletaEncontrada != null) {

            ListaBicicletas.remove(bicicletaEncontrada);
            resultado = "Bicicleta eliminada";

        } else {
            resultado = "La bicicleta no existe";
        }

        return resultado;
    }

    //CRUD DE MECANICO

    /**
     * Este metodo sirve para registrar un mecanico (C)
     *
     * @param nombre
     * @param identificacion
     * @param salario
     * @return
     */

    public String registrarMecanico(String nombre, String identificacion, String salario, Taller taller) {

        String resultado = "";

        Mecanico mecanicoEncontrado = buscarMecanico(identificacion);

        if (mecanicoEncontrado != null) {
            resultado = "El mecánico ya existe";
        } else {

            Mecanico mecanico = new Mecanico(nombre, identificacion, salario, this);
            ListaMecanicos.add(mecanico);

            resultado = "Mecánico registrado correctamente";
        }

        return resultado;
    }

    /**
     * Este metodo sirve para buscar a un mecanico (R)
     *
     * @param identificacion
     * @return
     */

    private Mecanico buscarMecanico(String identificacion){

        for(Mecanico aux : ListaMecanicos){
            if(aux.getIdentificacion().equals(identificacion)){
                return aux;
            }
        }

        return null;
    }
    /**
     * Este metodo sirve para actualizar la informacion de un mecanico (U)
     *
     * @param nombre
     * @param identificacion
     * @param salario
     * @return
     */

    public String actualizarMecanico(String nombre, String identificacion, String salario) {

        String resultado = "";

        Mecanico mecanicoEncontrado = buscarMecanico(identificacion);

        if (mecanicoEncontrado == null) {
            resultado = "El mecánico no existe";
        } else {

            mecanicoEncontrado.setNombre(nombre);
            mecanicoEncontrado.setSalario(salario);

            resultado = "Mecánico actualizado";
        }

        return resultado;
    }

    /**
     * Este metodo sirve para eliminar a un mecanico (D)
     *
     * @param identificacion
     * @return
     */

    public String eliminarMecanico(String identificacion) {

        String resultado = "";

        Mecanico mecanicoEncontrado = buscarMecanico(identificacion);

        if (mecanicoEncontrado != null) {

            ListaMecanicos.remove(mecanicoEncontrado);
            resultado = "Mecánico eliminado";

        } else {
            resultado = "El mecánico no existe";
        }

        return resultado;
    }

    //CRUD DE ORDEN DE SERVICIO

    /**
     * Este metodo sirve para registrar una orden de servicio
     *
     * @param fechaIngreso
     * @param fechaSalida
     * @param descripcion
     * @param codigo
     * @param costo
     * @param taller
     * @param bicicleta
     * @param estadoOrden
     * @return
     */

    public String registrarOrden(LocalDate fechaIngreso, LocalDate fechaSalida, String descripcion, String codigo, double costo, Taller taller, Bicicleta bicicleta, EstadoOrden estadoOrden) {

        String resultado = "";

        OrdenServicio ordenEncontrada = buscarOrden(codigo);

        if (ordenEncontrada != null) {
            resultado = "La orden ya existe";
        } else {

            OrdenServicio orden = new OrdenServicio(fechaIngreso, fechaSalida, descripcion, codigo, costo, this, bicicleta, estadoOrden);
            ListaOrdenesServicios.add(orden);

            resultado = "Orden registrada correctamente";
        }

        return resultado;
    }

    /**
     * Este metodo sirve para buscar una orden de servicio
     *
     * @param codigo
     * @return
     */

    public OrdenServicio buscarOrden(String codigo){

        for(OrdenServicio aux : ListaOrdenesServicios){
            if(aux.getCodigo().equals(codigo)){
                return aux;
            }
        }

        return null;
    }
    /**
     * Este metodo sirve para actualizar la informacion de una orden de servicio
     *
     * @param codigo
     * @param descripcion
     * @return
     */

    public String actualizarOrden(String codigo, String descripcion) {

        String resultado = "";

        OrdenServicio ordenEncontrada = buscarOrden(codigo);

        if (ordenEncontrada == null) {
            resultado = "La orden no existe";
        } else {

            ordenEncontrada.setDescripcion(descripcion);

            resultado = "Orden actualizada";
        }

        return resultado;
    }

    /**
     * Este metodo sirve para eliminar una orden de servicio
     *
     * @param codigo
     * @return
     */

    public String eliminarOrden(String codigo) {

        String resultado = "";

        OrdenServicio ordenEncontrada = buscarOrden(codigo);

        if (ordenEncontrada != null) {

            ListaOrdenesServicios.remove(ordenEncontrada);
            resultado = "Orden eliminada";

        } else {
            resultado = "La orden no existe";
        }

        return resultado;
    }

    //CRUD DE REPUESTO

    /**
     * Este metodo sirve para registrar un repuesto
     * @param nombre
     * @param cantidad
     * @param costo
     * @param taller
     * @return
     */

    public String registrarRepuesto(String nombre, int cantidad, Double costo, Taller taller) {

        String resultado = "";

        Repuesto repuestoEncontrado = buscarRepuesto(nombre);

        if (repuestoEncontrado != null) {
            resultado = "El repuesto ya existe";
        } else {

            Repuesto repuesto = new Repuesto(nombre, cantidad, costo, this);
            ListaRepuestos.add(repuesto);

            resultado = "Repuesto registrado";
        }

        return resultado;
    }

    /**
     * Este metodo sirve para buscar a un repuesto
     * @param nombre
     * @return
     */

    private Repuesto buscarRepuesto(String nombre){

        for(Repuesto aux : ListaRepuestos){
            if(aux.getNombre().equals(nombre)){
                return aux;
            }
        }

        return null;
    }

    /**
     * Este metodo sirve para actualizar la infornacion de un repuesto
     * @param nombre
     * @param cantidad
     * @param costo
     * @return
     */

    public String actualizarRepuesto(String nombre, int cantidad, double costo) {

        String resultado = "";

        Repuesto repuestoEncontrado = buscarRepuesto(nombre);

        if (repuestoEncontrado == null) {
            resultado = "El repuesto no existe";
        } else {

            repuestoEncontrado.setCantidad(cantidad);
            repuestoEncontrado.setCosto(costo);

            resultado = "Repuesto actualizado";
        }

        return resultado;
    }


    /**
     * Este metodo sirve para eliminar a un repuesto
     * @param nombre
     * @return
     */

    public String eliminarRepuesto(String nombre) {

        String resultado = "";

        Repuesto repuestoEncontrado = buscarRepuesto(nombre);

        if (repuestoEncontrado != null) {

            ListaRepuestos.remove(repuestoEncontrado);
            resultado = "Repuesto eliminado";

        } else {
            resultado = "El repuesto no existe";
        }

        return resultado;
    }

    /**
     * Este metodo sirve para calcular el costo total de una orden de servicio
     * @param codigo
     * @return
     */
    public String calcularCostoTotalOrden(String codigo){

        OrdenServicio orden = buscarOrden(codigo);

        if(orden == null){
            return "La orden no existe";
        }

        double total = orden.getCosto();

        for(Tarea t : orden.getListaTareas()){
            total += t.getCosto();
        }

        for(Repuesto r : orden.getListaRepuestos()){
            total += r.getCosto();
        }

        return "El costo total de la orden es: " + total;
    }

    /**
     * Este metodo sirve para asignar un mecanico a una orden de servicio
     * @param codigoOrden
     * @param idMecanico
     * @return
     */

    public String asignarMecanicoOrden(String codigoOrden, String idMecanico){

        OrdenServicio orden = buscarOrden(codigoOrden);
        Mecanico mecanico = buscarMecanico(idMecanico);

        if(orden == null){
            return "La orden no existe";
        }

        if(mecanico == null){
            return "El mecanico no existe";
        }

        orden.getListaMecanicos().add(mecanico);

        return "Mecanico asignado correctamente a la orden";
    }

    /**
     * Este metodo sirve para asignar un repuesto a una orden de servicio
     * @param codigoOrden
     * @param nombreRepuesto
     * @return
     */

    public String asignarRepuestoOrden(String codigoOrden, String nombreRepuesto){

        OrdenServicio orden = buscarOrden(codigoOrden);
        Repuesto repuesto = buscarRepuesto(nombreRepuesto);

        if(orden == null){
            return "La orden no existe";
        }

        if(repuesto == null){
            return "El repuesto no existe";
        }

        orden.getListaRepuestos().add(repuesto);

        return "Repuesto asignado correctamente a la orden";
    }

    /**
     * Este metodo sirve para cambiar el estado de orden de una orden de servicio
     * @param codigoOrden
     * @param nuevoEstado
     * @return
     */

    public String cambiarEstadoOrden(String codigoOrden, EstadoOrden nuevoEstado){

        OrdenServicio orden = buscarOrden(codigoOrden);

        if(orden == null){
            return "La orden no existe";
        }

        orden.setEstadoOrden(nuevoEstado);

        return "Estado de la orden actualizado correctamente";
    }
}
