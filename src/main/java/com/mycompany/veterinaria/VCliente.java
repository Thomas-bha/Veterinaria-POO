package com.mycompany.veterinaria;

import javax.swing.*; // COMPONENTES GRAFICOS
import java.awt.*;    // LAYOUT
import java.awt.event.ActionListener; // CLICK DE LOS BOTONES
import java.time.LocalDate;

public class VCliente extends JFrame 
{
    private JTextField txtId = new JTextField();
    private JTextField txtCedula = new JTextField();
    private JTextField txtRegistro = new JTextField();
    private JTextField txtNombre = new JTextField();
    private JTextField txtTelefono = new JTextField();
    private JTextField txtCorreo = new JTextField();
    private JTextField txtDireccion = new JTextField();
    private JButton btnGrabar = new JButton("Grabar");
    private JButton btnCerrar = new JButton("Cerrar");

    public VCliente() 
    {
        // Configuración de la ventana
        super.setTitle("Ingreso Clientes"); // TITULO
        super.setSize(500, 150); // TAMAÑO
        super.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // FUNCIONA LA X DEL FRAME
        super.setLayout(new GridLayout(0, 4)); // DEFINO LAYOUT
        super.setLocationRelativeTo(null); // CENTRADA
        
        // Agregar componentes
        /* OTRA FORMA DE INSTANCIAR Y AÑADIR UNA ETIQUETA
        JLabel labCedula;
        labCedula=new JLabel("Cedula:");
        add (labCedula);*/
               
        add(new JLabel("Id:")); // ETIQUETA
        add(txtId);
        add(new JLabel("Fecha de registro:")); 
        add(txtRegistro);
        add(new JLabel("Cédula:")); 
        add(txtCedula);
        add(new JLabel("Nombre:"));
        add(txtNombre);
        add(new JLabel("Telefono:")); 
        add(txtTelefono);
        add(new JLabel("Correo:"));
        add(txtCorreo);
        add(new JLabel("Direccion:"));
        add(txtDireccion);
        add(btnGrabar);
        add(btnCerrar);
        
        // Hacer visible la ventana
        setVisible(true);
    }
    


    public String mostrarMensaje(int tipo, String titulo, int icono)
    // METODO QUE DEVUELVE UNA CADENA QUE ESPECIFICA EL ERROR
    {
        String mensaje = "null";

        switch (tipo)
        {
            case 0:
                mensaje = "Datos guardados correctamente...";
                break;
            case 1:
                mensaje = "Cédula no tiene 10 dígitos";
                break;
            case 2:
                mensaje = "Cédula no es numérica";
                break;
            case 3:
                mensaje = "Cédula inválida";
                break;
            default:
                break;
        }
        JOptionPane.showMessageDialog(this, mensaje, titulo, icono);
        return mensaje;
    }

    public void mostrarMensaje(String mensaje, String titulo, int icono)
    {
        JOptionPane.showMessageDialog(this, mensaje, titulo, icono);
    }

    public String getIdTexto()
    {
        return txtId.getText().trim();
    }
    public String getRegistroTexto()
    {
        return txtRegistro.getText().trim();
    }
    public int getId() // TOMO EL VALOR DEL CAMPO CEDULA 
    {
        return Integer.parseInt(txtId.getText().trim());
    }
    public String getCedula() 
    {
        return txtCedula.getText().trim();
    }
    public LocalDate getRegistro() 
    {
        return LocalDate.parse(txtRegistro.getText().trim());
    }

    public String getNombre() // TOMO VALOR CAMPO NOMBRE
    {
        return txtNombre.getText().trim();
    }
    public String getTelefono()
    {
        return txtTelefono.getText().trim();
    }
    public String getCorreo()
    {
        return txtCorreo.getText().trim();
    }
    public String getDireccion()
    {
        return txtDireccion.getText().trim();
    }
    
    
    public void setId(String cad) 
    {
        txtId.setText(cad);
    }
    public void setRegistro(String cad) 
    {
        txtRegistro.setText(cad);
    }
    
    public void setCedula(String cad)
    {
        txtCedula.setText(cad);
    }
    
    public void setNombre(String cad)
    {
        txtNombre.setText(cad);
    }
    public void setTelefono(String cad)
    {
        txtTelefono.setText(cad);
    }
    public void setCorreo(String cad)
    {
        txtCorreo.setText(cad);
    }
    public void setDireccion(String cad)
    {
        txtDireccion.setText(cad);
    }

    
    public void clickBotonGrabar(ActionListener listener) // ACTIVO ESCUCHADOR DEL CLICK
    {                                                               // GRABAR
        btnGrabar.addActionListener(listener);
    }

    public void clickBotonCerrar(ActionListener listener) // ACTIVO ESCUCHADOR CLICK
    {                                                               // CERRAR
        btnCerrar.addActionListener(listener);
    }
}