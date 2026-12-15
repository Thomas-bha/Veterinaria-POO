package com.mycompany.veterinaria;

import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.awt.event.KeyListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 * Vista para buscar por ID y eliminar un producto.
 */
public class VProductoEliminar extends JFrame {

    private final JTextField txtIdProducto = new JTextField();
    private final JTextField txtNombre = new JTextField();
    private final JTextField txtCategoria = new JTextField();
    private final JTextField txtPrecio = new JTextField();
    private final JTextField txtStock = new JTextField();
    private final JButton btnEliminar = new JButton("Eliminar");
    private final JButton btnCerrar = new JButton("Cerrar");

    public VProductoEliminar() {
        super("Eliminación de Productos");
        setSize(480, 280);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(0, 2, 8, 8));
        setLocationRelativeTo(null);

        txtNombre.setEditable(false);
        txtCategoria.setEditable(false);
        txtPrecio.setEditable(false);
        txtStock.setEditable(false);
        btnEliminar.setEnabled(false);

        add(new JLabel("ID Producto:"));
        add(txtIdProducto);
        add(new JLabel("Nombre:"));
        add(txtNombre);
        add(new JLabel("Categoría:"));
        add(txtCategoria);
        add(new JLabel("Precio:"));
        add(txtPrecio);
        add(new JLabel("Stock:"));
        add(txtStock);
        add(btnEliminar);
        add(btnCerrar);
    }

    public String getIdProducto() {
        return txtIdProducto.getText().trim();
    }

    public void mostrarDatos(MProducto producto) {
        txtNombre.setText(producto.getNombre() != null ? producto.getNombre() : "");
        txtCategoria.setText(producto.getCategoria() != null ? producto.getCategoria() : "");
        txtPrecio.setText(String.valueOf(producto.getPrecio()));
        txtStock.setText(String.valueOf(producto.getStock()));
    }

    public void limpiarCampos() {
        txtIdProducto.setText("");
        txtNombre.setText("");
        txtCategoria.setText("");
        txtPrecio.setText("");
        txtStock.setText("");
    }

    public void habilitarEliminar(boolean habilitado) {
        btnEliminar.setEnabled(habilitado);
    }

    public void agregarKeyListenerClave(KeyListener listener) {
        txtIdProducto.addKeyListener(listener);
    }

    public void clickBotonEliminar(ActionListener listener) {
        btnEliminar.addActionListener(listener);
    }

    public void clickBotonCerrar(ActionListener listener) {
        btnCerrar.addActionListener(listener);
    }

    public void mostrarMensaje(String mensaje, String titulo, int tipo) {
        JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
    }

    public int confirmarEliminacion(String mensaje) {
        return JOptionPane.showConfirmDialog(
                this,
                mensaje,
                "Confirmación de Eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
    }
}
