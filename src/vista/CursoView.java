package vista;

import javax.swing.*;

public class CursoView extends JFrame {

    public JTextField txtCodigo, txtNombre, txtIntensidad;
    public JButton btnGuardar, btnConsultar;
    public JTextArea area;

    public CursoView() {

        setTitle("GESTIÓN CURSOS");
        setSize(450,400);
        setLocationRelativeTo(null);

        setLayout(null);

        JLabel l1 = new JLabel("Código");
        l1.setBounds(20,20,100,25);
        add(l1);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(120,20,200,25);
        add(txtCodigo);

        JLabel l2 = new JLabel("Nombre");
        l2.setBounds(20,60,100,25);
        add(l2);

        txtNombre = new JTextField();
        txtNombre.setBounds(120,60,200,25);
        add(txtNombre);

        JLabel l3 = new JLabel("Intensidad");
        l3.setBounds(20,100,100,25);
        add(l3);

        txtIntensidad = new JTextField();
        txtIntensidad.setBounds(120,100,200,25);
        add(txtIntensidad);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(50,150,120,30);
        add(btnGuardar);

        btnConsultar = new JButton("Consultar");
        btnConsultar.setBounds(200,150,120,30);
        add(btnConsultar);

        area = new JTextArea();

        JScrollPane scroll = new JScrollPane(area);
        scroll.setBounds(20,210,380,120);

        add(scroll);
    }
}