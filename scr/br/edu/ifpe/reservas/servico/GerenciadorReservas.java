package br.edu.ifpe.reservas.servico;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import br.edu.ifpe.reservas.modelo.LocalDeEvento;
import br.edu.ifpe.reservas.modelo.Reserva;

import br.edu.ifpe.reservas.excecao.ConflitoDeHorarioException;
import br.edu.ifpe.reservas.excecao.RegraDeReservaException;

public class GerenciadorReservas {

    private final HashMap<String, LocalDeEvento> locais;
    private final ArrayList<Reserva> reservas;

    // Inicializa as coleções utilizadas pelo gerenciador.
    public GerenciadorReservas() {
        locais = new HashMap<>();
        reservas = new ArrayList<>();
    }

    // Cadastra um local, impedindo códigos duplicados.
    public void cadastrarLocal(LocalDeEvento local) {

        if (local == null) {
            throw new IllegalArgumentException("Local não informado.");
        }

        String codigo = local.getCodigo();

        if (locais.containsKey(codigo)) {
            throw new IllegalArgumentException(
                "Já existe um local com esse código."
            );
        }

        locais.put(codigo, local);
    }

    // Busca um local utilizando seu código.
    public LocalDeEvento buscarLocal(String codigo) {

        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("Código inválido.");
        }

        return locais.get(codigo);
    }

    // Retorna uma lista com todos os locais cadastrados.
    public ArrayList<LocalDeEvento> listarLocais() {
        return new ArrayList<>(locais.values());
    }

    // Realiza uma reserva após verificar as regras e os conflitos.
    public void reservar(Reserva reserva)
            throws ConflitoDeHorarioException, RegraDeReservaException {

        if (reserva == null) {
            throw new RegraDeReservaException(
                "Reserva não informada."
            );
        }

        LocalDeEvento local = buscarLocal(
            reserva.getLocal().getCodigo()
        );

        if (local == null) {
            throw new RegraDeReservaException(
                "O local não está cadastrado."
            );
        }

        if (reserva.getInicioMinutos() < local.aberturaMinutos()
                || reserva.getFimMinutos() > local.fechamentoMinutos()) {

            throw new RegraDeReservaException(
                "A reserva está fora do horário de funcionamento."
            );
        }

        if (reserva.duracaoMinutos() > local.duracaoMaximaMinutos()) {

            throw new RegraDeReservaException(
                "A duração da reserva excede o limite permitido."
            );
        }

        for (Reserva existente : reservas) {

            if (reserva.getNumero() == existente.getNumero()) {
                throw new RegraDeReservaException(
                    "Já existe uma reserva com esse número."
                );
            }

            if (reserva.conflitaCom(existente)) {
                throw new ConflitoDeHorarioException(
                    "Esse horário já está reservado."
                );
            }
        }

        reservas.add(reserva);
    }

    // Retorna uma cópia da lista de reservas cadastradas.
    public ArrayList<Reserva> listarReservas() {
        return new ArrayList<>(reservas);
    }

    // Cancela uma reserva utilizando seu número de identificação.
    public void cancelarReserva(int numero)
            throws RegraDeReservaException {

        for (int i = 0; i < reservas.size(); i++) {

            if (reservas.get(i).getNumero() == numero) {
                reservas.remove(i);
                return;
            }
        }

        throw new RegraDeReservaException(
            "Reserva não encontrada."
        );
    }

    // Retorna todas as reservas vinculadas a um local.
    public ArrayList<Reserva> consultarAgenda(String codigoLocal) {

        LocalDeEvento local = buscarLocal(codigoLocal);

        if (local == null) {
            throw new IllegalArgumentException(
                "Local não encontrado."
            );
        }

        ArrayList<Reserva> agenda = new ArrayList<>();

        for (Reserva reserva : reservas) {

            if (reserva.getLocal().getCodigo().equals(codigoLocal)) {
                agenda.add(reserva);
            }
        }

        return agenda;
    }

    // Soma a duração de todas as reservas e converte para horas.
    public double calcularTotalHorasReservadas() {

        double totalMinutos = 0;

        for (Reserva reserva : reservas) {
            totalMinutos += reserva.duracaoMinutos();
        }

        return totalMinutos / 60.0;
    }

    // Conta quantos solicitantes diferentes realizaram reservas.
    public int quantidadeSolicitantesDiferentes() {

        HashSet<String> solicitantes = new HashSet<>();

        for (Reserva reserva : reservas) {
            solicitantes.add(reserva.getSolicitante());
        }

        return solicitantes.size();
    }
}
