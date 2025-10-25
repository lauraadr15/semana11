package controller;

import model.Estudiante;
import model.EstudianteDAO;
import java.util.List;

public class EstudianteController {
    private EstudianteDAO dao = new EstudianteDAO();

    public void agregar(Estudiante e) { dao.agregar(e); }
    public List<Estudiante> listar() { return dao.obtenerTodos(); }
    public Estudiante buscar(String id) { return dao.buscar(id); }
    public boolean actualizar(String id, String n, int e, String p) { return dao.actualizar(id, n, e, p); }
    public boolean eliminar(String id) { return dao.eliminar(id); }
}
