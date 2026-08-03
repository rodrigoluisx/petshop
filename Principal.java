import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Pet pet = new Pet();

        System.out.println("===== CADASTRO DO PET =====");

        System.out.print("Nome: ");
        pet.setNome(scanner.nextLine());

        System.out.print("Espécie: ");
        pet.setEspecie(scanner.nextLine());

        System.out.print("Idade: ");
        pet.setIdade(scanner.nextInt());

        System.out.print("Peso: ");
        pet.setPeso(scanner.nextDouble());

        System.out.print("Energia (0 a 100): ");
        pet.setEnergia(scanner.nextInt());

        System.out.print("Fome (0 a 100): ");
        pet.setFome(scanner.nextInt());

        System.out.print("Felicidade (0 a 100): ");
        pet.setFelicidade(scanner.nextInt());

        int opcao;

        do {

            System.out.println("\n========= PET SHOP JAVA =========");
            System.out.println("1 - Mostrar ficha");
            System.out.println("2 - Alimentar");
            System.out.println("3 - Brincar");
            System.out.println("4 - Dormir");
            System.out.println("5 - Verificar estado");
            System.out.println("6 - Calcular banho");
            System.out.println("7 - Verificar saúde");
            System.out.println("8 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    pet.mostrarFicha();
                    break;

                case 2:
                    pet.alimentar();
                    break;

                case 3:
                    pet.brincar();
                    break;

                case 4:
                    pet.dormir();
                    break;

                case 5:
                    pet.verificarEstado();
                    break;

                case 6:
                    pet.calcularBanho();
                    break;

                case 7:
                    pet.verificarSaude();
                    break;

                case 8:
                    System.out.println("Programa encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");

            }

        } while (opcao != 8);

        scanner.close();
    }
}