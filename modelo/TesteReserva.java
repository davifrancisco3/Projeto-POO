package br.edu.ifpe.reservas.app;

import br.edu.ifpe.reservas.modelo.*;

// Classe temporária para testar as reservas
public class TesteReserva {

    public static void main(String[] args) {

        // Criando um local para os testes
        LocalDeEvento patio = new PatioCoberto(
                "PAT01", "Pátio Principal", 150
        );

        // Primeira reserva: das 14:00 às 16:00
        Reserva reserva1 = new Reserva(
                1, patio, "Ana Souza",
                "15/12/2026", 14 * 60, 16 * 60,
                "Apresentação"
        );

        // Segunda reserva: horários sobrepostos
        Reserva reserva2 = new Reserva(
                2, patio, "Carlos Lima",
                "15/12/2026", 15 * 60, 17 * 60,
                "Reunião"
        );

        // Terceira reserva: começa quando a primeira termina
        Reserva reserva3 = new Reserva(
                3, patio, "Maria Santos",
                "15/12/2026", 16 * 60, 18 * 60,
                "Palestra"
        );

        // Quarta reserva: mesmo horário, mas em outro dia
        Reserva reserva4 = new Reserva(
                4, patio, "João Silva",
                "16/12/2026", 15 * 60, 17 * 60,
                "Exposição"
        );

        // Realizando os testes
        System.out.println("TESTE 1 - Horários sobrepostos:");
        System.out.println(reserva1.conflitaCom(reserva2));

        System.out.println("\nTESTE 2 - Horários encostando:");
        System.out.println(reserva1.conflitaCom(reserva3));

        System.out.println("\nTESTE 3 - Dias diferentes:");
        System.out.println(reserva1.conflitaCom(reserva4));
    }
}