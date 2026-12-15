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
 * Vista para buscar por ID y eliminar una mascota.
 */
public class VMascotaEliminar extends JFrame {

    private final JTextField txtIdMascota = new JTextField();
    private final JTextField txtNombre = new JTextField();
    private final JTextField txtEspecie = new JTextField();
    private final JTextField txtRaza = new JTextField();
    private final JButton btnEliminar = new JButton("Eliminar");
    private final JButton btnCerrar = new JButton("Cerrar");

    public VMascotaEliminar() {
        super("Eliminación de Mascotas");
        setSize(480, 260);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(0, 2, 8, 8));
        setLocationRelativeTo(null);

        txtNombre.setEditable(false);
        txtEspecie.setEditable(false);
        txtRaza.setEditable(false);
        btnEliminar.setEnabled(false);

        add(new JLabel("ID Mascota:"));
        add(txtIdMascota);
        add(new JLabel("Nombre:"));
        add(txtNombre);
        add(new JLabel("Especie:"));
        add(txtEspecie);
        add(new JLabel("Raza:"));
        add(txtRaza);
        add(btnEliminar);
        add(btnCerrar);
    }

    public String getIdMascota() {
        return txtIdMascota.getText().trim();
    }

    public void mostrarDatos(MMascota mascota) {
        txtNombre.setText(mascota.getNombre() != null ? mascota.getNombre() : "");
        txtEspecie.setText(mascota.getEspecie() != null ? mascota.getEspecie() : "");
        txtRaza.setText(mascota.getRaza() != null ? mascota.getRaza() : "");
    }

    public void limpiarCampos() {
        txtIdMascota.setText("");
        txtNombre.setText("");
        txtEspecie.setText("");
        txtRaza.setText("");
    }

    public void habilitarEliminar(boolean habilitado) {
        btnEliminar.setEnabled(habilitado);
    }

    public void agregarKeyListenerClave(KeyListener listener) {
        txtIdMascota.addKeyListener(listener);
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
