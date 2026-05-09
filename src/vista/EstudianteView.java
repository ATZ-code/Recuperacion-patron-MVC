package vista;

import javax.swing.*;

public class EstudianteView extends JFrame {

    public JTextField txtDocumento, txtNombre, txtCorreo;
    public JButton btnGuardar, btnConsultar, btnEliminar;
    public JTextArea area;

    public EstudianteView() {

        setTitle("GESTIÓN ESTUDIANTES");
        setSize(450,450);
        setLocationRelativeTo(null);

        setLayout(null);

        JLabel l1 = new JLabel("Documento");
        l1.setBounds(20,20,100,25);
        add(l1);

        txtDocumento = new JTextField();
        txtDocumento.setBounds(120,20,200,25);
        add(txtDocumento);

        JLabel l2 = new JLabel("Nombre");
        l2.setBounds(20,60,100,25);
        add(l2);

        txtNombre = new JTextField();
        txtNombre.setBounds(120,60,200,25);
        add(txtNombre);

        JLabel l3 = new JLabel("Correo");
        l3.setBounds(20,100,100,25);
        add(l3);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(120,100,200,25);
        add(txtCorreo);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(20,150,100,30);
        add(btnGuardar);

        btnConsultar = new JButton("Consultar");
        btnConsultar.setBounds(140,150,100,30);
        add(btnConsultar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(260,150,100,30);
        add(btnEliminar);

        area = new JTextArea();
        JScrollPane scroll = new JScrollPane(area);
        scroll.setBounds(20,210,380,160);

        add(scroll);
    }
}