package model;

public class Estudiante {
    private String nombre;
    private String apellido;
    private String carrera;
    private float nota;


    public Estudiante() {
    }

    public Estudiante(String nombre, String apellido, String carrera, float nota) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.carrera = carrera;
        this.nota = nota;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public float getNota() {
        return nota;
    }

    public void setNota(float nota) {
        this.nota = nota;
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", carrera='" + carrera + '\'' +
                ", nota=" + nota +
                '}';
    }
}
