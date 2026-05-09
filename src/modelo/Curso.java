package modelo;

public class Curso {

    private String codigo;
    private String nombre;
    private int intensidad;

    public Curso(String codigo, String nombre, int intensidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.intensidad = intensidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getIntensidad() {
        return intensidad;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " - " + intensidad + " horas";
    }
}