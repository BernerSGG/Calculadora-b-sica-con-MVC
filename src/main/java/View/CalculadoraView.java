package View;

import javax.swing.*;
import java.awt.*;

public class CalculadoraView extends JFrame {

    public JTextField txtNum1 = new JTextField();
    public JTextField txtNum2 = new JTextField();
    public JTextField txtResultado = new JTextField();

    public JButton btnSumar = new JButton("+");
    public JButton btnRestar = new JButton("-");
    public JButton btnMultiplicar = new JButton("×");
    public JButton btnDividir = new JButton("÷");

    public CalculadoraView() {

        setTitle("Calculadora MVC");
        setSize(350, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10,10));
        panel.setBackground(new Color(30, 30, 30)); // fondo oscuro

        // Panel superior (inputs)
        JPanel panelTop = new JPanel(new GridLayout(3,2,10,10));
        panelTop.setBackground(new Color(30,30,30));

        JLabel lbl1 = crearLabel("Número 1:");
        JLabel lbl2 = crearLabel("Número 2:");
        JLabel lblRes = crearLabel("Resultado:");

        configurarCampo(txtNum1);
        configurarCampo(txtNum2);
        configurarCampo(txtResultado);
        txtResultado.setEditable(false);

        panelTop.add(lbl1);
        panelTop.add(txtNum1);
        panelTop.add(lbl2);
        panelTop.add(txtNum2);
        panelTop.add(lblRes);
        panelTop.add(txtResultado);

        // Panel botones
        JPanel panelBotones = new JPanel(new GridLayout(2,2,10,10));
        panelBotones.setBackground(new Color(30,30,30));

        configurarBoton(btnSumar);
        configurarBoton(btnRestar);
        configurarBoton(btnMultiplicar);
        configurarBoton(btnDividir);

        panelBotones.add(btnSumar);
        panelBotones.add(btnRestar);
        panelBotones.add(btnMultiplicar);
        panelBotones.add(btnDividir);

        panel.add(panelTop, BorderLayout.CENTER);
        panel.add(panelBotones, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);
    }

    // 🎨 Métodos para estilo
    private JLabel crearLabel(String texto){
        JLabel label = new JLabel(texto);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        return label;
    }

    private void configurarCampo(JTextField campo){
        campo.setFont(new Font("Arial", Font.BOLD, 16));
        campo.setBackground(new Color(50,50,50));
        campo.setForeground(Color.WHITE);
        campo.setCaretColor(Color.WHITE);
    }

    private void configurarBoton(JButton boton){
        boton.setFont(new Font("Arial", Font.BOLD, 18));
        boton.setBackground(new Color(70,130,180)); // azul bonito
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
    }
}