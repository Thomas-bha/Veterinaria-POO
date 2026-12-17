package com.mycompany.veterinaria;

import java.awt.Component;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 * Controlador único para ingreso, eliminación y listado general de veterinarios.
 */
public class CVeterinario {

    private static final String DIR_ARCHIVOS = "ArchivosClinica";
    private static final String PATH_ARCHIVO = DIR_ARCHIVOS + File.separator + "Veterinarios.obj";

    private final ArrayList<MVeterinario> listaVeterinarios;

    public CVeterinario(ArrayList<MVeterinario> listaVeterinarios) {
        this.listaVeterinarios = listaVeterinarios;
    }

    public CVeterinario(
            MVeterinario modelo,
            VVeterinario vista,
            ArrayList<MVeterinario> listaVeterinarios) {
        this.listaVeterinarios = listaVeterinarios;
        configurarIngreso(vista);
    }

    public CVeterinario(MVeterinario modelo, VVeterinario vista) {
        this(modelo, vista, new ArrayList<>());
    }

    public void abrirIngreso() {
        configurarIngreso(new VVeterinario());
    }

    private void configurarIngreso(VVeterinario vista) {
        vista.clickBotonGrabar(e -> {
            if (vista.getNombre().isEmpty()) {
                vista.mostrarMensaje(
                        "Debe ingresar el nombre del veterinario.",
                        "Validación",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            MVeterinario nuevo = new MVeterinario();
            int resultado = nuevo.validarCedula(vista.getCedula());
            if (resultado != 0) {
                vista.mostrarMensaje(resultado, "Validación", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int idPersona;
            try {
                idPersona = vista.getIdPersona();
            } catch (NumberFormatException ex) {
                vista.mostrarMensaje(
                        "El ID debe ser un número entero",
                        "Validación",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            nuevo.setIdPersona(idPersona);
            nuevo.setCedula(vista.getCedula());
            nuevo.setNombre(vista.getNombre());
            nuevo.setTelefono(vista.getTelefono());
            nuevo.setCorreo(vista.getCorreo());
            nuevo.setDireccion(vista.getDireccion());
            nuevo.setEspecialidad(vista.getEspecialidad());
            nuevo.setNumeroLicencia(vista.getNumeroLicencia());
            nuevo.setEstado(vista.isEstado());
            listaVeterinarios.add(nuevo);
            guardarDatos();

            vista.mostrarMensaje(0, "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            vista.dispose();
        });

        vista.clickBotonCerrar(e -> vista.dispose());
    }

    public void abrirEliminar() {
        VVeterinarioEliminar vistaEliminar = new VVeterinarioEliminar();
        final MVeterinario[] encontrado = {null};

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

                for (MVeterinario veterinario : listaVeterinarios) {
                    if (cedula.equals(veterinario.getCedula())) {
                        encontrado[0] = veterinario;
                        break;
                    }
                }

                if (encontrado[0] != null) {
                    vistaEliminar.mostrarDatos(encontrado[0]);
                    vistaEliminar.habilitarEliminar(true);
                } else {
                    vistaEliminar.mostrarMensaje(
                            "No se encontró un veterinario con esa cédula.",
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
                    "¿Está seguro de que desea eliminar al veterinario " + encontrado[0].getNombre() + "?");
            if (opcion == JOptionPane.YES_OPTION) {
                listaVeterinarios.remove(encontrado[0]);
                guardarDatos();
                encontrado[0] = null;
                vistaEliminar.mostrarMensaje(
                        "Veterinario eliminado con éxito.",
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
        if (listaVeterinarios.isEmpty()) {
            JOptionPane.showMessageDialog(
                    ventanaPadre,
                    "No existen veterinarios registrados.",
                    "Listado General",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        VVeterinarioGeneral vistaGeneral = new VVeterinarioGeneral(listaVeterinarios);
        vistaGeneral.clickBotonCerrar(e -> vistaGeneral.dispose());
        vistaGeneral.setVisible(true);
    }

    private void guardarDatos() {
        File directorio = new File(DIR_ARCHIVOS);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PATH_ARCHIVO))) {
            oos.writeObject(listaVeterinarios);
        } catch (IOException ex) {
            System.err.println("Error al guardar " + PATH_ARCHIVO + ": " + ex.getMessage());
        }
    }
}
