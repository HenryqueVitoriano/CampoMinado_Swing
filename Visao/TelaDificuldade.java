package CampoMinado_Swing.Visao;

import javax.swing.*;
import java.awt.*;

public class TelaDificuldade extends JFrame {
    TelaDificuldade() {

        JPanel panel = new JPanel();


        JButton botaoFacil = new JButton("Fácil");
        JButton botaoMedio = new JButton("Médio");
        JButton botaoDificil = new JButton("Difícil");

        botaoFacil.setBackground(new Color(0, 255, 127));
        botaoMedio.setBackground(new Color(255, 215, 0));
        botaoDificil.setBackground(new Color(205, 92, 92));

        botaoFacil.setForeground(new Color(34, 139, 34));
        botaoMedio.setForeground(new Color(184, 134, 11));
        botaoDificil.setForeground(new Color(178, 34, 34));


        botaoFacil.addActionListener(e -> {
            TelaPrincipal telaPrincipal = new TelaPrincipal("FACIL");
            telaPrincipal.setVisible(true);
        });

        botaoMedio.addActionListener(e -> {
            TelaPrincipal telaPrincipal = new TelaPrincipal("MEDIO");
            telaPrincipal.setVisible(true);
        });


        botaoDificil.addActionListener(e -> {
            TelaPrincipal telaPrincipal = new TelaPrincipal("DIFICIL");
            telaPrincipal.setVisible(true);
        });


        panel.add(botaoFacil);
        panel.add(botaoMedio);
        panel.add(botaoDificil);

        panel.setLayout(new GridLayout());
        add(panel);


        setTitle("DIFICULDADE");
        setSize(690, 438);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setVisible(true);

        }

    public static void main(String[] args) {
        new TelaDificuldade();
    }
}

