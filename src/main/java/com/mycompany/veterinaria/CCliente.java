package com.mycompany.veterinaria;

import java.awt.Component;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 * Controlador único para ingreso, eliminación y listado general de clientes.
 */
public class CCliente {

    private static final String DIR_ARCHIVOS = "ArchivosClinica";
    private static final String PATH_ARCHIVO = DIR_ARCHIVOS + File.separator + "Clientes.obj";

    private final ArrayList<MCliente> listaClientes;

    public CCliente(ArrayList<MCliente> listaClientes) {
        this.listaClientes = listaClientes;
    }

    public CCliente(MCliente modelo, VCliente vista, ArrayList<MCliente> listaClientes) {
        this.listaClientes = listaClientes;
        configurarIngreso(vista);
    }

    public CCliente(MCliente modelo, VCliente vista) {
        this(modelo, vista, new ArrayList<>());
    }

    public void abrirIngreso() {
        configurarIngreso(new VCliente());
    }

    private void configurarIngreso(VCliente vista) {
        vista.clickBotonGrabar(e -> {
            if (vista.getNombre().isEmpty()) {
                vista.mostrarMensaje(
                        "Debe ingresar el nombre del cliente",
                        "Validación",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            MCliente nuevo = new MCliente();
            int resultado = nuevo.validarCedula(vista.getCedula());
            if (resultado != 0) {
                vista.mostrarMensaje(resultado, "Validación", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int idPersona = 0;
            String idTexto = vista.getIdTexto();
            if (!idTexto.isEmpty()) {
                try {
                    idPersona = Integer.parseInt(idTexto);
                } catch (NumberFormatException ex) {
                    vista.mostrarMensaje(
                            "El ID debe ser un número entero válido.",
                            "Validación",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            LocalDate fechaRegistro = LocalDate.now();
            String registroTexto = vista.getRegistroTexto();
            if (!registroTexto.isEmpty()) {
                try {
                    fechaRegistro = LocalDate.parse(registroTexto);
                } catch (DateTimeParseException ex) {
                    vista.mostrarMensaje(
                            "La fecha de registro debe tener formato AAAA-MM-DD.",
                            "Validación",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            nuevo.setIdPersona(idPersona);
            nuevo.setCedula(vista.getCedula());
            nuevo.setNombre(vista.getNombre());
            nuevo.setDireccion(vista.getDireccion());
            nuevo.setCorreo(vista.getCorreo());
            nuevo.setTelefono(vista.getTelefono());
            nuevo.setFechaRegistro(fechaRegistro);
            listaClientes.add(nuevo);
            guardarDatos();

            vista.mostrarMensaje(0, "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            vista.dispose();
        });

        vista.clickBotonCerrar(e -> vista.dispose());
    }

    public void abrirEliminar() {
        VClienteEliminar vistaEliminar = new VClienteEliminar();
        final MCliente[] encontrado = {null};

        vistaEliminar.agregarKeyListenerClave(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() != KeyEvent.VK_ENTER) {
                    return;
                }

                String cedula = vistaEliminar.getCedula();
                encontrado[0] = null;
                vistaEliminar.habilitarEliminar(false);

                if (cedula.isEmpty()) {
                    vistaEliminar.mostrarMensaje(
                            "Ingrese una cédula.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    vistaEliminar.limpiarCampos();
                    return;
                }

                for (MCliente cliente : listaClientes) {
                    if (cedula.equals(cliente.getCedula())) {
                        encontrado[0] = cliente;
                        break;
                    }
                }

                if (encontrado[0] != null) {
                    vistaEliminar.mostrarDatos(encontrado[0]);
                    vistaEliminar.habilitarEliminar(true);
                } else {
                    vistaEliminar.mostrarMensaje(
                            "No se encontró un cliente con esa cédula.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    vistaEliminar.limpiarCampos();
                    vistaEliminar.habilitarEliminar(false);
                }
            }
        });

        vistaEliminar.clickBotonEliminar(e -> {
            if (encontrado[0] == null) {
                return;
            }
            int opcion = vistaEliminar.confirmarEliminacion(
                    "¿Está seguro de que desea eliminar al cliente " + encontrado[0].getNombre() + "?");
            if (opcion == JOptionPane.YES_OPTION) {
                listaClientes.remove(encontrado[0]);
                guardarDatos();
                encontrado[0] = null;
                vistaEliminar.mostrarMensaje(
                        "Cliente eliminado con éxito.",
                        "Éxito",
                        JOptionPane.INFORMATION_MESSAGE);
                vistaEliminar.limpiarCampos();
                vistaEliminar.habilitarEliminar(false);
            } else {
                vistaEliminar.mostrarMensaje(
                        "Eliminación cancelada",
                        "Información",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        vistaEliminar.clickBotonCerrar(e -> vistaEliminar.dispose());
        vistaEliminar.setVisible(true);
    }

    public void abrirListadoGeneral(Component ventanaPadre) {
        if (listaClientes.isEmpty()) {
            JOptionPane.showMessageDialog(
                    ventanaPadre,
                    "No existen clientes registrados.",
                    "Listado General",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        VClienteGeneral vistaGeneral = new VClienteGeneral(listaClientes);
        vistaGeneral.clickBotonCerrar(e -> vistaGeneral.dispose());
        vistaGeneral.setVisible(true);
    }

    private void guardarDatos() {
        File directorio = new File(DIR_ARCHIVOS);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PATH_ARCHIVO))) {
            oos.writeObject(listaClientes);
        } catch (IOException ex) {
            System.err.println("Error al guardar " + PATH_ARCHIVO + ": " + ex.getMessage());
        }
    }
}
