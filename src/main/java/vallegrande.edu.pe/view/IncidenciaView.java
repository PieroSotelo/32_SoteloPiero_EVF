package vallegrande.edu.pe.view;

import javax.swing.*;
import java.awt.*;

public class IncidenciaView extends JFrame {

    public JTextField txtTipo, txtAula, txtFecha, txtEstado, txtDescripcion, txtBuscar;
    public JButton btnRegistrar, btnModificar, btnEliminar, btnBuscar;
    public JTable tabla;

    public IncidenciaView() {
        setTitle("Sistema de Registro de Incidencias");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // FORMULARIO
        JPanel form = new JPanel(new GridLayout(6, 2));
        form.setBorder(BorderFactory.createTitledBorder("Datos de incidencia"));

        form.add(new JLabel("Tipo:"));
        txtTipo = new JTextField(); form.add(txtTipo);

        form.add(new JLabel("Aula:"));
        txtAula = new JTextField(); form.add(txtAula);

        form.add(new JLabel("Fecha (YYYY-MM-DD):"));
        txtFecha = new JTextField(); form.add(txtFecha);

        form.add(new JLabel("Estado:"));
        txtEstado = new JTextField(); form.add(txtEstado);

        form.add(new JLabel("Descripcion:"));
        txtDescripcion = new JTextField(); form.add(txtDescripcion);

        btnRegistrar = new JButton("Registrar");
        form.add(btnRegistrar);

        btnModificar = new JButton("Modificar");
        form.add(btnModificar);

        add(form, BorderLayout.WEST);

        // TABLA
        tabla = new JTable();
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // BUSCADOR
        JPanel bus = new JPanel();
        txtBuscar = new JTextField(20);
        btnBuscar = new JButton("Buscar");
        btnEliminar = new JButton("Eliminar");

        bus.add(new JLabel("Buscar:"));
        bus.add(txtBuscar);
        bus.add(btnBuscar);
        bus.add(btnEliminar);

        add(bus, BorderLayout.SOUTH);

        setVisible(true);
    }
}
