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
 * Controlador único para ingreso, eliminación y listado general de mascotas.
 */
public class CMascota {

    private static final String DIR_ARCHIVOS = "ArchivosClinica";
    private static final String PATH_ARCHIVO = DIR_ARCHIVOS + File.separator + "Mascotas.obj";

    private final ArrayList<MMascota> listaMascotas;

    public CMascota(ArrayList<MMascota> listaMascotas) {
        this.listaMascotas = listaMascotas;
    }

    public CMascota(MMascota modelo, VMascota vista, ArrayList<MMascota> listaMascotas) {
        this.listaMascotas = listaMascotas;
        configurarIngreso(vista);
    }

    public CMascota(MMascota modelo, VMascota vista) {
        this(modelo, vista, new ArrayList<>());
    }

    public void abrirIngreso() {
        configurarIngreso(new VMascota());
    }

    private void configurarIngreso(VMascota vista) {
        vista.clickBotonGrabar(e -> {
            if (vista.getIdMascota().isEmpty() || vista.getNombre().isEmpty()) {
                vista.mostrarMensaje(
                        "Debe ingresar el ID y el nombre de la mascota.",
                        "Validación",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            float peso;
            try {
                peso = vista.getPeso();
            } catch (NumberFormatException ex) {
                vista.mostrarMensaje(
                        "El peso debe ser un valor numérico válido.",
                        "Error de formato",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            LocalDate fechaNacimiento;
            try {
                fechaNacimiento = vista.getFechaNacimiento();
            } catch (DateTimeParseException ex) {
                vista.mostrarMensaje(
                        "La fecha de nacimiento debe tener formato AAAA-MM-DD.",
                        "Error de formato",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            MMascota nueva = new MMascota();
            nueva.setIdMascota(vista.getIdMascota());
            nueva.setNombre(vista.getNombre());
            nueva.setPeso(peso);
            nueva.setEspecie(vista.getEspecie());
            nueva.setRaza(vista.getRaza());
            nueva.setSexo(vista.getSexo());
            nueva.setFechaNacimiento(fechaNacimiento);

            MCliente cliente = new MCliente();
            cliente.setNombre(vista.getNombreCliente());
            nueva.setCliente(cliente);

            listaMascotas.add(nueva);
            guardarDatos();
            vista.mostrarMensaje("Guardado correctamente", "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            vista.dispose();
        });

        vista.clickBotonCerrar(e -> vista.dispose());
    }

    public void abrirEliminar() {
        VMascotaEliminar vistaEliminar = new VMascotaEliminar();
        final MMascota[] encontrado = {null};

        vistaEliminar.agregarKeyListenerClave(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() != KeyEvent.VK_ENTER) {
                    return;
                }

                String idMascota = vistaEliminar.getIdMascota();
                encontrado[0] = null;
                vistaEliminar.habilitarEliminar(false);

                if (idMascota.isEmpty()) {
                    vistaEliminar.mostrarMensaje(
                            "Ingrese el ID de la mascota.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    vistaEliminar.limpiarCampos();
                    return;
                }

                for (MMascota mascota : listaMascotas) {
                    if (idMascota.equals(mascota.getIdMascota())) {
                        encontrado[0] = mascota;
                        break;
                    }
                }

                if (encontrado[0] != null) {
                    vistaEliminar.mostrarDatos(encontrado[0]);
                    vistaEliminar.habilitarEliminar(true);
                } else {
                    vistaEliminar.mostrarMensaje(
                            "No se encontró una mascota con ese ID.",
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
                    "¿Está seguro de que desea eliminar la mascota " + encontrado[0].getNombre() + "?");
            if (opcion == JOptionPane.YES_OPTION) {
                listaMascotas.remove(encontrado[0]);
                guardarDatos();
                encontrado[0] = null;
                vistaEliminar.mostrarMensaje(
                        "Mascota eliminada con éxito.",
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
        if (listaMascotas.isEmpty()) {
            JOptionPane.showMessageDialog(
                    ventanaPadre,
                    "No existen mascotas registradas.",
                    "Listado General",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        VMascotaGeneral vistaGeneral = new VMascotaGeneral(listaMascotas);
        vistaGeneral.clickBotonCerrar(e -> vistaGeneral.dispose());
        vistaGeneral.setVisible(true);
    }

    private void guardarDatos() {
        File directorio = new File(DIR_ARCHIVOS);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PATH_ARCHIVO))) {
            oos.writeObject(listaMascotas);
        } catch (IOException ex) {
            System.err.println("Error al guardar " + PATH_ARCHIVO + ": " + ex.getMessage());
        }
    }
}
