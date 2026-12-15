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
 * Vista para buscar por cédula y eliminar un veterinario.
 */
public class VVeterinarioEliminar extends JFrame {

    private final JTextField txtCedula = new JTextField();
    private final JTextField txtNombre = new JTextField();
    private final JTextField txtEspecialidad = new JTextField();
    private final JTextField txtNumeroLicencia = new JTextField();
    private final JButton btnEliminar = new JButton("Eliminar");
    private final JButton btnCerrar = new JButton("Cerrar");

    public VVeterinarioEliminar() {
        super("Eliminación de Veterinarios");
        setSize(480, 260);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(0, 2, 8, 8));
        setLocationRelativeTo(null);

        txtNombre.setEditable(false);
        txtEspecialidad.setEditable(false);
        txtNumeroLicencia.setEditable(false);
        btnEliminar.setEnabled(false);

        add(new JLabel("Cédula:"));
        add(txtCedula);
        add(new JLabel("Nombre:"));
        add(txtNombre);
        add(new JLabel("Especialidad:"));
        add(txtEspecialidad);
        add(new JLabel("Número Licencia:"));
        add(txtNumeroLicencia);
        add(btnEliminar);
        add(btnCerrar);
    }

    public String getCedula() {
        return txtCedula.getText().trim();
    }

    public void mostrarDatos(MVeterinario veterinario) {
        txtNombre.setText(veterinario.getNombre() != null ? veterinario.getNombre() : "");
        txtEspecialidad.setText(veterinario.getEspecialidad() != null ? veterinario.getEspecialidad() : "");
        txtNumeroLicencia.setText(veterinario.getNumeroLicencia() != null ? veterinario.getNumeroLicencia() : "");
    }

    public void limpiarCampos() {
        txtCedula.setText("");
        txtNombre.setText("");
        txtEspecialidad.setText("");
        txtNumeroLicencia.setText("");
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
