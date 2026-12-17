package com.mycompany.veterinaria;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 * Controlador del menú principal: dueño de las listas en memoria y enrutador MVC.
 */
public class CMenuPrincipal implements ActionListener {

    private static final String DIR_ARCHIVOS = "ArchivosClinica";
    private static final String PATH_CLIENTES = DIR_ARCHIVOS + File.separator + "Clientes.obj";
    private static final String PATH_VETERINARIOS = DIR_ARCHIVOS + File.separator + "Veterinarios.obj";
    private static final String PATH_MASCOTAS = DIR_ARCHIVOS + File.separator + "Mascotas.obj";
    private static final String PATH_PRODUCTOS = DIR_ARCHIVOS + File.separator + "Productos.obj";
    private static final String PATH_ATENCIONES = DIR_ARCHIVOS + File.separator + "Atenciones.obj";

    private final VMenuPrincipal vista;
    private final ArrayList<MCliente> listaClientes;
    private final ArrayList<MVeterinario> listaVeterinarios;
    private final ArrayList<MMascota> listaMascotas;
    private final ArrayList<MProducto> listaProductos;
    private final ArrayList<MAtencionAmbulatoria> listaAtenciones;

    private final CCliente cCliente;
    private final CVeterinario cVeterinario;
    private final CMascota cMascota;
    private final CProducto cProducto;
    private final CAtencionAmbulatoria cAtencion;

    public CMenuPrincipal(VMenuPrincipal vista) {
        this.vista = vista;
        this.listaClientes = new ArrayList<>();
        this.listaVeterinarios = new ArrayList<>();
        this.listaMascotas = new ArrayList<>();
        this.listaProductos = new ArrayList<>();
        this.listaAtenciones = new ArrayList<>();

        cargarDatos();

        this.cCliente = new CCliente(listaClientes);
        this.cVeterinario = new CVeterinario(listaVeterinarios);
        this.cMascota = new CMascota(listaMascotas);
        this.cProducto = new CProducto(listaProductos);
        this.cAtencion = new CAtencionAmbulatoria(listaAtenciones);

        vista.salir.addActionListener(this);
        vista.acercaDe.addActionListener(this);

        // Clientes
        vista.ingresoClientes.addActionListener(this);
        vista.eliminarClientes.addActionListener(this);
        vista.listarClientesGeneral.addActionListener(this);

        // Veterinarios
        vista.ingresoVeterinarios.addActionListener(this);
        vista.eliminarVeterinarios.addActionListener(this);
        vista.listarVeterinariosGeneral.addActionListener(this);

        // Mascotas
        vista.ingresoMascota.addActionListener(this);
        vista.eliminarMascota.addActionListener(this);
        vista.listarMascotaGeneral.addActionListener(this);

        // Productos
        vista.ingresoProducto.addActionListener(this);
        vista.eliminarProducto.addActionListener(this);
        vista.listarProductoGeneral.addActionListener(this);

        // Atenciones Ambulatorias
        vista.ingresoAtenciones.addActionListener(this);
        vista.eliminarAtenciones.addActionListener(this);
        vista.listarAtencionesGeneral.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object fuente = e.getSource();

        // Archivo
        if (fuente == vista.salir) {
            System.exit(0);
        }

        // Clientes
        if (fuente == vista.ingresoClientes) {
            cCliente.abrirIngreso();
        } else if (fuente == vista.eliminarClientes) {
            cCliente.abrirEliminar();
        } else if (fuente == vista.listarClientesGeneral) {
            cCliente.abrirListadoGeneral(vista);
        }

        // Veterinarios
        if (fuente == vista.ingresoVeterinarios) {
            cVeterinario.abrirIngreso();
        } else if (fuente == vista.eliminarVeterinarios) {
            cVeterinario.abrirEliminar();
        } else if (fuente == vista.listarVeterinariosGeneral) {
            cVeterinario.abrirListadoGeneral(vista);
        }

        // Mascotas
        if (fuente == vista.ingresoMascota) {
            cMascota.abrirIngreso();
        } else if (fuente == vista.eliminarMascota) {
            cMascota.abrirEliminar();
        } else if (fuente == vista.listarMascotaGeneral) {
            cMascota.abrirListadoGeneral(vista);
        }

        // Productos
        if (fuente == vista.ingresoProducto) {
            cProducto.abrirIngreso();
        } else if (fuente == vista.eliminarProducto) {
            cProducto.abrirEliminar();
        } else if (fuente == vista.listarProductoGeneral) {
            cProducto.abrirListadoGeneral(vista);
        }

        // Atenciones Ambulatorias
        if (fuente == vista.ingresoAtenciones) {
            cAtencion.abrirIngreso();
        } else if (fuente == vista.eliminarAtenciones) {
            cAtencion.abrirEliminar();
        } else if (fuente == vista.listarAtencionesGeneral) {
            cAtencion.abrirListadoGeneral(vista);
        }

        // Ayuda
        if (fuente == vista.acercaDe) {
            String mensajeAcercaDe = "*** Veterinaria POO ***\n"
                    + "Desarrollado por: Thomas Loor \n"
                    + "UPS - 2026";
            JOptionPane.showMessageDialog(vista, mensajeAcercaDe,
                    "Acerca de", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void cargarDatos() {
        cargarLista(PATH_CLIENTES, listaClientes);
        cargarLista(PATH_VETERINARIOS, listaVeterinarios);
        cargarLista(PATH_MASCOTAS, listaMascotas);
        cargarLista(PATH_PRODUCTOS, listaProductos);
        cargarLista(PATH_ATENCIONES, listaAtenciones);
    }

    @SuppressWarnings("unchecked")
    private <T> void cargarLista(String ruta, ArrayList<T> destino) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ruta))) {
            Object obj = ois.readObject();
            if (obj instanceof ArrayList<?>) {
                destino.addAll((ArrayList<T>) obj);
            }
        } catch (FileNotFoundException ex) {
            // Primera ejecución: el archivo aún no existe, la lista permanece vacía.
        } catch (IOException | ClassNotFoundException ex) {
            System.err.println("Error al cargar " + ruta + ": " + ex.getMessage());
        }
    }
}
