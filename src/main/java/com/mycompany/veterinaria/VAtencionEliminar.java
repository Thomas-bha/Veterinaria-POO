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
 * Vista para buscar por ID y eliminar una atención ambulatoria.
 */
public class VAtencionEliminar extends JFrame {

    private final JTextField txtIdAtencion = new JTextField();
    private final JTextField txtFecha = new JTextField();
    private final JTextField txtMotivo = new JTextField();
    private final JTextField txtDiagnostico = new JTextField();
    private final JTextField txtCosto = new JTextField();
    private final JButton btnEliminar = new JButton("Eliminar");
    private final JButton btnCerrar = new JButton("Cerrar");

    public VAtencionEliminar() {
        super("Eliminación de Atenciones Ambulatorias");
        setSize(480, 280);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(0, 2, 8, 8));
        setLocationRelativeTo(null);

        txtFecha.setEditable(false);
        txtMotivo.setEditable(false);
        txtDiagnostico.setEditable(false);
        txtCosto.setEditable(false);
        btnEliminar.setEnabled(false);

        add(new JLabel("ID Atención:"));
        add(txtIdAtencion);
        add(new JLabel("Fecha:"));
        add(txtFecha);
        add(new JLabel("Motivo Consulta:"));
        add(txtMotivo);
        add(new JLabel("Diagnóstico:"));
        add(txtDiagnostico);
        add(new JLabel("Costo ($):"));
        add(txtCosto);
        add(btnEliminar);
        add(btnCerrar);
    }

    public String getIdAtencion() {
        return txtIdAtencion.getText().trim();
    }

    public void mostrarDatos(MAtencionAmbulatoria atencion) {
        txtFecha.setText(atencion.getFecha() != null ? atencion.getFecha().toString() : "");
        txtMotivo.setText(atencion.getMotivoConsulta() != null ? atencion.getMotivoConsulta() : "");
        txtDiagnostico.setText(atencion.getDiagnostico() != null ? atencion.getDiagnostico() : "");
        txtCosto.setText(String.valueOf(atencion.getCosto()));
    }

    public void limpiarCampos() {
        txtIdAtencion.setText("");
        txtFecha.setText("");
        txtMotivo.setText("");
        txtDiagnostico.setText("");
        txtCosto.setText("");
    }

    public void habilitarEliminar(boolean habilitado) {
        btnEliminar.setEnabled(habilitado);
    }

    public void agregarKeyListenerClave(KeyListener listener) {
        txtIdAtencion.addKeyListener(listener);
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
