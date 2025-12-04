import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/**
 * Classe principal de controle do estacionamento.
 * Gerencia vagas, lista de veículos e o faturamento.
 * (Agora também trata tipos de veículos: CARRO e MOTO)
 */
public class Estacionamento {

    private int capacidade;
    private double totalArrecadado = 0;

    // Lista de veículos atualmente estacionados
    private ArrayList<Veiculo> veiculos = new ArrayList<>();

    // ADICIONADO PARA FORMATAR DATA/HORA NO PADRÃO BRASILEIRO
    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public Estacionamento(int capacidade) {
        this.capacidade = capacidade;
    }

    /**
     * Registra a entrada de um veículo caso haja vaga.
     * Agora também recebe o tipo do veículo (CARRO/MOTO).
     */
    public boolean registrarEntrada(String placa, String tipo, LocalDateTime horaEntrada) {

        if (veiculos.size() >= capacidade) {
            System.out.println("Estacionamento cheio!");
            return false;
        }

        // >>> Aqui foi adicionado o tipo do veículo <<<
        veiculos.add(new Veiculo(placa, tipo, horaEntrada));

        System.out.println("Entrada registrada!");
        return true;
    }

    /**
     * Registra a saída de um veículo, calcula tempo e pagamento
     * Agora o cálculo depende do tipo (CARRO/MOTO) — OPCIONAL IMPLEMENTADO.
     */
    public boolean registrarSaida(String placa) {

        for (Veiculo v : veiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {

                // Hora atual como saída
                LocalDateTime agora = LocalDateTime.now();
                v.setSaida(agora);

                // Calcula tempo de permanência em horaS
                long horas = v.getEntrada().until(agora, ChronoUnit.HOURS);
                if (horas == 0) horas = 1;

               // Opcional carro - moto

                double valor = 0;

                // Valores para CARRO
                if (v.getTipo().equalsIgnoreCase("CARRO")) {
                    valor = 12; // primeira hora

                    if (horas > 1) {
                        valor += (horas - 1) * 8; // horas adicionais
                    }
                }

                // Valores para MOTO
                else if (v.getTipo().equalsIgnoreCase("MOTO")) {
                    valor = 8; // primeira hora

                    if (horas > 1) {
                        valor += (horas - 1) * 5; // adicionais
                    }
                }

                totalArrecadado += valor;

                System.out.println("Tipo: " + v.getTipo());
                System.out.println("Tempo estacionado: " + horas + " hora(s)");
                System.out.println("Valor a pagar: R$ " + valor);

                veiculos.remove(v);
                return true;
            }
        }

        System.out.println("Veículo não encontrado.");
        return false;
    }

    /**
     * Mostra vagas ocupadas e vagas disponíveis.
     */
    public void mostrarVagas() {
        System.out.println("Vagas ocupadas: " + veiculos.size());
        System.out.println("Vagas disponíveis: " + (capacidade - veiculos.size()));
    }

    /**
     * Lista todos os veículos presentes no estacionamento.
     */
    public void listarVeiculos() {
        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veículo estacionado.");
            return;
        }

        System.out.println("Veículos presentes:");
        for (Veiculo v : veiculos) {

            // >>> FORMATAÇÃO DE DATA <<<
            System.out.println("- Placa: " + v.getPlaca() +
                    " | Tipo: " + v.getTipo() +
                    " | Entrada: " + v.getEntrada().format(formato));
        }
    }

    /**
     * Pesquisa um veículo pela placa.
     */
    public void pesquisar(String placa) {
        for (Veiculo v : veiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {

                System.out.println("Veículo encontrado!");
                System.out.println("Placa: " + v.getPlaca());
                System.out.println("Tipo: " + v.getTipo());
                System.out.println("Entrada: " + v.getEntrada().format(formato));

                return;
            }
        }
        System.out.println("Veículo não está no estacionamento");
    }

    /**
     * Exibe o total arrecadado até o momento.
     */
    public void mostrarFaturamento() {
        System.out.println("Total arrecadado: R$" + totalArrecadado);
    }
}
