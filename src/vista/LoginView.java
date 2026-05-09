package vista;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {

    public JTextField txtUsuario;
    public JPasswordField txtPassword;
    public JButton btnIngresar;

    public LoginView() {

        setTitle("LOGIN");
        setSize(350,250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(30,30,30));

        JLabel lblTitulo = new JLabel("INICIO DE SESIÓN");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBounds(90,20,200,30);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setForeground(Color.WHITE);
        lblUsuario.setBounds(40,70,100,25);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(120,70,150,25);

        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setForeground(Color.WHITE);
        lblPass.setBounds(40,110,100,25);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(120,110,150,25);

        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(110,160,120,30);

        panel.add(lblTitulo);
        panel.add(lblUsuario);
        panel.add(txtUsuario);
        panel.add(lblPass);
        panel.add(txtPassword);
        panel.add(btnIngresar);

        add(panel);
    }
}