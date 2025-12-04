import java.time.LocalDateTime;
import java.util.Scanner;

/**
 * Classe principal responsável por exibir o menu
 * e chamar os métodos da classe Estacionamento.
 */
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Cria um estacionamento com capacidade para 10 veículos
        Estacionamento estacionamento = new Estacionamento(10);

        int opcao = -1;

        // Enquanto o usuário não digitar 0, o menu continua repetindo
        while (opcao != 0) {

            System.out.println("\n------ MENU ESTACIONAMENTO ------");
            System.out.println("1 - Registrar entrada");
            System.out.println("2 - Registrar saída");
            System.out.println("3 - Mostrar vagas disponíveis");
            System.out.println("4 - Mostrar veículos presentes");
            System.out.println("5 - Pesquisar veículo");
            System.out.println("6 - Relatório de faturamento");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            /**
             * Aqui usamos try/catch para evitar que o programa quebre
             * quando o usuário digita uma letra ao invés de número.
             * Uso de IA-CHAT
             */
            try {
                // Lê a opção como STRING e converte para número
                opcao = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida! Digite apenas números.");
                opcao = -1; // mantém o programa rodando
                continue;   // volta para o início do while
            }

            switch (opcao) {

                //OPÇÃO 1 — Registrar entrada

                case 1:
                    System.out.print("Placa do veículo: ");
                    String placaEntrada = sc.nextLine();

                    System.out.println("Tipo do veículo:");
                    System.out.println("1 - Carro");
                    System.out.println("2 - Moto");

                    // Se digitar 1 → CARRO, qualquer outra coisa → MOTO
                    String tipo = sc.nextLine().equals("1") ? "CARRO" : "MOTO";

                    // A entrada sempre pega data/hora atual
                    LocalDateTime entrada = LocalDateTime.now();

                    estacionamento.registrarEntrada(placaEntrada, tipo, entrada);
                    break;

                /**
                 * OPÇÃO 2 — Registrar saída
                 */
                case 2:
                    System.out.print("Placa do veículo: ");
                    estacionamento.registrarSaida(sc.nextLine());
                    break;

                /**
                 * OPÇÃO 3 — Mostrar vagas disponíveis
                 */
                case 3:
                    estacionamento.mostrarVagas();
                    break;

                /**
                 * OPÇÃO 4 — Listar veículos presentes
                 */
                case 4:
                    estacionamento.listarVeiculos();
                    break;

                /**
                 * OPÇÃO 5 — Pesquisar veículo pela placa
                 */
                case 5:
                    System.out.print("Placa: ");
                    estacionamento.pesquisar(sc.nextLine());
                    break;

                /**
                 * OPÇÃO 6 — Mostrar total arrecadado
                 */
                case 6:
                    estacionamento.mostrarFaturamento();
                    break;

                /**
                 * OPÇÃO 0 — Encerrar o programa
                 */
                case 0:
                    System.out.println("Encerrando...");
                    break;

                /**
                 * Qualquer outra opção = inválida
                 */
                default:
                    System.out.println("Opção inválida.");
            }
        }

        sc.close();
    }
}
