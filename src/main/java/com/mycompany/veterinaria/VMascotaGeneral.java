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
 * Vista de listado general de mascotas (3 columnas).
 */
public class VMascotaGeneral extends JFrame {

    private final JButton btnCerrar = new JButton("Cerrar");

    public VMascotaGeneral(ArrayList<MMascota> listaMascotas) {
        super("Listado General de Mascotas");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        DefaultTableModel modeloTabla = new DefaultTableModel(
                new Object[]{"ID", "Nombre", "Especie"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (MMascota mascota : listaMascotas) {
            modeloTabla.addRow(new Object[]{
                mascota.getIdMascota(),
                mascota.getNombre(),
                mascota.getEspecie()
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
