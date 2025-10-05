import java.io.Serializable;
/**

 * Classe que representa o cliente do hotel com suas informações, como nome, CPF e telefone.
 * Contém Métodos "gets" para seus atributos.
 * @author Gabriel Lima Cordeiro
 */
public class Cliente implements Serializable{
    private String nome; 
    private String cpf; 
    private int telefone;
    /**
     * Inicializa seus atributos com as informações do cliente.
     * @param nome String contendo o nome do cliente.
     * @param cpf String contendo o CPF do cliente.
     * @param telefone Inteiro contendo o telefone do cliente.
     */
    public Cliente(String nome, String cpf, int telefone) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
    }
    /**
     * Método que retorna o nome do cliente.
     * @return - String contendo o nome do cliente.
     */
    public String getNome() {
        return nome;
    }
    /**
     * Método que retorna o CPF do cliente.
     * @return - String contendo o CPF do cliente.
     */
    public String getCpf() {
        return cpf;
    }
    /**
     * Método que retorna todas as informações do cliente em formato de lista.
     * @return - String contendo as informações do cliente.
     */
    @Override
    public String toString() {
        return "Nome: "+nome+"\nCPF: "+cpf+"\nTelefone: "+telefone;
    }
}
