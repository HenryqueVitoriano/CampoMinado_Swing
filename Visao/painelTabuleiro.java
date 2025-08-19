package CampoMinado_Swing.Visao;

import CampoMinado_Swing.Modelo.Tabuleiro;

import javax.swing.*;
import java.awt.*;

public class painelTabuleiro extends JPanel {
    public painelTabuleiro(Tabuleiro tabuleiro) {
        setLayout(new GridLayout(tabuleiro.getLinhas(), tabuleiro.getColunas()));
        tabuleiro.ParaCada(c -> add(new botaoCampo(c)));
        tabuleiro.registrarObservador(e -> {
            SwingUtilities.invokeLater(() -> {
                if (e.isGanhou()){
                    JOptionPane.showMessageDialog(this, "GANHOU");
                }else {
                    JOptionPane.showMessageDialog(this, "PERDEU");
                }

                tabuleiro.reiniciarOJogo();
            });

        });
    }
}
