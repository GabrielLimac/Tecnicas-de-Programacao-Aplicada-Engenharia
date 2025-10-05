import java.util.Scanner;
/**
 * Classe que representa o menu voltado para clientes do hotel.
 * Possibilita fazer/cancelar reservas de quartos, vizualizar informações de quartos, calcular preços entre outros.
 * @author Gabriel Lima Cordeiro
 */
public class MenuCliente {
    private static Hotel h;
    private static Cliente c;
    private static Scanner entrada;
    /**
     * Método que inicializa o menu do cliente.
     */
    public static void start(){
        entrada = new Scanner(System.in);
        h = Hotel.getHotel();
        c = verificarCliente();
        int op;
        do{
            exibirMenu();
            op = entrada.nextInt();
            entrada.nextLine();
            executarOp(op);
        }while (op != 0);
    }
    /**
     * Método que exibe o menu de opções do cliente.
     */
    private static void exibirMenu(){
        System.out.printf("\n===Bem-Vindo %s ao nosso site de reservas online===\n",c.getNome());
        System.out.println("1 - Reservar Quarto");
        System.out.println("2 - Cancelar Reserva");
        System.out.println("3 - Informações Sobre Cada Tipo de Quarto");
        System.out.println("4 - Listar Quartos");
        System.out.println("5 - Listar Reservas de um Quarto");
        System.out.println("6 - Ver Minhas Reservas");
        System.out.println("7 - Calcular Preço Total");
        System.out.println("0 - Voltar ao Menu Principal\n");
        System.out.print("Qual operação gostaria de fazer: ");
    }
    /**
     * Método que executa a opção de escolha do cliente.
     * @param op Inteiro contendo a opção desejada pelo cliente.
     */
    private static void executarOp(int op){
        if(op == 1){
            reservar();
        }else if(op == 2){
            cancelarReserva();
        }else if(op == 3){
            infoTiposQuarto();
        }else if(op == 4){
            listarQuartos();
        }else if(op == 5){
            listarReservasQuarto();
        }else if(op == 6){
            verMinhasReservas();
        }else if(op == 0){
            System.out.println("Voltando...");
        }else{
            System.out.println("Opção Inválida!");
        }   
    }
    /**
     * Método que verifica se um cliente já está cadastrado no hotel.
     * @return - Objeto do tipo Cliente, do cliente que está usando o sistema do hotel.
     */
    private static Cliente verificarCliente(){
        System.out.println("Você ja possui cadastro em nosso hotel?");
        System.out.println("1 - Sim");
        System.out.println("2 - Não");
        System.out.print("Digite a opção: ");
        int opcao = entrada.nextInt();
        entrada.nextLine();
        if(opcao == 1){
            String cpf = lerCpf();
            Cliente c = h.buscarCliente(cpf);
            if(c == null){
                System.out.println("ERRO: CPF não cadastrado!");
                return verificarCliente();
            }else{
                return c;
            }
        }else{
            return criarCliente();
        }
    }
    /**
     * Método que cria um cliente.
     * @return - Objeto do tipo Cliente, do cliente que está usando o sistema do hotel.
     */
    private static Cliente criarCliente(){
        Cliente cliente = new Cliente(lerNome(), lerCpf(), lerTelefone());
        adicionarCliente(cliente);
        return cliente;
    }
    /**
     * Método que adiciona um cliente a lista de clientes do sistema do hotel.
     * @param cliente Objeto do tipo Cliente, do cliente recém-criado.
     */
    private static void adicionarCliente(Cliente cliente){
        h.adicionarCliente(cliente);
    }
    /**
     * Método de reserva de um quarto do hotel, e informa se foi possível ou não efetuar a reserva.
     */
    private static void reservar(){
        Quarto q = h.buscarQuarto(lerCodigoQuarto());
        if(q == null){
            System.out.println("ERRO: Código de Quarto inexistente!");
        }else{
            System.out.println(h.reservar(c, q, lerAno(), lerMes(), lerDia(), lerQuantidadeDias(), lerQuantidadeHospedados()));
        }
    }
    /**
     * Método de cancelamento de reserva, e informa se foi possível ou não efetuar o cancelamento.
     */
    private static void cancelarReserva(){
        Quarto q = h.buscarQuarto(lerCodigoQuarto());
        if(q != null){
            System.out.println(h.cancelarReserva(c, q, lerAno(), lerMes(), lerDia()));
        }else{
            System.out.println("ERRO: Código de Quarto inexistente!");
        }
    }
    /**
     * Método que informa a descrição de cada tipo de quarto: comum, gold, diamond.
     */
    private static void infoTiposQuarto(){
        h.infoTiposQuarto();
    }
    /**
     * Método que lista todos os quartos que são possíveis reservar.
     */
    private static void listarQuartos(){
        h.listarQuartos();
    }
    /**
     * Método que lista todas as reservas de um determinado quarto.
     */
    private static void listarReservasQuarto(){
        h.listarReservasQuarto(lerCodigoQuarto());
    }
    /**
     * Método que informa as reservas feitas pelo cliente.
     */
    private static void verMinhasReservas(){
        h.listarReservasCliente(c);
    }

