package br.edu.ifpe.reservas.app;

import br.edu.ifpe.reservas.modelo.*;
import br.edu.ifpe.reservas.servico.*;
import br.edu.ifpe.reservas.excecao.*;

public class TesteGerenciador {

    public static void main(String[] args) throws Exception {

        GerenciadorReservas gerenciador = new GerenciadorReservas();

        // Criando os locais
        LocalDeEvento patio = new PatioCoberto(
            "PAT01", "Pátio Principal", 150
        );

        LocalDeEvento anfiteatro = new Anfiteatro(
            "ANF01", "Anfiteatro Central", 300
        );

        // TESTE 1 - Cadastro de locais
        gerenciador.cadastrarLocal(patio);
        gerenciador.cadastrarLocal(anfiteatro);

        System.out.println("TESTE 1 - Cadastro de locais: "
            + (gerenciador.buscarLocal("PAT01") != null
            && gerenciador.buscarLocal("ANF01") != null));

        // Criando reservas
        Reserva reserva1 = new Reserva(
            1, patio, "Ana Souza",
            "15/12/2026", 14 * 60, 16 * 60,
            "Apresentação"
        );

        Reserva reserva2 = new Reserva(
            2, patio, "Ana Souza",
            "15/12/2026", 16 * 60, 17 * 60,
            "Reunião"
        );

        Reserva reserva3 = new Reserva(
            3, patio, "Bruno Lima",
            "16/12/2026", 10 * 60, 11 * 60 + 30,
            "Palestra"
        );

        Reserva reserva4 = new Reserva(
            4, anfiteatro, "Camila Santos",
            "18/12/2026", 8 * 60, 9 * 60,
            "Seminário"
        );

        // TESTE 2 - Realização de reservas
        gerenciador.reservar(reserva1);
        gerenciador.reservar(reserva2);
        gerenciador.reservar(reserva3);
        gerenciador.reservar(reserva4);

        System.out.println("TESTE 2 - Reservas realizadas: OK");

        // TESTE 3 - Detecção de conflito
        Reserva reservaConflitante = new Reserva(
            5, patio, "Carlos Lima",
            "15/12/2026", 15 * 60, 16 * 60,
            "Encontro"
        );

        try {
            gerenciador.reservar(reservaConflitante);
            System.out.println("TESTE 3 - Conflito: FALHOU");

        } catch (ConflitoDeHorarioException e) {
            System.out.println("TESTE 3 - Conflito: OK");
        }

        // TESTE 4 - Duração máxima
        Reserva reservaLonga = new Reserva(
            6, patio, "Carlos Lima",
            "17/12/2026", 7 * 60, 14 * 60,
            "Evento longo"
        );

        try {
            gerenciador.reservar(reservaLonga);
            System.out.println("TESTE 4 - Duração máxima: FALHOU");

        } catch (RegraDeReservaException e) {
            System.out.println("TESTE 4 - Duração máxima: OK");
        }

        // TESTE 5 - Horário de funcionamento
        Reserva reservaForaHorario = new Reserva(
            7, patio, "Carlos Lima",
            "19/12/2026", 6 * 60, 7 * 60,
            "Evento antecipado"
        );

        try {
            gerenciador.reservar(reservaForaHorario);
            System.out.println("TESTE 5 - Horário de funcionamento: FALHOU");

        } catch (RegraDeReservaException e) {
            System.out.println("TESTE 5 - Horário de funcionamento: OK");
        }

        // TESTE 6 - Número de reserva duplicado
        Reserva reservaDuplicada = new Reserva(
            1, patio, "Carlos Lima",
            "20/12/2026", 8 * 60, 9 * 60,
            "Outro evento"
        );

        try {
            gerenciador.reservar(reservaDuplicada);
            System.out.println("TESTE 6 - Número duplicado: FALHOU");

        } catch (RegraDeReservaException e) {
            System.out.println("TESTE 6 - Número duplicado: OK");
        }

        // TESTE 7 - Consulta de agenda
        System.out.println(
            "TESTE 7 - Agenda do pátio: "
            + gerenciador.consultarAgenda("PAT01").size()
            + " reservas"
        );

        // TESTE 8 - Total de horas
        System.out.println(
            "TESTE 8 - Total de horas: "
            + gerenciador.calcularTotalHorasReservadas()
        );

        // TESTE 9 - Solicitantes diferentes
        System.out.println(
            "TESTE 9 - Solicitantes diferentes: "
            + gerenciador.quantidadeSolicitantesDiferentes()
        );

        // TESTE 10 - Cancelamento
        gerenciador.cancelarReserva(2);

        System.out.println(
            "TESTE 10 - Cancelamento: "
            + (gerenciador.consultarAgenda("PAT01").size() == 2)
        );

        // TESTE 11 - Atualização do total de horas
        System.out.println(
            "TESTE 11 - Horas após cancelamento: "
            + gerenciador.calcularTotalHorasReservadas()
        );
    }
}
