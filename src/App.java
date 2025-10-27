import controller.Controller;
import interfaces.Container;
import interfaces.FullRenderStrategy;
import model.Model;
import view.Button;
import view.View;

public class App {
    public static void main(String[] args) throws Exception {
        Model model = new Model();

        // Construimos una jerarquía de vista (Composite)
        Container root = new Container();
        root.add(new Button("Aceptar"));
        root.add(new Button("Cancelar"));

        // Creamos la vista con una estrategia de renderizado
        View view = new View(model, new FullRenderStrategy(), root);

        // Controlador que cambia el modelo
        Controller controller = new Controller(model);

        // Mostrar la vista inicial
        view.render();

        // Iniciar interacción
        controller.start();
    }
}
