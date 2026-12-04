package br.edu.ifpe.reservas.modelo;

// Herda as características da classe LocalDeEvento
public class Anfiteatro extends LocalDeEvento {

    // Construtor que envia os dados para a superclasse
    public Anfiteatro(String codigo, String nome, int capacidade) {
        super(codigo, nome, capacidade);
    }

    // Identifica o tipo do local
    @Override
    public String tipo() {
        return "Anfiteatro";
    }

    // Duração máxima de 8 horas
    @Override
    public int duracaoMaximaMinutos() {
        return 8 * 60;
    }

    // Horário de abertura: 08:00
    @Override
    public int aberturaMinutos() {
        return 8 * 60;
    }

    // Horário de fechamento: 22:00
    @Override
    public int fechamentoMinutos() {
        return 22 * 60;
    }

    // Transforma os dados do anfiteatro em uma linha CSV
    @Override
    public String paraCsv() {
        return "Anfiteatro;" + getCodigo() + ";" + getNome() + ";" + getCapacidade();
    }
}