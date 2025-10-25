package model;

import java.io.*;
import java.util.*;

public class EstudianteDAO {
    private final String archivo = "estudiantes.txt";

    // Obtener todos los estudiantes
    public List<Estudiante> obtenerTodos() {
        List<Estudiante> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.replace("{", "").replace("}", "");
                String[] partes = linea.split(",");
                String id = partes[0].split(":")[1].trim();
                String nombre = partes[1].split(":")[1].trim();
                int edad = Integer.parseInt(partes[2].split(":")[1].trim());
                String programa = partes[3].split(":")[1].trim();
                lista.add(new Estudiante(id, nombre, edad, programa));
            }
        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }
        return lista;
    }

    // Guardar lista completa
    private void guardar(List<Estudiante> estudiantes) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(archivo))) {
            for (Estudiante e : estudiantes) {
                pw.println(e.toString());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar archivo: " + e.getMessage());
        }
    }

    // CRUD
    public void agregar(Estudiante e) {
        List<Estudiante> lista = obtenerTodos();
        lista.add(e);
        guardar(lista);
    }

    public Estudiante buscar(String id) {
        return obtenerTodos().stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public boolean actualizar(String id, String nombre, int edad, String programa) {
        List<Estudiante> lista = obtenerTodos();
        for (Estudiante e : lista) {
            if (e.getId().equals(id)) {
                e.setNombre(nombre);
                e.setEdad(edad);
                e.setPrograma(programa);
                guardar(lista);
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(String id) {
        List<Estudiante> lista = obtenerTodos();
        boolean eliminado = lista.removeIf(e -> e.getId().equals(id));
        guardar(lista);
        return eliminado;
    }
}
