import controller.AnimalController;
import controller.AdotanteController;
import controller.AdocaoController;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AnimalController animalController = new AnimalController();
        AdotanteController adotanteController = new AdotanteController();
        AdocaoController adocaoController = new AdocaoController(
                animalController.getService(),
                adotanteController.getService()
        );

        int opcao;

        do {
            System.out.println("\n--- MENU DE ADOÇÃO DE ANIMAIS ---");
            System.out.println("1. Cadastrar Animal");
            System.out.println("2. Listar Animais");
            System.out.println("3. Cadastrar Adotante");
            System.out.println("4. Listar Adotantes");
            System.out.println("5. Registrar Adoção");
            System.out.println("6. Listar Adoções");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("--- Cadastro de Animal ---");
                    System.out.print("Nome: ");
                    String nomeAnimal = sc.nextLine();
                    System.out.print("Espécie (Ex: Cachorro): ");
                    String especie = sc.nextLine();
                    System.out.print("Raça (Ex: Labrador): ");
                    String raca = sc.nextLine();
                    System.out.print("Idade: ");
                    int idade = sc.nextInt();
                    sc.nextLine();

                    animalController.cadastrarAnimal(nomeAnimal, especie, raca, idade);
                    break;

                case 2:
                    System.out.println("--- Lista de Animais ---");
                    animalController.listarTodosAnimais();
                    break;

                case 3:
                    System.out.println("--- Cadastro de Adotante ---");
                    System.out.print("Nome: ");
                    String nomeAdotante = sc.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = sc.nextLine();
                    System.out.print("Endereço: ");
                    String endereco = sc.nextLine();

                    adotanteController.cadastrarAdotante(nomeAdotante, telefone, endereco);
                    break;

                case 4:
                    System.out.println("--- Lista de Adotantes ---");
                    adotanteController.listarTodosAdotantes();
                    break;

                case 5:
                    System.out.println("--- Registro de Adoção ---");
                    System.out.println("Animais disponíveis:");
                    animalController.listarTodosAnimais();
                    System.out.print("Digite o ID do Animal: ");
                    int idAnimal = sc.nextInt();

                    System.out.println("\nAdotantes cadastrados:");
                    adotanteController.listarTodosAdotantes();
                    System.out.print("Digite o ID do Adotante: ");
                    int idAdotante = sc.nextInt();
                    sc.nextLine();


                    adocaoController.registrarAdocao(idAnimal, idAdotante, LocalDate.now());
                    break;

                case 6:
                    System.out.println("--- Histórico de Adoções ---");
                    adocaoController.listarTodasAdocoes();
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }

        } while (opcao != 0);

        sc.close();
    }
}