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
 * Vista de listado general de productos (3 columnas).
 */
public class VProductoGeneral extends JFrame {

    private final JButton btnCerrar = new JButton("Cerrar");

    public VProductoGeneral(ArrayList<MProducto> listaProductos) {
        super("Listado General de Productos");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        DefaultTableModel modeloTabla = new DefaultTableModel(
                new Object[]{"ID", "Nombre", "Precio"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (MProducto producto : listaProductos) {
            modeloTabla.addRow(new Object[]{
                producto.getIdProducto(),
                producto.getNombre(),
                producto.getPrecio()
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
