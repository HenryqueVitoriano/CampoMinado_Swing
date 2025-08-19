package CampoMinado_Swing.Visao;

import CampoMinado_Swing.Modelo.Tabuleiro;

import javax.swing.*;

public class TelaPrincipal extends JFrame {
         public TelaPrincipal(String dificuldade){
             Tabuleiro tabuleiro = null;

             if (dificuldade.equalsIgnoreCase("DIFICIL")){
                  tabuleiro = new Tabuleiro(16, 30, 50);
             }else if (dificuldade.equalsIgnoreCase("MEDIO")){
                 tabuleiro = new Tabuleiro(8, 15, 15);
             } else if (dificuldade.equalsIgnoreCase("FACIL")) {
                 tabuleiro = new Tabuleiro(4, 7, 3);
             }


             assert tabuleiro != null;
             painelTabuleiro painelTabuleiro =  new painelTabuleiro(tabuleiro);
             add(painelTabuleiro);

             setTitle("CampoMinado");
             setSize(690, 438);
             setLocationRelativeTo(null);
             setDefaultCloseOperation(DISPOSE_ON_CLOSE);
             setVisible(true);
        }




}

