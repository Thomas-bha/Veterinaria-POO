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
 * Vista para buscar por cédula y eliminar un cliente.
 */
public class VClienteEliminar extends JFrame {

    private final JTextField txtCedula = new JTextField();
    private final JTextField txtNombre = new JTextField();
    private final JTextField txtTelefono = new JTextField();
    private final JTextField txtDireccion = new JTextField();
    private final JTextField txtFechaRegistro = new JTextField();
    private final JButton btnEliminar = new JButton("Eliminar");
    private final JButton btnCerrar = new JButton("Cerrar");

    public VClienteEliminar() {
        super("Eliminación de Clientes");
        setSize(480, 280);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(0, 2, 8, 8));
        setLocationRelativeTo(null);

        txtNombre.setEditable(false);
        txtTelefono.setEditable(false);
        txtDireccion.setEditable(false);
        txtFechaRegistro.setEditable(false);
        btnEliminar.setEnabled(false);

        add(new JLabel("Cédula:"));
        add(txtCedula);
        add(new JLabel("Nombre:"));
        add(txtNombre);
        add(new JLabel("Teléfono:"));
        add(txtTelefono);
        add(new JLabel("Dirección:"));
        add(txtDireccion);
        add(new JLabel("Fecha de Registro:"));
        add(txtFechaRegistro);
        add(btnEliminar);
        add(btnCerrar);
    }

    public String getCedula() {
        return txtCedula.getText().trim();
    }

    public void mostrarDatos(MCliente cliente) {
        txtNombre.setText(cliente.getNombre() != null ? cliente.getNombre() : "");
        txtTelefono.setText(cliente.getTelefono() != null ? cliente.getTelefono() : "");
        txtDireccion.setText(cliente.getDireccion() != null ? cliente.getDireccion() : "");
        txtFechaRegistro.setText(cliente.getFechaRegistro() != null ? cliente.getFechaRegistro().toString() : "");
    }

    public void limpiarCampos() {
        txtCedula.setText("");
        txtNombre.setText("");
        txtTelefono.setText("");
        txtDireccion.setText("");
        txtFechaRegistro.setText("");
    }

    public void habilitarEliminar(boolean habilitado) {
        btnEliminar.setEnabled(habilitado);
    }

    public void agregarKeyListenerClave(KeyListener listener) {
        txtCedula.addKeyListener(listener);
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
