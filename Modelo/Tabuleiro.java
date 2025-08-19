package CampoMinado_Swing.Modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Tabuleiro implements CampoObservador {
    //ATRIBUTOS
    private final int linhas;
    private final int colunas;
    private final int minas;

    private final List<Campo> campos = new ArrayList<>();
    private final List<Consumer<ResultadoDoEvento>> observadores = new ArrayList<>();

    //CONSTRUTOR
    public Tabuleiro(int linhas, int colunas, int minas) {
        this.minas = minas;
        this.colunas = colunas;
        this.linhas = linhas;

        gerarCampos();
        associarOsVizinhos();
        sortearMinas();
    }

    //METODOS

    public void ParaCada(Consumer<Campo> funcao){
        campos.forEach(funcao);
    }

    public void registrarObservador(Consumer<ResultadoDoEvento> observador){
        observadores.add(observador);
    }

    public void notificarObservadores(boolean resultado){
        observadores.stream()
                .forEach(o -> o.accept(new ResultadoDoEvento(resultado)));
    }

    private void gerarCampos() {
        for (int linha = 0; linha < linhas; linha++){
            for (int coluna = 0; coluna < colunas; coluna++){
                Campo campo = new Campo(linha, coluna);
                campo.registrarObservadores(this);
               campos.add(campo);
            }
        }
    }

    //ASSOCIA TODOS OS VIZINHOS UNS AOS OUTROS
    private void associarOsVizinhos() {
        for (Campo c1 : campos){
            for (Campo c2 : campos){
                c1.adicionarVizinho(c2);
            }
        }
    }

    //SORTEA QUANTIDADE DE MINAS DE ACORDO COM O TAMANHO DO TABULEIRO
    private void sortearMinas() {
        long quantidadeDeMinas;

        do {
            int aleatorio = (int) (Math.random() * campos.size());
            campos.get(aleatorio).minar();
            quantidadeDeMinas = campos.stream().filter(campos -> campos.isMinado()).count();

        }while (quantidadeDeMinas < minas);
    }

    //OBJETIVO FINAL DO JOGO
    public boolean objetivoAlcancado() {
      return campos.stream().allMatch(campos -> campos.objetivoAlcancado());
    }

    //RESETA TODOS OS CAMPOS E INICIA UM NOVO SORTEIO
    public void reiniciarOJogo(){
        campos.forEach(campos -> campos.reiniciar());
        this.sortearMinas();
    }

    public String toString(){
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("   ");

        for (int l = 0; l < linhas; l ++){
            stringBuilder.append(" ");
            stringBuilder.append(l).append("C");
            stringBuilder.append(" ");
        }

        stringBuilder.append("\n");

        int i = 0;

        for (int l = 0; l < linhas; l++){
            stringBuilder.append(l).append("L");
            for (int c = 0; c < colunas; c++){
                stringBuilder.append("  ");
                stringBuilder.append(campos.get(i));
                stringBuilder.append(" ");
                i++;
            }

            stringBuilder.append("\n");
        }

        return stringBuilder.toString();
    }

    public void AbrirCampo(int linha, int coluna){
            campos.parallelStream().
                    filter(c -> c.getLinha() == linha && c.getColuna() == coluna).
                    findFirst().
                    ifPresent(c -> c.abrirCampo());
    }

    private void mostrarMinas(){
        campos.stream().filter(c -> c.isMinado()).
                forEach(campo -> campo.setAberto(true));
    }

    public void MarcarCampo(int linha, int coluna){
        campos.parallelStream().
                filter(c -> c.getLinha() == linha && c.getColuna() == coluna).
                findFirst().
                ifPresent(c -> c.alterarMarcacao());
    }

    //GETTERS
    public int getColunas() {
        return colunas;
    }

    public int getLinhas() {
        return linhas;
    }

    @Override
    public void eventoOcorreu(Campo campo, CampoEvento evento) {
        if(evento == CampoEvento.EXPLODIR){
            mostrarMinas();
            System.out.println("Perdeu...");
            notificarObservadores(false);
        }else if (objetivoAlcancado()){
            System.out.println("Ganhou...");
            notificarObservadores(true);
        }
    }
}
