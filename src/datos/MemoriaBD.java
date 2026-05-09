package datos;

import java.util.ArrayList;
import modelo.Usuario;
import modelo.Estudiante;
import modelo.Curso;

public class MemoriaBD {

    public static ArrayList<Usuario> usuarios = new ArrayList<>();
    public static ArrayList<Estudiante> estudiantes = new ArrayList<>();
    public static ArrayList<Curso> cursos = new ArrayList<>();

    static {
        usuarios.add(new Usuario("admin", "1234"));
    }
}