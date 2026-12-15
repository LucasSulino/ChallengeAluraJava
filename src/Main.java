import java.util.Scanner;

public class Main{
    static void main(String[] args) {
        Scanner watch = new Scanner(System.in);
        String name = "Iron Man";
        String accType = "Corrente";
        double initialValue = 2500;
        int opcao = 0;

        System.out.println("-------------------------------------------");
        System.out.printf("Dados inicias do cliente:%n%n");
        System.out.printf("Nome:            %s%n", name);
        System.out.printf("Tipo conta:      %s%n", accType);
        System.out.printf("Saldo inicial:   R$ %.2f%n", initialValue);
        System.out.printf("-------------------------------------------%n%n");

        String menu = """
                Operações
               
                1- Consultar saldo
                2- Receber valor
                3- Transferir valor
                4- Exit
                
                """;

        while(opcao != 4){
            System.out.println(menu);
            opcao = watch.nextInt();
            if (opcao == 1){
                System.out.println(initialValue);
            } else if (opcao == 2){
                System.out.printf("Valor recebido: ");
                double recieveValue = watch.nextDouble();
                initialValue += recieveValue;
                System.out.printf("Novo saldo R$ %.2f%n ", initialValue);
            } else if (opcao == 3) {
                System.out.println("Qual o valueSend que deseja transferir?");
                double valueSend = watch.nextDouble();
                if (valueSend > initialValue){
                    System.out.println("Não há saldo para realizar essa transferencia;");
                } else {
                    initialValue -= valueSend;
                    System.out.printf("Novo saldo R$ %.2f%n ", initialValue);
                }
            }  else if (opcao != 4){
                System.out.printf("Digite um valor Válido");
            }
        }
    }
}

