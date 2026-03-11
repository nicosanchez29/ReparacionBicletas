package co.edu.uniquindio.poo.app;

import co.edu.uniquindio.poo.model.Taller;
import co.edu.uniquindio.poo.model.OrdenServicio;
import co.edu.uniquindio.poo.model.EstadoOrden;

import javax.swing.JOptionPane;
import java.time.LocalDate;
import javax.swing.*;

public class Aplicacion {

    public static void main(String[] args) {

        String nombre = JOptionPane.showInputDialog(null, "Ingrese el nombre del taller:");
        String direccion = JOptionPane.showInputDialog(null, "Ingrese la direccion del taller:");

        Taller taller = new Taller(nombre, direccion);

        int opcion;

        do {

            opcion = mostrarMenu();

            switch (opcion) {

                case 1:

                    String nombreCliente = JOptionPane.showInputDialog("Ingrese nombre del cliente");
                    String idCliente = JOptionPane.showInputDialog("Ingrese identificacion del cliente");

                    String resultadoCliente = taller.registrarCliente(
                            nombreCliente,
                            idCliente,
                            "direccion",
                            "telefono",
                            LocalDate.of(2000,1,1),
                            1
                    );

                    mostrarMensaje(resultadoCliente);

                    break;

                case 2:

                    String idEliminarCliente = JOptionPane.showInputDialog("Ingrese identificacion del cliente");

                    String resultadoEliminarCliente = taller.eliminarCliente(idEliminarCliente);

                    mostrarMensaje(resultadoEliminarCliente);

                    break;

                case 3:

                    String nombreMecanico = JOptionPane.showInputDialog("Ingrese nombre del mecanico");
                    String idMecanico = JOptionPane.showInputDialog("Ingrese identificacion del mecanico");
                    String salario = JOptionPane.showInputDialog("Ingrese salario");

                    String resultadoMecanico = taller.registrarMecanico(nombreMecanico,idMecanico,salario, taller);

                    mostrarMensaje(resultadoMecanico);

                    break;

                case 4:

                    String eliminarMecanico = JOptionPane.showInputDialog("Ingrese identificacion del mecanico");

                    String resultadoEliminarMecanico = taller.eliminarMecanico(eliminarMecanico);

                    mostrarMensaje(resultadoEliminarMecanico);

                    break;

                case 5:

                    String serial = JOptionPane.showInputDialog("Ingrese serial de la bicicleta");
                    String marca = JOptionPane.showInputDialog("Ingrese marca");
                    String color = JOptionPane.showInputDialog("Ingrese color");

                    String resultadoBicicleta = taller.registrarBicicleta(serial,marca,color,null);

                    mostrarMensaje(resultadoBicicleta);

                    break;

                case 6:

                    String serialEliminar = JOptionPane.showInputDialog("Ingrese serial de la bicicleta");

                    String resultadoEliminarBici = taller.eliminarBicicleta(serialEliminar);

                    mostrarMensaje(resultadoEliminarBici);

                    break;

                case 7:

                    String codigoOrden = JOptionPane.showInputDialog("Ingrese codigo de la orden");
                    String descripcion = JOptionPane.showInputDialog("Ingrese descripcion");

                    String resultadoOrden = taller.registrarOrden(
                            LocalDate.now(),
                            LocalDate.now(),
                            descripcion,
                            codigoOrden,
                            0,
                            taller,
                            null,
                            EstadoOrden.RECIBIDA
                    );

                    mostrarMensaje(resultadoOrden);

                    break;

                case 8:

                    String codigoEliminarOrden = JOptionPane.showInputDialog("Ingrese codigo de la orden");

                    String resultadoEliminarOrden = taller.eliminarOrden(codigoEliminarOrden);

                    mostrarMensaje(resultadoEliminarOrden);

                    break;

                case 9:

                    String nombreRepuesto = JOptionPane.showInputDialog("Ingrese nombre del repuesto");
                    int cantidad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad"));
                    double costo = Double.parseDouble(JOptionPane.showInputDialog("Ingrese costo"));

                    String resultadoRepuesto = taller.registrarRepuesto(nombreRepuesto,cantidad,costo, taller);

                    mostrarMensaje(resultadoRepuesto);

                    break;

                case 10:

                    String eliminarRepuesto = JOptionPane.showInputDialog("Ingrese nombre del repuesto");

                    String resultadoEliminarRepuesto = taller.eliminarRepuesto(eliminarRepuesto);

                    mostrarMensaje(resultadoEliminarRepuesto);

                    break;

                case 11:

                    String codigoOrdenTarea = JOptionPane.showInputDialog("Ingrese codigo de la orden");

                    OrdenServicio ordenTarea = taller.buscarOrden(codigoOrdenTarea);

                    if(ordenTarea != null){

                        String nombreTarea = JOptionPane.showInputDialog("Ingrese nombre de la tarea");
                        double costoTarea = Double.parseDouble(JOptionPane.showInputDialog("Ingrese costo de la tarea"));

                        String resultadoTarea = ordenTarea.registrarTarea(nombreTarea,costoTarea,codigoOrdenTarea, ordenTarea);

                        mostrarMensaje(resultadoTarea);

                    }else{
                        mostrarMensaje("La orden no existe");
                    }

                    break;

                case 12:

                    String codigoOrdenEliminar = JOptionPane.showInputDialog("Ingrese codigo de la orden");

                    OrdenServicio ordenEliminar = taller.buscarOrden(codigoOrdenEliminar);

                    if(ordenEliminar != null){

                        String nombreTareaEliminar = JOptionPane.showInputDialog("Ingrese nombre de la tarea");

                        String resultadoEliminarTarea = ordenEliminar.eliminarTarea(nombreTareaEliminar);

                        mostrarMensaje(resultadoEliminarTarea);

                    }else{
                        mostrarMensaje("La orden no existe");
                    }

                    break;

                case 13:

                    String codigoCosto = JOptionPane.showInputDialog("Ingrese codigo de la orden");

                    String costoTotal = taller.calcularCostoTotalOrden(codigoCosto);

                    mostrarMensaje(costoTotal);

                    break;

                case 14:

                    String codigoOrdenMecanico = JOptionPane.showInputDialog("Ingrese codigo de la orden");
                    String idMecanicoAsignar = JOptionPane.showInputDialog("Ingrese identificacion del mecanico");

                    String resultadoAsignarMecanico = taller.asignarMecanicoOrden(codigoOrdenMecanico,idMecanicoAsignar);

                    mostrarMensaje(resultadoAsignarMecanico);

                    break;

                case 15:

                    String codigoOrdenRepuesto = JOptionPane.showInputDialog("Ingrese codigo de la orden");
                    String nombreRepuestoAsignar = JOptionPane.showInputDialog("Ingrese nombre del repuesto");

                    String resultadoAsignarRepuesto = taller.asignarRepuestoOrden(codigoOrdenRepuesto,nombreRepuestoAsignar);

                    mostrarMensaje(resultadoAsignarRepuesto);

                    break;

                case 16:

                    String codigoEstado = JOptionPane.showInputDialog("Ingrese codigo de la orden");

                    String opcionEstado = JOptionPane.showInputDialog(
                            "Seleccione estado\n"+
                                    "1. RECIBIDA\n"+
                                    "2. EN_PROCESO\n"+
                                    "3. FINALIZADA");

                    EstadoOrden estado = EstadoOrden.RECIBIDA;

                    if(opcionEstado.equals("2")){
                        estado = EstadoOrden.EN_PROCESO;
                    }

                    if(opcionEstado.equals("3")){
                        estado = EstadoOrden.FINALIZADA;
                    }

                    String resultadoEstado = taller.cambiarEstadoOrden(codigoEstado,estado);

                    mostrarMensaje(resultadoEstado);

                    break;

                case 0:
                    mostrarMensaje("Saliendo del sistema");
                    break;

                default:
                    mostrarMensaje("Opcion invalida");

            }



        } while (opcion != 0);

    }

    public static int mostrarMenu(){

        int opcion = Integer.parseInt(JOptionPane.showInputDialog(
                "----- TALLER DE BICICLETAS -----\n"+
                        "1. Registrar cliente\n"+
                        "2. Eliminar cliente\n"+
                        "3. Registrar mecanico\n"+
                        "4. Eliminar mecanico\n"+
                        "5. Registrar bicicleta\n"+
                        "6. Eliminar bicicleta\n"+
                        "7. Registrar orden de servicio\n"+
                        "8. Eliminar orden de servicio\n"+
                        "9. Registrar repuesto\n"+
                        "10. Eliminar repuesto\n"+
                        "11. Registrar tarea\n"+
                        "12. Eliminar tarea\n"+
                        "13. Calcular costo total de orden\n"+
                        "14. Asignar mecanico a orden\n"+
                        "15. Asignar repuesto a orden\n"+
                        "16. Cambiar estado de orden\n"+
                        "0. Salir"));

        return opcion;
    }

    public static void mostrarMensaje(String mensaje){
        JOptionPane.showMessageDialog(null, mensaje);
    }
}