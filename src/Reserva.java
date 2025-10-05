import java.io.Serializable;
import java.time.LocalDate;
/**
 * Classe que representa uma reserva.
 * Contém métodos "gets" para seus atributos, calcula a estadia de um cliente e calcula o preço da reserva.
 * @author Gabriel Lima Cordeiro
 */
public class Reserva implements Serializable{
    private Cliente cliente;
    private Quarto quarto;
    private int diaInicial;
    private int mesInicial;
    private int anoInicial;
    private int diaFinal;
    private int mesFinal;
    private int anoFinal;
    private int quantidadeDias;
    private int quantidadeHospedados;
    /**
     * Inicializa atributo.
     * @param cliente Variável do tipo da classe Cliente contendo todas as informações do cliente que está fazendo a reserva. 
     * @param quarto Variável do tipo da classe Quarto contendo as informações do quarto que será reservado.
     * @param anoInicial Inteiro contendo o ano inicial da reserva.
     * @param mesInicial Inteiro contendo o mês inicial da reserva.
     * @param diaInicial Inteiro contendo o dia inicial da reserva.
     * @param quantidadeDias Inteiro contendo a quantidade de dias que o quarto ficará reservado.
     * @param quantidadeHospedados Inteiro contendo a quantidade de pessoas que ficaram hospedados no quarto da reserva.
     */
    public Reserva(Cliente cliente, Quarto quarto,int anoInicial, int mesInicial, int diaInicial, int quantidadeDias, int quantidadeHospedados) {
        this.cliente = cliente;
        this.quarto = quarto;
        this.anoInicial = anoInicial;
        this.mesInicial = mesInicial;
        this.diaInicial = diaInicial;
        this.quantidadeDias = quantidadeDias;
        this.quantidadeHospedados = quantidadeHospedados;
        calcularData();
        quarto.setTotalGerado(calcularValor());
    }
    /**
     * Método que retorna a variável do tipo Cliente referente a reserva.
     * @return - Variável do tipo Cliente contendo o cliente da reserva.
     */
    public Cliente getCliente() {
        return cliente;
    }
    /**
     * Método que retorna a variável do tipo Quarto referente a reserva.
     * @return Variável do tipo Quarto contendo o quarto da reserva.
     */
    public Quarto getQuarto() {
        return quarto;
    }
    /**
     * Método que retorna o dia inicial da reserva.
     * @return - Inteiro contendo o dia inicial da reserva.
     */
    public int getDiaInicial() {
        return diaInicial;
    }
    /**
     * Método que retorna o mês inicial da reserva.
     * @return - Inteiro contendo o mês inicial da reserva.
     */
    public int getMesInicial() {
        return mesInicial;
    }
    /**
     * Método que retorna o ano inicial da reserva.
     * @return - Inteiro contendo o ano inicial da reserva.
     */
    public int getAnoInicial() {
        return anoInicial;
    }
    /**
     * Método que retorna o dia final da reserva.
     * @return - Inteiro contendo o dia final da reserva.
     */
    public int getDiaFinal() {
        return diaFinal;
    }
    /**
     * Método que retorna o mês final da reserva.
     * @return - Inteiro contendo o mês final da reserva.
     */
    public int getMesFinal() {
        return mesFinal;
    }
    /**
     * Método que retorna o ano final da reserva.
     * @return - Inteiro contendo o ano final da reserva.
     */
    public int getAnoFinal() {
        return anoFinal;
    }
    /**
     * Método que retorna a quantidades de dias da reserva.
     * @return - Inteiro contendo a quatidades de dias da reserva.
     */
    public int getQuantidadeDias() {
        return quantidadeDias;
    }
    /**
     * Método que retorna a quantidade de pessoas hospedadas no quarto.
     * @return - Inteiro contendo a quantidade de hospedes no quarto.
     */
    public int getQuantidadeHospedados() {
        return quantidadeHospedados;
    }
    /**
     * Método que calcula o dia, mês e ano final da reserva.
     */
    private void calcularData(){

        LocalDate dataEntrada = LocalDate.of(anoInicial, mesInicial, diaInicial);
        LocalDate dataSaida = dataEntrada.plusDays(quantidadeDias);
        
        diaFinal = dataSaida.getDayOfMonth();
        mesFinal = dataSaida.getMonthValue();
        anoFinal = dataSaida.getYear();
    }
    /**
     * Método que calcula o valor da reserva.
     * @return - Ponto flutuante de precisão dupla contendo o valor total da reserva.
     */
    public double calcularValor() {
        return (quarto.getValorDiarias()*quantidadeDias)+(quarto.getValorDiarias()*0.4*(quantidadeHospedados-1));
    }
    /**
     * Método que retorna a data inicial e final da reserva concatenadas.
     * @return - String contendo a data inicial e final da reserva.
     */
    @Override
    public String toString() {
        return diaInicial+"/"+mesInicial+"/"+anoInicial+" até "+diaFinal+"/"+mesFinal+"/"+anoFinal;
    }
}
