import java.io.Serializable;

/**
 * Classe para controle da quantidade de vezes que cada mês recebeu uma reserva.
 * Contém métodos "gets" para seus atributos e calcula quantas vezes o mês recebeu reservas.
 * @author Gabriel Lima Cordeiro
 */
public class ContadorMes implements Serializable{
    private String nomeMes;
    private int numeroMes;
    private int contador;
    /**
     * Inicializa atributos.
     * @param mes String contendo o nome do mês.
     * @param numeroMes Inteiro contendo a numeração do respectivo mês.
     */
    public ContadorMes(String mes, int numeroMes) {
        this.nomeMes = mes;
        this.numeroMes = numeroMes;
        contador = 0;
    }
    /**
     * Método que retorna o nome do mês.
     * @return - String contendo o nome do mês.
     */
    public String getNomeMes() {
        return nomeMes;
    }
    /**
     * Método que retorna o número do mês.
     * @return - Inteiro contendo o número relativo ao mês.
     */
    public int getNumeroMes() {
        return numeroMes;
    }
    /**
     * Método que retorna a quantidade de vezes que aquele mês recebeu uma reserva.
     * @return - Inteiro contendo a quantidade de vezes que aquele mês recebeu uma reserva.
     */
    public int getContador() {
        return contador;
    }
    /**
     * Método de incremento para cada vez que o mês recebe uma reserva.
     */
    public void contabilizar(){
        contador++;
    }
    /**
     * Método que retorna o nome do mês concatenado com a quantidade de vezes que recebeu uma reserva.
     * @return - String contendo o nome do mês e quantas vezes ele recebeu uma reserva.
     */
    @Override
    public String toString() {
        return nomeMes+": "+contador+" reservas cadastradas.";
    }
}
