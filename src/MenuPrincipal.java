import java.util.Scanner;
/**
 * Classe contendo o método "main".
 * Solicita qual menu será executado, entre administrador e cliente.
 * @author Gabriel Lima Cordeiro
 */
public class MenuPrincipal {
    /**
     * Método "main" que inicia o código perguntando se o usuario é um administrador ou um cliente.
     * @param args Parâmetro que possibilita o envio de informações durante a execução do código.
     */
    public static void main(String[] args){
        int op;
        Scanner ent = new Scanner(System.in);
        do{
            System.out.println("\nBem-Vindo, quem está acessando?");
            System.out.println("1 - Administração\n2 - Cliente\n0 - Sair");
            System.out.print("Digite sua opção: ");
            op = ent.nextInt();
            ent.nextLine();
            if(op == 1){
                MenuAdministrador.start();
            }else if(op == 2){
                MenuCliente.start();
            }else if(op == 0){
                System.out.println("Encerrando...");
            }else{
                System.out.println("Opção Inválida!");
            }
        }while(op != 0);
        ent.close();
    }
}
