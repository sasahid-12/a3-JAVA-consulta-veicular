import Model.*;
import java.util.Scanner;

public class App {

    static final int MAX = 10;

    static Veiculo[] veiculos = new Veiculo[MAX];
    static Motorista[] motoristas = new Motorista[MAX];
    static Multa[] multas = new Multa[MAX];
    static int[][] matrizMultas = new int[MAX][2];  

    static int qtdVeiculos = 0;
    static int qtdMotoristas = 0;
    static int qtdMultas = 0;

    public static void main(String[] args) throws Exception {
        int opcao;
        do{

            Scanner lerOpcao = new Scanner(System.in);
            System.out.println("----------------------------------");
            System.out.println("1 - Cadastrar veículo");
            System.out.println("2 - Cadastrar motorista");
            System.out.println("3 - Cadastrar multa à veículo");
            System.out.println("4 - Consultar multas por veículo");
            System.out.println("0 - Sair");
            System.out.println("----------------------------------");
            System.out.println("Digite uma opção: ");
            opcao = lerOpcao.nextInt();
            lerOpcao.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarVeiculo();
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
            lerOpcao.close();
        }while(opcao < 0 || opcao > 4);
    }
    
    /* CADASTROS */
    
    public static void cadastrarVeiculo() {
        Scanner lerCadastroString = new Scanner(System.in);
        Scanner lerCadastroInt = new Scanner(System.in);

        if(qtdVeiculos >= MAX){
            System.out.println("Número máximo de veículos atingidos!");
            lerCadastroString.close();
            lerCadastroInt.close();
            return;
        }

        System.out.println("Tipo veículo: 1 - Automovel" + "\n" + "2 - Motocicleta" + "\n" + "3 - Caminhão");
        int tipo = lerCadastroInt.nextInt();
        
        if(tipo > 3 || tipo < 1){
            System.out.println("Tipo de veículo inválido");
            lerCadastroString.close();
            lerCadastroInt.close();
            return ;
        }

        System.out.print("Chassi: ");
        String chassi = lerCadastroString.nextLine();

        System.out.print("Placa: ");
        String placa = lerCadastroString.next();

        System.out.print("Ano: ");
        int ano = lerCadastroInt.nextInt();

        System.out.print("Modelo: ");
        String modelo = lerCadastroString.next();

        System.out.print("Marca: ");
        String marca = lerCadastroString.next();

        System.out.print("Cor: ");
        String cor = lerCadastroString.next();

        if(tipo == 1)
        {

            System.out.print("Categoria do carro: ");
            String categoria = lerCadastroString.nextLine();

            System.out.print("Número de portas: ");
            int numPortas = lerCadastroInt.nextInt();

            System.out.print("Número de portas: ");
            int numPassageiros = lerCadastroInt.nextInt();

            veiculos[qtdVeiculos] = new Automovel(placa, chassi, ano, modelo, cor, marca, categoria, numPortas, numPassageiros);
        
        }
        else if(tipo == 2)
        {
            System.out.print("Categoria da moto: ");
            String categoria = lerCadastroString.nextLine();

            System.out.print("CCs da moto: ");
            int ccMoto = lerCadastroInt.nextInt();

            veiculos[qtdVeiculos] = new Motocicleta(placa, chassi, ano, modelo, cor, marca, ccMoto, categoria);
        }
        else
        {
            System.out.print("Capacidade carga: ");
            int capacidadeCarga = lerCadastroInt.nextInt();

            System.out.print("Quantidade Eixos: ");
            int qtdEixos = lerCadastroInt.nextInt();

            System.out.print("Capacidade carga: ");
            String tipoCarroceria = lerCadastroString.nextLine();

            veiculos[qtdVeiculos] = new Caminhao(placa, chassi, ano, modelo, cor, marca, capacidadeCarga, qtdEixos, tipoCarroceria);
        }

        lerCadastroString.close();
        lerCadastroInt.close();
    };

}
