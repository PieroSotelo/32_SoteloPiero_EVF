package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.IncidenciaModel;
import vallegrande.edu.pe.model.Incidencia;
import vallegrande.edu.pe.view.IncidenciaView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Date;

public class IncidenciaController {

    private IncidenciaModel model;
    private IncidenciaView view;

    public IncidenciaController(IncidenciaModel model, IncidenciaView view) {
        this.model = model;
        this.view = view;

        cargarTabla();

        view.btnRegistrar.addActionListener(e -> registrar());
        view.btnModificar.addActionListener(e -> modificar());
        view.btnEliminar.addActionListener(e -> eliminar());
        view.btnBuscar.addActionListener(e -> buscar());
    }

    // Cargar tabla
    public void cargarTabla() {
        DefaultTableModel tabla = new DefaultTableModel();
        tabla.addColumn("ID");
        tabla.addColumn("Tipo");
        tabla.addColumn("Aula");
        tabla.addColumn("Fecha");
        tabla.addColumn("Estado");
        tabla.addColumn("Descripción");

        for (Incidencia i : model.listar()) {
            tabla.addRow(new Object[]{
                    i.getId(), i.getTipo(), i.getAula(), i.getFecha(),
                    i.getEstado(), i.getDescripcion()
            });
        }

        view.tabla.setModel(tabla);
    }

    // Registrar
    private void registrar() {
        try {
            Incidencia inc = new Incidencia(
                    view.txtTipo.getText(),
                    view.txtAula.getText(),
                    Date.valueOf(view.txtFecha.getText()),
                    view.txtEstado.getText(),
                    view.txtDescripcion.getText()
            );

            model.registrar(inc);
            cargarTabla();

            JOptionPane.showMessageDialog(null, "Incidencia registrada");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

    // Modificar
    private void modificar() {
        int fila = view.tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Seleccione una fila");
            return;
        }

        int id = (int) view.tabla.getValueAt(fila, 0);

        try {
            Incidencia inc = new Incidencia(
                    id,
                    view.txtTipo.getText(),
                    view.txtAula.getText(),
                    Date.valueOf(view.txtFecha.getText()),
                    view.txtEstado.getText(),
                    view.txtDescripcion.getText()
            );

            model.modificar(inc);
            cargarTabla();

            JOptionPane.showMessageDialog(null, "Modificado correctamente");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

    // Eliminar
    private void eliminar() {
        int fila = view.tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Seleccione una fila");
            return;
        }

        int id = (int) view.tabla.getValueAt(fila, 0);

        model.eliminar(id);
        cargarTabla();

        JOptionPane.showMessageDialog(null, "Eliminado");
    }

    // Buscar
    private void buscar() {
        String filtro = view.txtBuscar.getText();

        DefaultTableModel tabla = new DefaultTableModel();
        tabla.addColumn("ID");
        tabla.addColumn("Tipo");
        tabla.addColumn("Aula");
        tabla.addColumn("Fecha");
        tabla.addColumn("Estado");
        tabla.addColumn("Descripción");

        for (Incidencia i : model.buscar(filtro)) {
            tabla.addRow(new Object[]{
                    i.getId(), i.getTipo(), i.getAula(), i.getFecha(),
                    i.getEstado(), i.getDescripcion()
            });
        }

        view.tabla.setModel(tabla);
    }
}
