import java.time.LocalDateTime;

/**
 * Classe responsável por armazenar as informações do veículo.
 * Guarda placa, tipo, hora de entrada e hora de saída.
 */
public class Veiculo {

    // Placa do veículo
    private String placa;

    // Tipo do veículo (CARRO ou MOTO)
    private String tipo;

    // Horário de entrada
    private LocalDateTime entrada;

    // Horário de saída
    private LocalDateTime saida;

    /**
     * Construtor do veículo
       placa Placa do veículo
       tipo Tipo do veículo (CARRO/MOTO)
       entrada Horário de entrada
     */
    public Veiculo(String placa, String tipo, LocalDateTime entrada) {
        this.placa = placa;
        this.tipo = tipo;
        this.entrada = entrada;
    }

    public String getPlaca() {
        return placa;
    }

    public String getTipo() {
        return tipo;
    }

    public LocalDateTime getEntrada() {
        return entrada;
    }

    public LocalDateTime getSaida() {
        return saida;
    }

    public void setSaida(LocalDateTime saida) {
        this.saida = saida;
    }
}
