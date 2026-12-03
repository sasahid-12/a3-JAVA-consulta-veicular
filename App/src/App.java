import Model.*;
import Model.Veiculos.*;
import java.util.Scanner;

public class App {

    static int MAX = 10;

    static Veiculo[] veiculos = new Veiculo[MAX];
    static Motorista[] motoristas = new Motorista[MAX];
    static Multa[] multas = new Multa[MAX];
    static int[][] matrizMultas = new int[MAX][2];

    static int qtdVeiculos = 0;
    static int qtdMotoristas = 0;
    static int qtdMultas = 0;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        int opcao;
        do {
            System.out.println("----------------------------------");
            System.out.println("1 - Cadastrar veículo");
            System.out.println("2 - Cadastrar motorista");
            System.out.println("3 - Cadastrar multa à veículo");
            System.out.println("4 - Consultar veiculos cadastrados");
            System.out.println("5 - Consultar motoristas cadastrados");
            System.out.println("6 - Consultar multas à veículo");
            System.out.println("7 - Adicionar 10 Veiculos");
            System.out.println("8 - Adicionar 10 Motoristas");
            System.out.println("0 - Sair");
            System.out.println("----------------------------------");
            opcao = lerInt("Digite uma opção: ");
            

            switch (opcao) {
                case 1:
                    System.out.println("-----CADASTRO DE VEICULO-----");
                    cadastrarVeiculo();
                    break;
                case 2:
                    System.out.println("-----CADASTRO DE MOTORISTA-----");
                    cadastrarMotorista();
                    break;
                case 3:
                    System.out.println("-----CADASTRO DE MULTA-----");
                    cadastrarMulta();
                    break;
                case 4:
                    System.out.println("-----CONSULTA DE VEICULOS-----");
                    consultarVeiculos();
                    break;

                case 5:
                    System.out.println("-----CONSULTA DE MOTORISTAS-----");
                    consultarMotoristas();
                    break;
                case 6:
                    System.out.println("-----CONSULTAR MULTA À VEICULO-----");
                    consultarMultasPorVeiculo();
                    break;
                case 7:
                    System.out.println("ADICIONANDO VEICULOS...");
                    cadastrar10Veiculos();
                    break;
                case 8:
                    System.out.println("ADICIONANDO MOTORISTAS...");
                    cadastrar10Motoristas();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        } while (opcao != 0);

        sc.close();
    }

    // LEITURA