    //LEITURAS
    /**
     * Método que solicita o código de um quarto.
     * @return - Inteiro contendo o código informado pelo cliente.
     */
    private static int lerCodigoQuarto(){
        System.out.print("Digite o Código do Quarto: ");
        int cod = entrada.nextInt();
        entrada.nextLine();
        return cod;
    }
    /**
     * Método que solicita o nome do cliente.
     * @return - String contendo o nome informado pelo cliente.
     */
    private static String lerNome(){
        System.out.print("Digite seu Nome: ");
        return entrada.nextLine();
    }
    /**
     * Método que solicita o CPF do cliente.
     * @return - String contendo o CPF informado pelo cliente.
     */
    private static String lerCpf(){
        System.out.print("Digite seu CPF: ");
        return entrada.nextLine();
    }
    /**
     * Método que solicita o telefone do cliente.
     * @return - Inteiro contendo o telefone informado pelo cliente.
     */
    private static int lerTelefone(){
        System.out.print("Digite seu Telefone: ");
        int teleC = entrada.nextInt();
        entrada.nextLine();
        return teleC;
    }
    /**
     * Método que solicita o ano da reserva do cliente.
     * @return - Inteiro contendo o ano informado pelo cliente.
     */
    private static int lerAno(){
        System.out.print("Digite o ano inicial da sua reservar: ");
        int anoR = entrada.nextInt();
        entrada.nextLine();
        return anoR;
    }
    /**
     * Método que solicita o mês da reserva do cliente.
     * @return - Inteiro contendo o mês informado pelo cliente.
     */
    private static int lerMes(){
        h.mostrarMeses();
        System.out.print("Digite o mês inicial da sua reservar: ");
        int mesR = entrada.nextInt();
        entrada.nextLine();
        return mesR;
    }
    /**
     * Método que solicita o dia da reserva do cliente.
     * @return - Inteiro contendo o dia informado pelo cliente.
     */
    private static int lerDia(){
        System.out.print("Digite o dia inicial da sua reservar: ");
        int diaR = entrada.nextInt();
        entrada.nextLine();
        return diaR;
    }
    /**
     * Método que solicita a quantidade de dias da reserva do cliente.
     * @return - Inteiro contendo a quantidade de dias informado pelo cliente.
     */
    private static int lerQuantidadeDias(){
        System.out.print("Digite quantos dias gostaria de ficar hospedado: ");
        int diaHosp = entrada.nextInt();
        entrada.nextLine();
        return diaHosp;
    }
    /**
     * Método que solicita a quantidade de hóspedes da reserva do cliente.
     * @return - Inteiro contendo a quantidade de hóspedes informado pelo cliente.
     */
    private static int lerQuantidadeHospedados(){
        System.out.print("Digite quantas pessoas ficarão hospedadas: ");
        int hosp = entrada.nextInt();
        entrada.nextLine();
        return hosp;
    }
}
