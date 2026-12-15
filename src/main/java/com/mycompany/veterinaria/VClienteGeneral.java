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
 * Vista de listado general de clientes (3 columnas).
 */
public class VClienteGeneral extends JFrame {

    private final JButton btnCerrar = new JButton("Cerrar");

    public VClienteGeneral(ArrayList<MCliente> listaClientes) {
        super("Listado General de Clientes");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        DefaultTableModel modeloTabla = new DefaultTableModel(
                new Object[]{"Cédula", "Nombre", "Fecha de Registro"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (MCliente cliente : listaClientes) {
            modeloTabla.addRow(new Object[]{
                cliente.getCedula(),
                cliente.getNombre(),
                cliente.getFechaRegistro()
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
