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
 * Controlador único para ingreso, eliminación y listado general de productos.
 */
public class CProducto {

    private static final String DIR_ARCHIVOS = "ArchivosClinica";
    private static final String PATH_ARCHIVO = DIR_ARCHIVOS + File.separator + "Productos.obj";

    private final ArrayList<MProducto> listaProductos;

    public CProducto(ArrayList<MProducto> listaProductos) {
        this.listaProductos = listaProductos;
    }

    public CProducto(MProducto modelo, VProducto vista, ArrayList<MProducto> listaProductos) {
        this.listaProductos = listaProductos;
        configurarIngreso(vista);
    }

    public CProducto(MProducto modelo, VProducto vista) {
        this(modelo, vista, new ArrayList<>());
    }

    public void abrirIngreso() {
        configurarIngreso(new VProducto());
    }

    private void configurarIngreso(VProducto vista) {
        vista.clickBotonFoto(e -> vista.seleccionarFoto());

        vista.clickBotonGrabar(e -> {
            if (vista.getIdProducto().isEmpty() || vista.getNombre().isEmpty()) {
                vista.mostrarMensaje(
                        "Debe ingresar el ID y el nombre del producto.",
                        "Validación",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            int idProducto;
            double precio;
            int stock;
            try {
                idProducto = Integer.parseInt(vista.getIdProducto());
                precio = Double.parseDouble(vista.getPrecio());
                stock = Integer.parseInt(vista.getStock());
            } catch (NumberFormatException ex) {
                vista.mostrarMensaje(
                        "ID Producto, Precio y Stock deben ser valores numéricos válidos.",
                        "Error de formato",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            MProducto nuevo = new MProducto();
            nuevo.setIdProducto(idProducto);
            nuevo.setNombre(vista.getNombre());
            nuevo.setDescripcion(vista.getDescripcion());
            nuevo.setCategoria(vista.getCategoria());
            nuevo.setPrecio(precio);
            nuevo.setStock(stock);
            listaProductos.add(nuevo);
            guardarDatos();

            vista.mostrarMensaje(
                    "Datos guardados correctamente",
                    "Mensaje",
                    JOptionPane.INFORMATION_MESSAGE);
            vista.dispose();
        });

        vista.clickBotonCerrar(e -> vista.dispose());
    }

    public void abrirEliminar() {
        VProductoEliminar vistaEliminar = new VProductoEliminar();
        final MProducto[] encontrado = {null};

        vistaEliminar.agregarKeyListenerClave(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() != KeyEvent.VK_ENTER) {
                    return;
                }

                String idTexto = vistaEliminar.getIdProducto();
                encontrado[0] = null;
                vistaEliminar.habilitarEliminar(false);

                if (idTexto.isEmpty()) {
                    vistaEliminar.mostrarMensaje(
                            "Ingrese el ID del producto.",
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

                for (MProducto producto : listaProductos) {
                    if (producto.getIdProducto() == idBuscado) {
                        encontrado[0] = producto;
                        break;
                    }
                }

                if (encontrado[0] != null) {
                    vistaEliminar.mostrarDatos(encontrado[0]);
                    vistaEliminar.habilitarEliminar(true);
                } else {
                    vistaEliminar.mostrarMensaje(
                            "No se encontró un producto con ese ID.",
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
                    "¿Está seguro de que desea eliminar el producto " + encontrado[0].getNombre() + "?");
            if (opcion == JOptionPane.YES_OPTION) {
                listaProductos.remove(encontrado[0]);
                guardarDatos();
                encontrado[0] = null;
                vistaEliminar.mostrarMensaje(
                        "Producto eliminado con éxito.",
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
        if (listaProductos.isEmpty()) {
            JOptionPane.showMessageDialog(
                    ventanaPadre,
                    "No existen productos registrados.",
                    "Listado General",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        VProductoGeneral vistaGeneral = new VProductoGeneral(listaProductos);
        vistaGeneral.clickBotonCerrar(e -> vistaGeneral.dispose());
        vistaGeneral.setVisible(true);
    }

    private void guardarDatos() {
        File directorio = new File(DIR_ARCHIVOS);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PATH_ARCHIVO))) {
            oos.writeObject(listaProductos);
        } catch (IOException ex) {
            System.err.println("Error al guardar " + PATH_ARCHIVO + ": " + ex.getMessage());
        }
    }
}
