package controlador;

import vista.EstudianteView;
import modelo.Estudiante;
import datos.MemoriaBD;

import javax.swing.*;
import java.awt.event.*;

public class EstudiantesController implements ActionListener {

    private EstudianteView vista;

    public EstudiantesController(EstudianteView vista) {

        this.vista = vista;

        vista.btnGuardar.addActionListener(this);
        vista.btnConsultar.addActionListener(this);
        vista.btnEliminar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.btnGuardar) {

            Estudiante est = new Estudiante(
                    vista.txtDocumento.getText(),
                    vista.txtNombre.getText(),
                    vista.txtCorreo.getText()
            );

            MemoriaBD.estudiantes.add(est);

            JOptionPane.showMessageDialog(null,
                    "Estudiante guardado");
        }

        if (e.getSource() == vista.btnConsultar) {

            vista.area.setText("");

            for (Estudiante est : MemoriaBD.estudiantes) {
                vista.area.append(est.toString() + "\n");
            }
        }

        if (e.getSource() == vista.btnEliminar) {

            String doc = vista.txtDocumento.getText();

            MemoriaBD.estudiantes.removeIf(
                    est -> est.getDocumento().equals(doc));

            JOptionPane.showMessageDialog(null,
                    "Estudiante eliminado");
        }
    }
}