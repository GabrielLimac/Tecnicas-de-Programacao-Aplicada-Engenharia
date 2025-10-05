/**
 * Classe que representa o quarto gold sendo a subclasse de Quarto.
 * Contém métodos "gets" de seus atributos e calcula preço do quarto.
 * @author Gabriel Lima Cordeiro
 */
public class QuartoGold extends Quarto{
    private static final double valorDiarias = 200.49;
    private static final String tipo = "Gold";
    /**
     * Inicializa os atribudos usando o construtor da Super Classe.
     * @param camasSolteiro Inteiro contendo número de camas de solteiro que o quarto terá.
     * @param camasCasal Inteiro contendo número de camas de casal que o quarto terá.
     */
    public QuartoGold(int camasSolteiro, int camasCasal) {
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
     * Método que retorna informações gerais do tipo Quarto Gold.
     * @return - String. contendo as informações do quarto gold.
     */
    public static String infoTipoQuarto() {
        return "Um quarto de maior luxo voltado para estadias mais longas.\nContém: Varanda, múltiplos televisores, geladeira frost free, ar-condicionado, direito a café da manhã";
    }
    /**
     * Método que retorna as informações gerais do quarto, seu código, quantidade de camas, seu tipo etc, em formato de lista.
     * @return - Frase String contendo as informações do tipo.
     */
    @Override
    public String toString() {
        if(this instanceof QuartoDiamond){
            return super.toString();
        }
        return "Quarto Tipo: "+tipo+"\n"+super.toString()+"\nPreço por pessoa: R$ "+valorDiarias+"\n";
    }
}
