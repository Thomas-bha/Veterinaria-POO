package com.mycompany.veterinaria;

import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Vista de listado general de veterinarios (3 columnas).
 */
public class VVeterinarioGeneral extends JFrame {

    private final JButton btnCerrar = new JButton("Cerrar");

    public VVeterinarioGeneral(ArrayList<MVeterinario> listaVeterinarios) {
        super("Listado General de Veterinarios");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        DefaultTableModel modeloTabla = new DefaultTableModel(
                new Object[]{"Cédula", "Nombre", "Especialidad"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (MVeterinario veterinario : listaVeterinarios) {
            modeloTabla.addRow(new Object[]{
                veterinario.getCedula(),
                veterinario.getNombre(),
                veterinario.getEspecialidad()
            });
        }

        JTable tabla = new JTable(modeloTabla);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(btnCerrar, BorderLayout.SOUTH);
    }

    public void clickBotonCerrar(ActionListener listener) {
        btnCerrar.addActionListener(listener);
    }
}
