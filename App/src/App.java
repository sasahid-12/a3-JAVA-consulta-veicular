//import Model.*;
import java.util.Scanner;

public class App {
        
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int opcao;
        do{
            System.out.println("----------------------------------");
            System.out.println("1 - Cadastrar veículo");
            System.out.println("2 - Cadastrar motorista");
            System.out.println("3 - Cadastrar multa à veículo");
            System.out.println("4 - Consultar multas por veículo");
            System.out.println("0 - Sair");
            System.out.println("----------------------------------");
            System.out.println("Digite uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("vc escolheu 1");
                    break;
            
                case 2:
                    System.out.println("vc escolheu 2");
                    break;

                case 3:    
                    System.out.println("vc escolheu 3");
                    break;

                case 4:
                    System.out.println("vc escolheu 4");
                    break;

                case 0:
                    System.out.println("vc escolheu 0");
                    break;                

                default:
                    System.out.println("Opção inválida!");
                    break;
            }

        }while(opcao < 0 || opcao > 4);
        sc.close();
    }
}
