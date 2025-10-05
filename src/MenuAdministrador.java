import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;
/**
 * Classe que representa o menu voltado para os funcionários administradores do hotel.
 * Possibilitando adicionar/remover quartos, armazenar e exportar de arquivos binarios, ver informações de cliente cadastrados, ver reservas feitas, entre outros.
 * @author Gabriel Lima Cordeiro
 */
public class MenuAdministrador {
    private static Hotel hotel;
    private static Scanner entrada;
    /**
     * Método que inicializa o menu de administração.
     */
    public static void start(){
        hotel = Hotel.getHotel();
        entrada = new Scanner(System.in);
        int op;
        do{
            exibirMenu();
            op = entrada.nextInt();
            entrada.nextLine();
            executarOp(op);
        }while (op != 0);
    }
    /**
     * Método que exibe o menu de opções do administrador.
     */
    private static void exibirMenu(){
        System.out.println("\nBem-Vindo Administrador");
        System.out.println("1 - Adicionar Quarto Comum");
        System.out.println("2 - Adicionar Quarto Gold");
        System.out.println("3 - Adicionar Quarto Diamond");
        System.out.println("4 - Opções de remoções");
        System.out.println("5 - Listagens e Relatórios");
        System.out.println("6 - Carregar Dados Arquivo Binario");
        System.out.println("7 - Salvar Dados em Arquivo Binario");
        System.out.println("0 - Voltar ao Menu Principal\n");
        System.out.print("Qual operação gostaria de fazer: ");
    }
    /**
     * Método que exibe o menu de opções de remoções do administrador.
     */
    private static void exibirMenuRemover(){
        System.out.println("1 - Remover Quarto");
        System.out.println("2 - Remover Cliente");
        System.out.println("3 - Remover Todos os Quartos");
        System.out.println("4 - Remover Todos os Clientes");
        System.out.println("0 - Voltar\n");
        System.out.print("Qual operação gostaria de fazer: ");
    }
    /**
     * Método que exibe o menu de opções de listagens do administrador.
     */
    private static void exibirMenuListas(){
        System.out.println("1 - Listar Quartos");
        System.out.println("2 - Listar Clientes Cadastrados");
        System.out.println("3 - Mostrar Reservas de um Cliente");
        System.out.println("4 - Gerar Relatórios");
        System.out.println("0 - Voltar\n");
        System.out.print("Qual operação gostaria de fazer: ");
    }
    /**
     * Método que executa a opção de escolha do administrador.
     * @param op Inteiro contendo a opção desejada pelo administrador.
     */
    private static void executarOp(int op){
        if(op == 1){
            adicionarQuarto(1);
        }else if(op == 2){
            adicionarQuarto(2);
        }else if(op == 3){
            adicionarQuarto(3);
        }else if(op == 4){
            exibirMenuRemover();
            int opRemover = entrada.nextInt();
            entrada.nextLine();
            executarOpRemover(opRemover);
        }else if(op == 5){
            exibirMenuListas();
            int opLista = entrada.nextInt();
            entrada.nextLine();
            executarOpListas(opLista);
        }else if(op == 6){
            carregarArquivo(lerNomeArquivo());
        }else if(op == 7){
            salvarArquivo(lerNomeArquivo());
        }else if(op == 0){
            System.out.println("Voltando...");
        }else{
            System.out.println("Opção Inválida!");
        }   
    }
    /**
     * Método que executa a opção de remoção de escolha do administrador.
     * @param op Inteiro contendo a opção desejada pelo administrador.
     */
    private static void executarOpRemover(int opRemover){
        if(opRemover == 1){
            removerQuarto();
        }else if(opRemover == 2){
            removerCliente();
        }else if(opRemover == 3){
            removerTodosQuartos();
        }else if(opRemover == 4){
            removerTodosClientes();
        }else{
            System.out.println("Voltando...");
        }
    }
    /**
     * Método que executa a opção de listagem de escolha do administrador.
     * @param op Inteiro contendo a opção desejada pelo administrador.
     */
    private static void executarOpListas(int opLista){
        if(opLista == 1){
            listarQuartos();
        }else if(opLista == 2){
            listarClientes();
        }else if(opLista == 3){
            listarReservasCliente();
        }else if(opLista == 4){
            gerarRelatorios();
        }else{
            System.out.println("Voltando...");
        }
    }
    /**
     * Método que adiciona um quarto ao hotel.
     * @param id Inteiro contendo o id referente ao tipo de quarto que será criado.
     */
    private static void adicionarQuarto(int id){
        hotel.adicionarQuarto(id, lerCamasSolteiro(), lerCamasCasal());
    }
    /**
     * Método de remoção de um quarto já existente.
     */
    private static void removerQuarto(){
        int codigo = lerCodigo();
        if (hotel.removerQuarto(codigo)){
            System.out.println("Quarto removido com sucesso!");
        }else{
            System.out.println("ERRO: Código de Quarto inexistente!");
        }
    }
    /**
     * Método de remoção de um cliente já existente.
     */
    private static void removerCliente(){
        String cpf = lerCpf();
        if (hotel.removerCliente(cpf)){
            System.out.println("Cliente removido com sucesso!");
        }else{
            System.out.println("ERRO: Cliente não encontrado!");
        }
    }
    /**
     * Método de remoção de todos os quartos do hotel.
     */
    private static void removerTodosQuartos(){
        System.out.println("Tem certeza que deseja remover TODOS os quartos do hotel?");
        System.out.println("1 - Sim\n2 - Não");
        System.out.print("Digite sua opção: ");
        int confirmar = entrada.nextInt();
        entrada.nextLine();
        if(confirmar == 1){
            hotel.removerTodosQuartos();
        }
    }
    /**
     * Método de remoção de todos os clientes do hotel.
     */
    private static void removerTodosClientes(){
        System.out.println("Tem certeza que deseja remover TODOS os clientes do hotel?");
        System.out.println("1 - Sim\n2 - Não");
        System.out.print("Digite sua opção: ");
        int confirmar = entrada.nextInt();
        entrada.nextLine();
        if(confirmar == 1){
            hotel.removerTodosClientes();
        }
    }
    /**
     * Método de listagem de informações de todos os quartos existentes no hotel.
     */
    private static void listarQuartos(){
        hotel.listarQuartos();
    }
    /**
     * Método de listagem de informações dos clientes cadastrados no hotel.
     */
    private static void listarClientes(){
        hotel.listarClientes();
    }
    /**
     * Método de listagem de informações de reservas cadastradas no hotel.
     */
    private static void listarReservasCliente(){
        Cliente c = hotel.buscarCliente(lerCpf());
        if(c != null){
            hotel.listarReservasCliente(c);
        }else{
            System.out.println("ERRO: CPF não encontrado!");
        }
    }
    /**
     * Método que salva todas as informações do hotel em um arquivo binário e informa em caso de erro.
     * @param nomeArquivo String contendo o nome do arquivo que o administrador deseja salvar as informações do hotel.
     */
    private static void salvarArquivo(String nomeArquivo){
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomeArquivo))){
            oos.writeObject(hotel);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    /**
     * Método que carregar informações de um hotel previamente criado, de um arquivo binário e informa em caso de erro.
     * @param nomeArquivo String contendo o nome do arquivo que o administrador deseja carregar.
     */
    private static void carregarArquivo(String nomeArquivo){
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomeArquivo))){
            hotel = (Hotel)ois.readObject();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    /**
     * Método que gera um relatório de informações do hotel, como mês com mais índice reservas e quarto com mais índice de reservas.
     */
    private static void gerarRelatorios(){
        System.out.println("===Relatório dos Meses===");
        hotel.relatorioMeses();
        System.out.println("\n===Relatório dos Quartos==");
        hotel.relatorioQuartos();
    }

    //LEITURAS
    /**
     * Método que solicita o código do quarto.
     * @return - Inteiro contendo o código do quarto informado pelo administrador.
     */
    private static int lerCodigo(){
        System.out.print("Digite o código do quarto: ");
        int cod = entrada.nextInt();
        entrada.nextLine();
        return cod;
    }
    /**
     * Método que solicita a quantidade de camas de solteiro.
     * @return - Inteiro contendo a quantidade de camas de solteiro informada pelo administrador.
     */
    private static int lerCamasSolteiro(){
        System.out.print("Digite a quantidade de camas de solteiro: ");
        int cs = entrada.nextInt();
        entrada.nextLine();
        return cs;
    }
    /**
     * Método que solicita a quantidade de camas de casal.
     * @return - Inteiro contendo a quantidade de camas de casal informada pelo administrador.
     */
    private static int lerCamasCasal(){
        System.out.print("Digite a quantidade de camas de casal: ");
        int cc = entrada.nextInt();
        entrada.nextLine();
        return cc;
    }
    /**
     * Método que solicita um nome de um arquivo binário.
     * @return - String contendo o nome do arquivo binário informado pelo administrador.
     */
    private static String lerNomeArquivo(){
        System.out.print("Digite o nome do arquivo binário: ");
        return entrada.nextLine();
    }
    /**
     * Método que solicita o CPF de um cliente.
     * @return - String contendo o CPF informado pelo administrador.
     */
    private static String lerCpf(){
        System.out.print("Digite o CPF do cliente: ");
        return entrada.nextLine();
    }
}

