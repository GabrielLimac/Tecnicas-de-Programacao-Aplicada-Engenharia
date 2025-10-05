/**
 * Classe que representa o quarto diamond sendo a subclasse de QuartoGold.
 * Contém métodos "gets" de seus atributos e calcula preço do quarto.
 * @author Gabriel Lima Cordeiro
 */
public class QuartoDiamond extends QuartoGold{
    private static final double valorDiarias = 399.99;
    private static final String tipo = "Diamond";
    /**
     * Inicializa os atribudos usando o construtor da Super Classe.
     * @param camasSolteiro Inteiro contendo número de camas de solteiro que o quarto terá.
     * @param camasCasal Inteiro contendo número de camas de casal que o quarto terá.
     */
    public QuartoDiamond(int camasSolteiro, int camasCasal) {
        super(camasSolteiro, camasCasal);
    }
    /**
     * Método que retorna o valor da diária do tipo do quarto.
     * @return - Ponto flutuante de precisão dupla contendo o tipo do quarto.
     */
    @Override
    public double getValorDiarias() {
        return valorDiarias;
    }
    /**
     * Método que retorna o tipo do quarto.
     * @return - String contendo o tipo do quarto.
     */
    public String getTipo() {
        return tipo;
    }
    /**
     * Método que retorna informações gerais do tipo Quarto Diamond.
     * @return - Frase String contendo as informações do quarto diamond.
     */
    public static String infoTipoQuarto() {
        return QuartoGold.infoTipoQuarto()+", direito a jantar, sala de jogos com mesa de bilhar.";
    }
    /**
     * Método que retorna as informações gerais do quarto, seu código, quantidade de camas, seu tipo etc, em formato de lista.
     * @return - String contendo as informações gerais do quarto.
     */
    @Override
    public String toString() {
        return "Quarto Tipo: "+tipo+"\n"+super.toString()+"\nPreço por pessoa: R$ "+valorDiarias+"\n";
    }
}
