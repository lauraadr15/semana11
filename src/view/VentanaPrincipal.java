package view;

import controller.EstudianteController;
import model.Estudiante;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class VentanaPrincipal extends JFrame {
    private EstudianteController controller = new EstudianteController();
    private JTextField txtId, txtNombre, txtEdad, txtPrograma;
    private JTextArea areaTexto;

    public VentanaPrincipal() {
        setTitle("Gestión de Estudiantes - Archivos");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JMenuBar menu = new JMenuBar();
        JMenu mArchivo = new JMenu("Archivo");
        JMenuItem salir = new JMenuItem("Salir");
        salir.addActionListener(e -> System.exit(0));
        mArchivo.add(salir);
        JMenu mAyuda = new JMenu("Ayuda");
        JMenuItem acerca = new JMenuItem("Acerca de...");
        acerca.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "App CRUD en Java con archivos\nAutora: Laura Díaz"));
        mAyuda.add(acerca);
        menu.add(mArchivo);
        menu.add(mAyuda);
        setJMenuBar(menu);

        JPanel panelCampos = new JPanel(new GridLayout(4, 2, 5, 5));
        panelCampos.setBorder(BorderFactory.createTitledBorder("Datos del Estudiante"));
        txtId = new JTextField();
        txtNombre = new JTextField();
        txtEdad = new JTextField();
        txtPrograma = new JTextField();
        panelCampos.add(new JLabel("ID:"));
        panelCampos.add(txtId);
        panelCampos.add(new JLabel("Nombre:"));
        panelCampos.add(txtNombre);
        panelCampos.add(new JLabel("Edad:"));
        panelCampos.add(txtEdad);
        panelCampos.add(new JLabel("Programa:"));
        panelCampos.add(txtPrograma);
        add(panelCampos, BorderLayout.NORTH);

        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        add(new JScrollPane(areaTexto), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();
        JButton btnAgregar = new JButton("Agregar");
        JButton btnListar = new JButton("Listar");
        JButton btnBuscar = new JButton("Buscar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        panelBotones.add(btnAgregar);
        panelBotones.add(btnListar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        add(panelBotones, BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> agregar());
        btnListar.addActionListener(e -> listar());
        btnBuscar.addActionListener(e -> buscar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
    }

    private void agregar() {
        try {
            Estudiante e = new Estudiante(
                txtId.getText(),
                txtNombre.getText(),
                Integer.parseInt(txtEdad.getText()),
                txtPrograma.getText()
            );
            controller.agregar(e);
            JOptionPane.showMessageDialog(this, "Estudiante agregado correctamente.");
            limpiar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void listar() {
        areaTexto.setText("");
        List<Estudiante> lista = controller.listar();
        for (Estudiante e : lista) {
            areaTexto.append(e.toString() + "\n");
        }
    }

    private void buscar() {
        String id = JOptionPane.showInputDialog(this, "Ingrese el ID:");
        Estudiante e = controller.buscar(id);
        if (e != null) {
            txtId.setText(e.getId());
            txtNombre.setText(e.getNombre());
            txtEdad.setText(String.valueOf(e.getEdad()));
            txtPrograma.setText(e.getPrograma());
        } else {
            JOptionPane.showMessageDialog(this, "Estudiante no encontrado.");
        }
    }

    private void actualizar() {
        boolean ok = controller.actualizar(
            txtId.getText(),
            txtNombre.getText(),
            Integer.parseInt(txtEdad.getText()),
            txtPrograma.getText()
        );
        JOptionPane.showMessageDialog(this, ok ? "Estudiante actualizado." : "No encontrado.");
    }

    private void eliminar() {
        boolean ok = controller.eliminar(txtId.getText());
        JOptionPane.showMessageDialog(this, ok ? "Estudiante eliminado." : "No encontrado.");
    }

    private void limpiar() {
        txtId.setText("");
        txtNombre.setText("");
        txtEdad.setText("");
        txtPrograma.setText("");
    }
}
