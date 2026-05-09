package controlador;

import vista.LoginView;
import vista.EstudianteView;
import vista.CursoView;
import datos.MemoriaBD;
import modelo.Usuario;

import javax.swing.*;
import java.awt.event.*;

public class LoginController implements ActionListener {

    private LoginView vista;

    public LoginController(LoginView vista) {
        this.vista = vista;
        this.vista.btnIngresar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String usuario = vista.txtUsuario.getText();
        String pass = new String(vista.txtPassword.getPassword());

        for (Usuario u : MemoriaBD.usuarios) {

            if (u.getUsuario().equals(usuario)
                    && u.getContraseña().equals(pass)) {

                JOptionPane.showMessageDialog(null,
                        "Bienvenido");

                EstudianteView ev = new EstudianteView();
                new EstudiantesController(ev);
                ev.setVisible(true);

                CursoView cv = new CursoView();
                new CursoController(cv);
                cv.setVisible(true);

                vista.dispose();
                return;
            }
        }

        JOptionPane.showMessageDialog(null,
                "Credenciales incorrectas");
    }
}