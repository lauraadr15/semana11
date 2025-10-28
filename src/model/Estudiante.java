package model;

public class Estudiante {
    private String id;
    private String nombre;
    private int edad;
    private String programa;

    public Estudiante(String id, String nombre, int edad, String programa) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.programa = programa;
    }
//l
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getPrograma() { return programa; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEdad(int edad) { this.edad = edad; }
    public void setPrograma(String programa) { this.programa = programa; }

    @Override
    public String toString() {
        return "{id:" + id + ", nombre:" + nombre + ", edad:" + edad + ", programa:" + programa + "}";
    }
}
