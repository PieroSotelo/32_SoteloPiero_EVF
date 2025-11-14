package vallegrande.edu.pe;

import vallegrande.edu.pe.controller.IncidenciaController;
import vallegrande.edu.pe.model.IncidenciaModel;
import vallegrande.edu.pe.view.IncidenciaView;

public class Main {
    public static void main(String[] args) {
        IncidenciaModel model = new IncidenciaModel();
        IncidenciaView view = new IncidenciaView();
        IncidenciaController controller = new IncidenciaController(model, view);
    }
}
