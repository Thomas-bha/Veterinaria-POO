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
 * Controlador único para ingreso, eliminación y listado general de atenciones ambulatorias.
 */
public class CAtencionAmbulatoria {

    private static final String DIR_ARCHIVOS = "ArchivosClinica";
    private static final String PATH_ARCHIVO = DIR_ARCHIVOS + File.separator + "Atenciones.obj";

    private final ArrayList<MAtencionAmbulatoria> listaAtenciones;

    public CAtencionAmbulatoria(ArrayList<MAtencionAmbulatoria> listaAtenciones) {
        this.listaAtenciones = listaAtenciones;
    }

    public CAtencionAmbulatoria(
            MAtencionAmbulatoria modelo,
            VAtencionAmbulatoria vista,
            ArrayList<MAtencionAmbulatoria> listaAtenciones) {
        this.listaAtenciones = listaAtenciones;
        configurarIngreso(vista);
    }

    public CAtencionAmbulatoria(MAtencionAmbulatoria modelo, VAtencionAmbulatoria vista) {
        this(modelo, vista, new ArrayList<>());
    }

    public void abrirIngreso() {
        configurarIngreso(new VAtencionAmbulatoria());
    }

    private void configurarIngreso(VAtencionAmbulatoria vista) {
        vista.clickBotonGrabar(e -> {
            if (vista.getIdAtencionTexto().isEmpty()) {
                vista.mostrarMensaje(
                        "Debe ingresar el ID de la atención.",
                        "Validación",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            int idAtencion;
            int idVeterinario;
            double costo;
            try {
                idAtencion = vista.getIdAtencion();
                idVeterinario = vista.getIdVeterinario();
                costo = vista.getCosto();
            } catch (NumberFormatException ex) {
                vista.mostrarMensaje(
                        "ID Atención, ID Veterinario y Costo deben ser valores numéricos válidos.",
                        "Error de formato",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            LocalDate fecha;
            try {
                fecha = vista.getFecha();
            } catch (DateTimeParseException ex) {
                vista.mostrarMensaje(
                        "La fecha debe tener formato AAAA-MM-DD.",
                        "Error de formato",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            MAtencionAmbulatoria nueva = new MAtencionAmbulatoria();
            nueva.setIdAtencion(idAtencion);
            nueva.setFecha(fecha);
            nueva.setMotivoConsulta(vista.getMotivoConsulta());
            nueva.setDiagnostico(vista.getDiagnostico());
            nueva.setTratamiento(vista.getTratamiento());
            nueva.setCosto(costo);

            MMascota mascota = new MMascota();
            mascota.setIdMascota(vista.getIdMascota());
            nueva.setMascota(mascota);

            MVeterinario veterinario = new MVeterinario(
                    "",
                    "",
                    true,
                    idVeterinario,
                    "",
                    "",
                    "",
                    "",
                    ""
            );
            nueva.setVeterinario(veterinario);

            listaAtenciones.add(nueva);
            guardarDatos();
            vista.mostrarMensaje("Guardado correctamente", "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            vista.dispose();
        });

        vista.clickBotonCerrar(e -> vista.dispose());
    }

    public void abrirEliminar() {
        VAtencionEliminar vistaEliminar = new VAtencionEliminar();
        final MAtencionAmbulatoria[] encontrado = {null};

        vistaEliminar.agregarKeyListenerClave(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() != KeyEvent.VK_ENTER) {
                    return;
                }

                String idTexto = vistaEliminar.getIdAtencion();
                encontrado[0] = null;
                vistaEliminar.habilitarEliminar(false);

                if (idTexto.isEmpty()) {
                    vistaEliminar.mostrarMensaje(
                            "Ingrese el ID de la atención.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    vistaEliminar.limpiarCampos();
                    return;
                }

                int idBuscado;
                try {
                    idBuscado = Integer.parseInt(idTexto);
                } catch (NumberFormatException ex) {
                    vistaEliminar.mostrarMensaje(
                            "El ID debe ser un número entero válido.",
                            "Error de formato",
                            JOptionPane.ERROR_MESSAGE);
                    vistaEliminar.limpiarCampos();
                    return;
                }

                for (MAtencionAmbulatoria atencion : listaAtenciones) {
                    if (atencion.getIdAtencion() == idBuscado) {
                        encontrado[0] = atencion;
                        break;
                    }
                }

                if (encontrado[0] != null) {
                    vistaEliminar.mostrarDatos(encontrado[0]);
                    vistaEliminar.habilitarEliminar(true);
                } else {
                    vistaEliminar.mostrarMensaje(
                            "No se encontró una atención con ese ID.",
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
                    "¿Está seguro de que desea eliminar la atención #" + encontrado[0].getIdAtencion() + "?");
            if (opcion == JOptionPane.YES_OPTION) {
                listaAtenciones.remove(encontrado[0]);
                guardarDatos();
                encontrado[0] = null;
                vistaEliminar.mostrarMensaje(
                        "Atención eliminada con éxito.",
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
        if (listaAtenciones.isEmpty()) {
            JOptionPane.showMessageDialog(
                    ventanaPadre,
                    "No existen atenciones registradas.",
                    "Listado General",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        VAtencionGeneral vistaGeneral = new VAtencionGeneral(listaAtenciones);
        vistaGeneral.clickBotonCerrar(e -> vistaGeneral.dispose());
        vistaGeneral.setVisible(true);
    }

    private void guardarDatos() {
        File directorio = new File(DIR_ARCHIVOS);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PATH_ARCHIVO))) {
            oos.writeObject(listaAtenciones);
        } catch (IOException ex) {
            System.err.println("Error al guardar " + PATH_ARCHIVO + ": " + ex.getMessage());
        }
    }
}
