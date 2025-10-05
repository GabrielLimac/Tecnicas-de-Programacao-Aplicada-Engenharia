import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
/**
 * Classe que representa o hotel.
 * Contém listas que armazenam os quartos, clientes, reservas. Métodos de buscas, listagens, adições e remoções das listas entre outros.
 * @author Gabriel Lima Cordeiro
 */
public class Hotel implements Serializable{
    private ArrayList <Quarto> quartos;
    private ArrayList <Cliente> clientes;
    private ArrayList <Reserva> reservas;
    private ArrayList <ContadorMes> contadorMeses;
    private static Hotel hotelUnico;
    /**
     * Inicializa as listas de quartos, clientes, reservas e meses.
     */
    private Hotel(){
        quartos = new ArrayList<>();
        clientes = new ArrayList<>();
        reservas = new ArrayList<>();
        contadorMeses = new ArrayList<>();
        contadorMeses.add(new ContadorMes("Janeiro",1));
        contadorMeses.add(new ContadorMes("Fevereiro",2));
        contadorMeses.add(new ContadorMes("Março",3));
        contadorMeses.add(new ContadorMes("Abril",4));
        contadorMeses.add(new ContadorMes("Maio",5));
        contadorMeses.add(new ContadorMes("Junho",6));
        contadorMeses.add(new ContadorMes("Julho",7));
        contadorMeses.add(new ContadorMes("Agosto",8));
        contadorMeses.add(new ContadorMes("Setembro",9));
        contadorMeses.add(new ContadorMes("Outubro",10));
        contadorMeses.add(new ContadorMes("Novembro",11));
        contadorMeses.add(new ContadorMes("Dezembro",12));
    }
    /**
     * Método para criação de um unico objeto do tipo Hotel (Padrão de Projeto Singleton).
     * @return - Variável do tipo Hotel contendo o hotel.
     */
    public static Hotel getHotel(){
        if(hotelUnico == null){
            hotelUnico = new Hotel();
        }
        return hotelUnico;
    }
    /**
     * Método que busca um cliente específico cadastrado no hotel pelo seu CPF.
     * @param cpf String contendo o CPF do cliente que será buscado.
     * @return - Caso ache o cliente retorna a variável do tipo Cliente do contrário retorna NULL.
     */
    public Cliente buscarCliente(String cpf){
        for(Cliente c : clientes){
            if(c.getCpf().equals(cpf)){
                return c;
            }
        }
        return null;
    }
    /**
     * Método que busca um quarto específico cadastrado no hotel pelo seu código.
     * @param codigo Inteiro contendo o código do quarto que será buscado.
     * @return - Caso ache o quarto retorna a variável do tipo Quarto do contrário retorna NULL.
     */
    public Quarto buscarQuarto(int codigo){
        for(Quarto q : quartos){
            if(q.getCodigoQuarto() == codigo){
                return q;
            }
        }
        return null;
    }
    /**
     * Método que busca todas as reservas de um quarto específico.
     * @param q Variável do tipo Quarto contendo o quarto que terá suas reservas buscadas.
     * @return - ArrayList de Reservas contendo as reservas do quarto buscado.
     */
    private ArrayList<Reserva> buscarReservasQuarto(Quarto q){
        ArrayList <Reserva> reservasQuarto = new ArrayList<>();
        for(Reserva r : reservas){
            if(r.getQuarto().equals(q)){
                reservasQuarto.add(r);
            }
        }
        return reservasQuarto;
    }
    /**
     * Método que adiciona um cliente na lista de cliente do hotel.
     * @param c Variável do tipo Cliente contendo o cliente que será adicionado na lista do hotel.
     */
    public void adicionarCliente(Cliente c){
        clientes.add(c);
    }
    /**
     * Método que cria e adiciona um quarto a lista de quartos do hotel;
     * @param id Inteiro contendo o id referente ao tipo de quarto que será criado.
     * @param camasSolteiro Inteiro contendo a quantidade de camas de solteiro que o quarto terá.
     * @param camasCasal Inteiro contendo a quantidade de camas de casal que o quarto terá.
     */
    public void adicionarQuarto(int id, int camasSolteiro, int camasCasal){
        Quarto q;
        if(id == 1){
            q = new QuartoComum(camasSolteiro, camasCasal);
        }else if(id == 2){
            q = new QuartoGold(camasSolteiro, camasCasal);
        }else{
            q = new QuartoDiamond(camasSolteiro, camasCasal);
        }
        quartos.add(q);
    }
    /**
     * Método que remove um quarto da lista de quartos do hotel.
     * @param codigo Inteiro contendo o código do quarto que será removido da lista do hotel.
     * @return - Caso a remoção seja feita com sucesso retorna TRUE, do contrário retorna FALSE.
     */
    public boolean removerQuarto(int codigo){
        Quarto q = buscarQuarto(codigo);
        if(q != null){
            quartos.remove(q);
            return true;
        }
        return false;
    }
    /**
     * Método que remove um cliente da lista de clientes do hotel.
     * @param cpf String contendo o CPF do cliente que será removido da lista do hotel.
     * @return - Caso a remoção seja feita com sucesso retorna TRUE, do contrário retorna FALSE.
     */
    public boolean removerCliente(String cpf){
        Cliente c = buscarCliente(cpf);
        if(c != null){
            clientes.remove(c);
            return true;
        }
        return false;
    }
    /**
     * Método que remove todos os quartos da lista do hotel.
     */
    public void removerTodosQuartos(){
        quartos.clear();
        reservas.clear();
        System.out.println("Quartos removidos com sucesso!");
    }
    /**
     * Método que remove todos os clientes da lista do hotel.
     */
    public void removerTodosClientes(){
        clientes.clear();
        reservas.clear();
        System.out.println("Clientes removidos com sucesso!");
    }
    /**
     * Método de cancelamento de uma reserva.
     * @param c Variável do Tipo Cliente contendo o cliente que está efetuando o cancelamento.
     * @param q Variável do Tipo Quarto contendo o quarto terá sua reserva cancelada.
     * @param anoInicial Inteiro contendo o ano inicial da reserva que será cancelada.
     * @param mesInicial Inteiro contendo o mês inicial da reserva que será cancelada.
     * @param diaInicial Inteiro contendo o dia inicial da reserva que será cancelada.
     * @return - Caso seja possível o cancelamento da reserva retorna a frase String: "Reserva Cancelada com Sucesso!", caso contrario retorna a frase String: "ERRO: Reserva Não Encontrada!".
     */
    public String cancelarReserva(Cliente c, Quarto q, int anoInicial, int mesInicial, int diaInicial){
        for(Reserva r : reservas){
            if(r.getCliente().equals(c) && r.getQuarto().equals(q) && r.getAnoInicial() == anoInicial && r.getMesInicial() == mesInicial && r.getDiaInicial() == diaInicial){
                reservas.remove(r);
                return "Reserva Cancelada com Sucesso!";
            }
        }
        return "ERRO: Reserva Não Encontrada!";
    }
    /**
     * Método que informa a descrição de cada tipo de quarto.
     */
    public void infoTiposQuarto(){
        System.out.println(QuartoComum.infoTipoQuarto()+"\n");
        System.out.println(QuartoGold.infoTipoQuarto()+".\n");
        System.out.println(QuartoDiamond.infoTipoQuarto()+"\n");
    }
    /**
     * Método que lista as informações de todos os quartos cadastrados no hotel ordenados pelo seu código.
     */
    public void listarQuartos(){
        quartos.sort(getComparadorQuarto(1));
        if(quartos.size() != 0){
            for(Quarto q : quartos){
                System.out.println(q);
            }
        }else{
            System.out.println("Nenhum quarto registrado!");
        }
    }
    /**
     * Método que lista as informações de todos os cliente cadastrados no hotel.
     */
    public void listarClientes(){
        if(clientes.size() != 0){
            for(Cliente c : clientes){
                System.out.println(c+"\n");
            }
        }else{
            System.out.println("Nenhum cliente cadastrado!");
        }
    }
    /**
     * Método que lista todas as revervas de um quarto específico.
     * @param codigo Inteiro contendo o código do quarto que terá suas reservas listadas.
     */
    public void listarReservasQuarto(int codigo){
        Quarto q = buscarQuarto(codigo);
        if(q != null){
            if(reservas.size() != 0){
                System.out.println("Quarto reservado nas datas:");
                for(Reserva r : reservas){
                    if(r.getQuarto().equals(q)){
                        System.out.println(r);
                    }
                }
            }else{
                System.out.println("Nenhuma reserva cadastrada.");
            }
        }else{
            System.out.println("ERRO: Código de Quarto inexistente!");
        }
    }
    /**
     * Método que lista o valor individual e total das reservas feitas por um cliente.
     * @param c Variável do tipo Cliente contendo o cliente que terá os valores das suas reservas listadas.
     */
    public void listarReservasCliente(Cliente c){
        double total = 0;
        for(Reserva r : reservas){
            if(r.getCliente().equals(c)){
                double x = r.calcularValor();
                System.out.println("Códido do Quarto: "+r.getQuarto().getCodigoQuarto());
                System.out.println("Quarto Tipo: "+r.getQuarto().getTipo());
                System.out.println("Hospedados: "+r.getQuantidadeHospedados()+" pessoa(s)");
                System.out.printf("Preço: R$ %.2f\n", x);
                System.out.println("Data: "+r+"\n");
                total += x;
            }
        }
        if(total != 0){
            System.out.printf("Total a ser pago: R$ %.2f\n", total);
        }else{
            System.out.println("Nenhuma Reserva feita.");
        }
    }
    /**
     * Método que adiciona uma reserva na lista de reservas do hotel.
     * @param cliente Variável do tipo Cliente contendo o cliente que terá sua reserva efetuada.
     * @param quarto Variável do tipo Quarto contendo o quarto que será reservado.
     * @param anoInicial Inteiro contendo o ano inicial da reserva.
     * @param mesInicial Inteiro contendo o mês inicial da reserva.
     * @param diaInicial Inteiro contendo o dia inicial da reserva.
     * @param quantidadeDias Inteiro contendo quantos dias terá a reserva.
     * @param quantidadeHospedados Inteiro contendo a quantidade de hóspedes que ficaram no quarto reservado.
     * @return - Caso a reserva seja feita com sucesso retorna a String:"Quarto Reservado com Sucesso!", do contrário retorna a String informando o erro ocorrido.
     */
    public String reservar(Cliente cliente, Quarto quarto, int anoInicial, int mesInicial, int diaInicial, int quantidadeDias, int quantidadeHospedados){
        Reserva r = new Reserva(cliente, quarto, anoInicial, mesInicial, diaInicial, quantidadeDias, quantidadeHospedados);
        int verificado = verificarReserva(r);
        if(verificado == 1){
            reservas.add(r);
            quarto.reservado();
            contabilizarMes(mesInicial);
            return "Quarto Reservado com Sucesso!";
        }else if(verificado == 0){
            return "ERRO: Quarto já reservado nessa data!";
        }else if(verificado == 2){
            return "ERRO: Mês Inválido!";
        }else if(verificado == 3){
            return "ERRO: Quantidade de pessoas excede o máximo permitido no quarto!";
        }
        return "ERRO: A data da reserva não pode ser anterior a data atual!";
    }
    /**
     * Método que verifica se a reserva pode ser feita com sucesso.
     * @param r Variável do tipo Reserva contendo a reserva que deseja ser efetuada.
     * @return Caso seja possível efetuar a reserva retorna 1, caso o quarto já esteja reservado retorna 0, caso a data inicial informada seja anterior a data da maquina retorna -1.
     */
    private int verificarReserva(Reserva r){
        ArrayList <Reserva> reservasQuarto = buscarReservasQuarto(r.getQuarto());
        if(reservasQuarto != null){
            LocalDateTime dataAgora = LocalDateTime.now();
            if(r.getDiaInicial() < dataAgora.getDayOfMonth() && r.getMesInicial() <= dataAgora.getMonthValue() && r.getAnoInicial() <= dataAgora.getYear()){
                return -1;
            }
            for(Reserva verificador : reservasQuarto){
                if(r.getDiaInicial() >= verificador.getDiaInicial() && r.getMesInicial() >= verificador.getMesInicial() && r.getAnoInicial() >= verificador.getAnoInicial()){
                    if(r.getDiaFinal() <= verificador.getDiaFinal() && r.getMesFinal() <= verificador.getMesFinal() && r.getAnoFinal() <= verificador.getAnoFinal()){
                        return 0;
                    }
                }
            }
            if(r.getMesInicial() > 12 || r.getMesInicial() < 1){
                return 2;
            }if(r.getQuantidadeHospedados() > r.getQuarto().getMaxPessoas()){
                return 3;
            }
        }
        return 1;
    }
    /**
     * Método que busca um mês do ano.
     * @param mes Inteiro referente ao mês buscado.
     * @return - Caso seja o mês seja encontrado retorna a variável do tipo ContadorMes contendo o mês buscado, do contrário retorna NULL.
     */
    private ContadorMes buscarMes(int mes){
        for(ContadorMes cm : contadorMeses){
            if(cm.getNumeroMes() == mes){
                return cm;
            }
        }
        return null;
    }
    /**
     * Método para contabiliza uma reserva ao mês que ela foi feita.
     * @param mes Inteiro referente ao mês a ser contabilizado.
     */
    private void contabilizarMes(int mes){
        ContadorMes cm = buscarMes(mes);
        cm.contabilizar();
    }
    /**
     * Método que gera o relatorio de todos os meses ordenado pelo mais reservado.
     */
    public void relatorioMeses(){
        contadorMeses.sort(getComparadorMeses(2));
        for(ContadorMes cm : contadorMeses){
            System.out.println(cm);
        }
    }
    /**
     * Método que gera o relatório de cada um dos quartos do hotel ordenado pelo mais reservado.
     */
    public void relatorioQuartos(){
        quartos.sort(getComparadorQuarto(2));
        if(quartos.size() != 0){
            double total=0;
            for(Quarto q : quartos){
                double tg = q.getTotalGerado();
                System.out.println("Códido do Quarto: "+q.getCodigoQuarto());
                System.out.println("Quarto Tipo: "+q.getTipo());
                System.out.println("Reservado: "+q.getVezesReservado()+" vezes");
                System.out.println("Quantia Gerada: R$ "+tg+"\n");
                total+=tg;
            }
            System.out.println("Quantia Monetária Total Gerada Pelo Hotel: "+total+"\n");
        }else{
            System.out.println("Nenhum Quarto Cadastrado");
        }
    }
    /**
     * Método que lista todos os meses do ano em sua ordem cronológica.
     */
    public void mostrarMeses(){
        contadorMeses.sort(getComparadorMeses(1));
        for(ContadorMes cm : contadorMeses){
            System.out.printf("%d - %s\n", cm.getNumeroMes(), cm.getNomeMes());
        }
    }
    /**
     * Método de ordenção dos meses.
     * @param i Inteiro contendo o tipo de ordenação que deverá ser feita, 1 para ordenação cronológica dos meses do ano, 2 para ordenação de vezes que o mês recebeu uma reserva.
     * @return Variável do tipo Comparator contendo o comparador de ordenação desejado.
     */
    private Comparator<ContadorMes> getComparadorMeses(int i){
        if(i == 1){
            //Ordena em ordem cronológica os meses do ano.
            Comparator<ContadorMes> comparador = new Comparator<ContadorMes>(){
                    @Override
                    public int compare(ContadorMes cm1, ContadorMes cm2){
                        return cm1.getNumeroMes()-cm2.getNumeroMes();
                    }
            };
            return comparador;
        }else{
            //Ordena em ordem de vezes que o mês recebeu uma reserva.
            Comparator<ContadorMes> comparador = new Comparator<ContadorMes>(){
                @Override
                public int compare(ContadorMes cm1, ContadorMes cm2){
                    return (-1)*(cm1.getContador()-cm2.getContador());
                }
            };
            return comparador;
        }
    }
    /**
     * Método de ordenção dos quartos.
     * @param i Inteiro contendo o tipo de ordenação que deverá ser feita, 1 para ordenação crescente pelo código do quarto, 2 para ordenação decrescente da quantidade de vezes que o quarto foi reservado.
     * @return - Variável do tipo Comparator contendo o comparador de ordenação desejado.
     */
    private Comparator<Quarto> getComparadorQuarto(int i){
        if(i == 1){
            //Ordena em ordem crescendo os quartos pelo seu código.
            Comparator<Quarto> comparador = new Comparator<Quarto>(){
                @Override
                public int compare(Quarto q1, Quarto q2){
                    return q1.getCodigoQuarto()-q2.getCodigoQuarto();
                }
            };
            return comparador;
        }else{
            //Ordena em ordem decrescendo os quartos pela quantidade de vezes que foram reservados.
            Comparator<Quarto> comparador = new Comparator<Quarto>(){
                @Override
                public int compare(Quarto q1, Quarto q2){
                    return (-1)*(q1.getVezesReservado()-q2.getVezesReservado());
                }
            };
            return comparador;
        }
    }
}