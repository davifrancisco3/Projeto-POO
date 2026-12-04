package br.edu.ifpe.reservas.modelo;

// Herda os atributos e métodos de LocalDeEvento
public class PatioCoberto extends LocalDeEvento {

    // Construtor recebe os dados e envia para a superclasse
    public PatioCoberto(String codigo, String nome, int capacidade) {
        super(codigo, nome, capacidade);
    }

    // Define o tipo do local
    @Override
    public String tipo() {
        return "Pátio Coberto";
    }

    // Duração máxima de 6 horas
    @Override
    public int duracaoMaximaMinutos() {
        return 6 * 60;
    }

    // Horário de abertura: 07:00
    @Override
    public int aberturaMinutos() {
        return 7 * 60;
    }

    // Horário de fechamento: 22:00
    @Override
    public int fechamentoMinutos() {
        return 22 * 60;
    }

    // Exporta os dados do local para CSV
    @Override
    public String paraCsv() {
        return "PatioCoberto;" + getCodigo() + ";" + getNome() + ";" + getCapacidade();
    }
}