import java.util.Scanner;

public class Main{
    static void main(String[] args) {
        Scanner watch = new Scanner(System.in);
        String name = "Iron Man";
        String accType = "Corrente";
        double initialValue = 2500;

        int reset = 0;
        while(reset == 0){
            System.out.println("-------------------------------------------");
            System.out.printf("Dados inicias do cliente:%n%n");
            System.out.printf("Nome:            %s%n", name);
            System.out.printf("Tipo conta:      %s%n", accType);
            System.out.printf("Saldo inicial:   R$ %.2f%n", initialValue);
            System.out.printf("-------------------------------------------%n%n");
            System.out.printf("Operações%n%n");
            System.out.println("1- Consultar saldo");
            System.out.println("2- Receber valor");
            System.out.println("3- Transferir valor");
            System.out.printf("4- Exit%n%n");
            System.out.println("Digite a opção desejada: ");
            int opcao = watch.nextInt();
            if (opcao == 1){
                System.out.println(initialValue);
                
            } else if (opcao == 2) {

            } else if (opcao == 3){
                
            } else if (opcao == 4) {
                
            }
        }

    }
}

