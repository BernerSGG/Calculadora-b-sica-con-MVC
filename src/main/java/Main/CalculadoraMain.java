package Main;

import Model.OperacionAritmeticaBasicaModel;
import View.CalculadoraView;
import Controller.OperacionAritmeticaBasicaController;

public class CalculadoraMain {

    public static void main(String[] args) {

        OperacionAritmeticaBasicaModel model = new OperacionAritmeticaBasicaModel();
        CalculadoraView view = new CalculadoraView();

        OperacionAritmeticaBasicaController controller =
                new OperacionAritmeticaBasicaController(view, model);
    }
}