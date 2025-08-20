import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculadoraFrame extends JFrame {
    private JTextField pantalla;
    private double numero1, numero2, resultado;
    private String operacion;

    public CalculadoraFrame() {
        setTitle("Calculadora");
        setSize(300, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        pantalla = new JTextField();
        pantalla.setEditable(false);
        pantalla.setFont(new Font("Arial", Font.BOLD, 24));
        add(pantalla, BorderLayout.NORTH);

        JPanel panelBotones = new JPanel(new GridLayout(4, 4, 5, 5));
        String[] botones = {"7", "8", "9", "+",
                "4", "5", "6", "-",
                "1", "2", "3", "*",
                "0", "C", "=", "/"};

        for (String texto : botones) {
            JButton boton = new JButton(texto);
            boton.setFont(new Font("Arial", Font.BOLD, 20));
            panelBotones.add(boton);
            boton.addActionListener(new AccionBoton());
        }

        add(panelBotones, BorderLayout.CENTER);
        setVisible(true);
    }

    class AccionBoton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String cmd = e.getActionCommand();

            if (cmd.matches("[0-9]")) {
                pantalla.setText(pantalla.getText() + cmd);
            } else if (cmd.matches("[+\\-*/]")) {
                numero1 = Double.parseDouble(pantalla.getText());
                operacion = cmd;
                pantalla.setText("");
            } else if (cmd.equals("=")) {
                numero2 = Double.parseDouble(pantalla.getText());
                switch (operacion) {
                    case "+": resultado = numero1 + numero2; break;
                    case "-": resultado = numero1 - numero2; break;
                    case "*": resultado = numero1 * numero2; break;
                    case "/": resultado = numero2 != 0 ? numero1 / numero2 : 0; break;
                }
                pantalla.setText(String.valueOf(resultado));
            } else if (cmd.equals("C")) {
                pantalla.setText("");
            }
        }
    }
}
