package br.edu.ifpe.reservas.modelo;

// Herda as características de LocalDeEvento
public class SalaDeExposicao extends LocalDeEvento {

    // Construtor que envia os dados para a superclasse
    public SalaDeExposicao(String codigo, String nome, int capacidade) {
        super(codigo, nome, capacidade);
    }

    // Identifica o tipo do local
    @Override
    public String tipo() {
        return "Sala de Exposição";
    }

    // Duração máxima de 5 horas
    @Override
    public int duracaoMaximaMinutos() {
        return 5 * 60;
    }

    // Horário de abertura: 09:00
    @Override
    public int aberturaMinutos() {
        return 9 * 60;
    }

    // Horário de fechamento: 18:00
    @Override
    public int fechamentoMinutos() {
        return 18 * 60;
    }

    // Exporta os dados para CSV
    @Override
    public String paraCsv() {
        return "SalaDeExposicao;" + getCodigo() + ";" 
                + getNome() + ";" + getCapacidade();
    }
}