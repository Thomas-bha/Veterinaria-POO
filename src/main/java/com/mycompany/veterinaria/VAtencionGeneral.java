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
 * Vista de listado general de atenciones ambulatorias (3 columnas).
 */
public class VAtencionGeneral extends JFrame {

    private final JButton btnCerrar = new JButton("Cerrar");

    public VAtencionGeneral(ArrayList<MAtencionAmbulatoria> listaAtenciones) {
        super("Listado General de Atenciones Ambulatorias");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        DefaultTableModel modeloTabla = new DefaultTableModel(
                new Object[]{"ID", "Fecha", "Motivo"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (MAtencionAmbulatoria atencion : listaAtenciones) {
            modeloTabla.addRow(new Object[]{
                atencion.getIdAtencion(),
                atencion.getFecha(),
                atencion.getMotivoConsulta()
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
