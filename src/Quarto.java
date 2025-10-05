import java.io.Serializable;
/**
 * Classe que representa um quarto qualquer sendo a super classe dos demais quartos.
 * Contém métodos "gets" de retorno para cada atributo, define quantas pessoas ficarão hospedadas, define automaticamente o código do quarto, incrementa quantas vezes aquele quarto foi reservado.
 * @author Gabriel Lima Cordeiro
 */
public abstract class Quarto implements Serializable{
    private int maxPessoas;
    private int camasSolteiro;
    private int camasCasal;
    private int codigoQuarto;
    private int vezesReservado;
    private double totalGerado;
    private static int quantidadeQuartos = 0;
    /**
     * Inicializa os atributos, calcula a quantidade máxima de pessoas possível no quarto, define o código do quarto.
     * @param camasSolteiro Inteiro contendo número de camas de solteiro que o quarto terá.
     * @param camasCasal Inteiro contendo número de camas de casal que o quarto terá.
     */
    public Quarto(int camasSolteiro, int camasCasal){
        this.camasSolteiro = camasSolteiro;
        this.camasCasal = camasCasal;
        maxPessoas = camasSolteiro+(2*camasCasal);
        quantidadeQuartos++;
        codigoQuarto = quantidadeQuartos;
        vezesReservado = 0;
        totalGerado = 0;
    }
    /**
     * Método que retorna a quantidade máxima de pessoas possível do quarto.
     * @return - Inteiro contendo a quantidade máxima de pessoas possível do quarto.
     */
    public int getMaxPessoas() {
        return maxPessoas;
    }
    /**
     * Método que retorna a quantidade de camas de solteiro do quarto.
     * @return - Inteiro contendo a quantidade de camas de solteiro do quarto.
     */
    public int getCamasSolteiro() {
        return camasSolteiro;
    }
    /**
     * Método que retorna a quantidade de camas de casal do quarto.
     * @return - Inteiro contendo a quantidade de camas de casal do quarto.
     */
    public int getCamasCasal() {
        return camasCasal;
    }
    /**
     * Método que retorna o código do quarto.
     * @return - Inteiro contendo o código do quarto.
     */
    public int getCodigoQuarto() {
        return codigoQuarto;
    }
    /**
     * Método que retorna a quantidade de vezes que o quarto foi reservado.
     * @return - Inteiro contendo quantas vezes o quarto foi reservado.
     */
    public int getVezesReservado() {
        return vezesReservado;
    }
    /**
     * Método que retorna o total monetário gerado pelo quarto.
     * @return - Ponto flutuante de precisão dupla contendo o total gerado pelo quarto.
     */
    public double getTotalGerado() {
        return totalGerado;
    }
    /**
     * Método para incrementar o preço de uma reserva recém-feita para geração do relatório final.
     * @param valorReserva Ponto flutuante de precisão dupla contendo o preço da reserva recém-feita.
     */
    public void setTotalGerado(double valorReserva) {
        totalGerado+=valorReserva;
    }
    /**
     * Método de incremento para cada vez que o quarto é reservado.
     */
    public void reservado(){
        vezesReservado++;
    }
    /**
     * Método abstrato para informar o preço da diária do tipo do quarto.
     * @return - Ponto flutuante de precisão dupla contendo o preço da diaria do tipo do quarto.
     */
    public abstract double getValorDiarias();
    /**
     * Método abstrato para informar a descrição do tipo do quarto.
     * @return - String contendo a descrição do tipo do quarto.
     */
    public abstract String getTipo();
    /**
     * Método que retorna as informações gerais do quarto, seu código, quantidade de camas etc, em formato de lista.
     * @return - String contendo as informações gerais do quarto em formato de lista.
     */
    @Override
    public String toString(){
        return "Códido do Quarto: "+getCodigoQuarto()+"\nContém: "+getCamasSolteiro()+" Cama(s) de Solteiro"+"\nContém: "+getCamasCasal()+" Cama(s) de Casal"+"\nPodendo hospedar até: "+getMaxPessoas()+" Pessoa(s)";
    }
}
