package br.edu.ifpe.reservas.modelo;

// Representa uma reserva de um local de evento
public class Reserva implements Exportavel {

    // Atributos privados da reserva
    private final int numero;
    private final LocalDeEvento local;
    private final String solicitante;
    private final String data;
    private final int inicioMinutos;
    private final int fimMinutos;
    private final String finalidade;

    // Construtor responsável por validar os dados
    public Reserva(int numero, LocalDeEvento local, String solicitante,
                   String data, int inicioMinutos, int fimMinutos,
                   String finalidade) {

        if (numero <= 0) {
            throw new IllegalArgumentException("Número de reserva inválido.");
        }

        if (local == null) {
            throw new IllegalArgumentException("Local não informado.");
        }

        if (solicitante == null || solicitante.isBlank()) {
            throw new IllegalArgumentException("Solicitante inválido.");
        }

        if (data == null || data.isBlank()) {
            throw new IllegalArgumentException("Data inválida.");
        }

        if (finalidade == null || finalidade.isBlank()) {
            throw new IllegalArgumentException("Finalidade inválida.");
        }

        // Os horários devem estar entre 00:00 e 23:59
        if (inicioMinutos < 0 || inicioMinutos >= 1440 ||
            fimMinutos < 0 || fimMinutos >= 1440) {
            throw new IllegalArgumentException("Horário inválido.");
        }

        // O término precisa acontecer depois do início
        if (fimMinutos <= inicioMinutos) {
            throw new IllegalArgumentException("Horário de término inválido.");
        }

        this.numero = numero;
        this.local = local;
        this.solicitante = solicitante;
        this.data = data;
        this.inicioMinutos = inicioMinutos;
        this.fimMinutos = fimMinutos;
        this.finalidade = finalidade;
    }

    // Retorna a identificação da reserva
    public int getNumero() {
        return numero;
    }

    // Retorna o local reservado
    public LocalDeEvento getLocal() {
        return local;
    }

    public String getSolicitante() {
        return solicitante;
    }

    public String getData() {
        return data;
    }

    public int getInicioMinutos() {
        return inicioMinutos;
    }

    public int getFimMinutos() {
        return fimMinutos;
    }

    public String getFinalidade() {
        return finalidade;
    }

    // Calcula a duração total da reserva
    public int duracaoMinutos() {
        return fimMinutos - inicioMinutos;
    }

    // Verifica se duas reservas ocupam o mesmo local e horário
    public boolean conflitaCom(Reserva outra) {

        if (outra == null) {
            return false;
        }

        // Verifica se as reservas pertencem ao mesmo local
        boolean mesmoLocal = local.getCodigo()
                .equals(outra.local.getCodigo());

        // Verifica se acontecerão no mesmo dia
        boolean mesmaData = data.equals(outra.data);

        // Verifica se os horários estão sobrepostos
        boolean horariosSobrepostos =
                inicioMinutos < outra.fimMinutos &&
                outra.inicioMinutos < fimMinutos;

        return mesmoLocal && mesmaData && horariosSobrepostos;
    }

    // Formata os minutos no padrão HH:mm
    private String formatarHorario(int minutos) {
        return String.format("%02d:%02d", minutos / 60, minutos % 60);
    }

    // Exporta as informações da reserva para CSV
    @Override
    public String paraCsv() {
        return numero + ";" + local.getCodigo() + ";" +
                solicitante + ";" + data + ";" +
                formatarHorario(inicioMinutos) + ";" +
                formatarHorario(fimMinutos) + ";" + finalidade;
    }
}