    public static String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = sc.nextLine().trim();
            if(!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Campo obrigatorio, digite novamente!");
        }
        
    }

    public static int lerInt(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(mensagem));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    public static double lerDouble(String mensagem) {
        while (true) {
            try {
                return Double.parseDouble(lerTexto(mensagem).replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Digite um valor numérico válido.");
            }
        }
    }

    // BUSCAS 

    public static int buscarVeiculo(String placa) {
        for (int i = 0; i < qtdVeiculos; i++) {
            if (veiculos[i].getaPlacaVeiculo().equalsIgnoreCase(placa)) {
                return i;
            }
        }
        return -1;
    }

    public static int buscarMotorista(String cpf) {
        for (int i = 0; i < qtdMotoristas; i++) {
            if (motoristas[i].getaCPFMotorista().equals(cpf)) {
                return i;
            }
        }
        return -1;
    }

    // CADASTROS 

    public static void cadastrarVeiculo() {
        if (qtdVeiculos >= MAX) {
            System.out.println("Número máximo de veículos atingidos!");
            return;
        }

        System.out.println("Tipo veículo: " + "\n" + "1 - Automovel" + "\n" + "2 - Motocicleta" + "\n" + "3 - Caminhão");
        int tipo = lerInt("Escolha uma opção: ");

        if (tipo > 3 || tipo < 1) {
            System.out.println("Tipo de veículo inválido");
            return;
        }

        String placa = lerTexto("Placa: ");
        String chassi = lerTexto("Chassi: ");
        int ano = lerInt("Ano: ");
        String modelo = lerTexto("Modelo: ");
        String marca = lerTexto("Marca: ");
        String cor = lerTexto("Cor: ");

        if (tipo == 1) {
            String categoria = lerTexto("Categoria do carro: ");
            int numPortas = lerInt("Número de portas: ");
            int numPassageiros = lerInt("Número de passageiros: ");

            veiculos[qtdVeiculos] = new Automovel(placa, chassi, ano, modelo, cor, marca, categoria, numPortas, numPassageiros);
        } else if (tipo == 2) {
            String categoria = lerTexto("Categoria da moto: ");
            int ccMoto = lerInt("CCs da moto: ");

            veiculos[qtdVeiculos] = new Motocicleta(placa, chassi, ano, modelo, cor, marca, ccMoto, categoria);
        } else {
            int capacidadeCarga = lerInt("Capacidade carga: ");
            int qtdEixos = lerInt("Quantidade Eixos: ");
            String tipoCarroceria = lerTexto("Tipo de carroceria: ");

            veiculos[qtdVeiculos] = new Caminhao(placa, chassi, ano, modelo, cor, marca, capacidadeCarga, qtdEixos, tipoCarroceria);
        }

        qtdVeiculos++;
        System.out.println("Veiculo cadastrado!");

        limparTela();
    }

    public static void cadastrarMotorista(){
        if(qtdMotoristas >= MAX){
            System.out.println("Limite de motoristas atingidos");
            return;
        }

        String cpfMotorista = lerTexto("Digite o CPF: ");
        String nomeMotorista = lerTexto("Nome completo: ");
        String cnhMotorista = lerTexto("Número CNH: ");
        String categoriaCNH = lerTexto("Categoria da CNH: ");
        String emailMotorista = lerTexto("Digite o email: ");

        motoristas[qtdMotoristas] = new Motorista(nomeMotorista, cpfMotorista, cnhMotorista, categoriaCNH, emailMotorista);
        qtdMotoristas++;
        System.out.println("Motorista cadastrado!");

        limparTela();

    }

    public static void cadastrarMulta(){
        if(qtdMultas >= 10){
            System.out.println("Limite de multas atingido!");
            return;
        }

        int iVeiculo = buscarVeiculo(lerTexto("Placa do veículo: "));
        int iMotorista = buscarMotorista(lerTexto("CPF do motorista: "));

        if (iVeiculo == -1 || iMotorista == -1) {
            System.out.println("Veículo ou motorista não encontrado!");
            return;
        }

        String motivoMulta = lerTexto("Motivo multa: ");
        double valorMulta = lerDouble("Valor da multa: ");

        multas[qtdMultas] = new Multa(veiculos[iVeiculo].getaPlacaVeiculo(), motivoMulta, valorMulta);
        matrizMultas[qtdMultas][0] = iMotorista;
        matrizMultas[qtdMultas][1] = iVeiculo;
        qtdMultas++;
        System.out.println("Multa cadastrada!");

        limparTela();
    }

    // CONSULTAS 

    public static void consultarVeiculos() {
        if (qtdVeiculos == 0) {
            System.out.println("Nenhum veículo cadastrado");
            return;
        }
        for (int i = 0; i < qtdVeiculos; i++) {
            System.out.println(veiculos[i]);
        }

        limparTela();
    }

    public static void consultarMotoristas() {
        if (qtdMotoristas == 0){
            System.out.println("Nenhum motorista cadastrado");
            return;
        }

        for(int i = 0; i < qtdMotoristas; i++){
            System.out.println(motoristas[i]);
        }

        limparTela();
    }

    public static void consultarMultasPorVeiculo() {
        if (qtdVeiculos == 0) {
            System.out.println("Nenhum veículo cadastrado!");
            return;
        }

        String placa = lerTexto("Placa do veículo para consulta: ");
        int iVeiculo = buscarVeiculo(placa);

        if (iVeiculo == -1) {
            System.out.println("Veículo não encontrado!");
            return;
        }

        boolean encontrou = false;

        for (int i = 0; i < qtdMultas; i++) {
            if (matrizMultas[i][1] == iVeiculo) {
                System.out.println(multas[i]);
                System.out.println("Motorista: " + motoristas[matrizMultas[i][0]]);
                System.out.println("----------------------------------");
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhuma multa cadastrada para este veículo.");
        }

        limparTela();
    }

    public static void cadastrar10Veiculos(){
        

        for(int i = 0; i < MAX; i++){
            if(qtdVeiculos >= MAX){break;}

            String placa = String.format("TST%04d", i + 1);
            String chassi = "CHASSI" + (i + 1);
            int ano = 2015 + i;
            String modelo = "Modelo " + (i + 1);

            veiculos[qtdVeiculos] = new Automovel(placa, chassi, ano, modelo,  "Preto", "Ford", "Sedan", 4, 5);
        
            qtdVeiculos++;
        }

        limparTela();
    }

    public static void cadastrar10Motoristas(){
        

        for(int i = 0; i < MAX; i++){
            if(qtdMotoristas >= MAX){break;}
            
            String[] categorias = {"A", "B", "C", "D", "E"};
            String cpf = String.format("%011d", i + 1);
            String nome = "Motorista " + (i + 1);
            String cnh = String.format("%011d", 50000000000L + i);
            String categoria = categorias[i % categorias.length];
            String email = "motorista" + (i + 1) + "@empresa.com";

            motoristas[qtdMotoristas] = new Motorista(nome, cpf, cnh, categoria, email);
            qtdMotoristas++;
        
        }

        limparTela();
    }

    public static void limparTela() {
        for (int i = 0; i < 3; i++) {
            System.out.println();
        }
    }

}