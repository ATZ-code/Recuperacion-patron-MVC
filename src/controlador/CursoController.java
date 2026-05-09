package controlador;

import vista.CursoView;
import modelo.Curso;
import datos.MemoriaBD;

import javax.swing.*;
import java.awt.event.*;

public class CursoController implements ActionListener {

    private CursoView vista;

    public CursoController(CursoView vista) {

        this.vista = vista;

        vista.btnGuardar.addActionListener(this);
        vista.btnConsultar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.btnGuardar) {

            Curso c = new Curso(
                    vista.txtCodigo.getText(),
                    vista.txtNombre.getText(),
                    Integer.parseInt(vista.txtIntensidad.getText())
            );

            MemoriaBD.cursos.add(c);

            JOptionPane.showMessageDialog(null,
                    "Curso guardado");
        }

        if (e.getSource() == vista.btnConsultar) {

            vista.area.setText("");

            for (Curso c : MemoriaBD.cursos) {
                vista.area.append(c.toString() + "\n");
            }
        }
    }
}