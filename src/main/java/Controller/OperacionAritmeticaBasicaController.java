package Controller;

import Model.OperacionAritmeticaBasicaModel;
import View.CalculadoraView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class OperacionAritmeticaBasicaController implements ActionListener {

    private CalculadoraView view;
    private OperacionAritmeticaBasicaModel model;

    public OperacionAritmeticaBasicaController(CalculadoraView view,
                                               OperacionAritmeticaBasicaModel model) {
        this.view = view;
        this.model = model;

        this.view.btnSumar.addActionListener(this);
        this.view.btnRestar.addActionListener(this);
        this.view.btnMultiplicar.addActionListener(this);
        this.view.btnDividir.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {
            double num1 = Double.parseDouble(view.txtNum1.getText());
            double num2 = Double.parseDouble(view.txtNum2.getText());
            double resultado = 0;

            if (e.getSource() == view.btnSumar) {
                resultado = model.sumar(num1, num2);
            } else if (e.getSource() == view.btnRestar) {
                resultado = model.restar(num1, num2);
            } else if (e.getSource() == view.btnMultiplicar) {
                resultado = model.multiplicar(num1, num2);
            } else if (e.getSource() == view.btnDividir) {
                resultado = model.dividir(num1, num2);
            }

            view.txtResultado.setText(String.valueOf(resultado));

        } catch (NumberFormatException ex) {
            view.txtResultado.setText("Error: datos inválidos");
        } catch (ArithmeticException ex) {
            view.txtResultado.setText(ex.getMessage());
        }
    }
}