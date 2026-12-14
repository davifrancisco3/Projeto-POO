
package br.edu.ifpe.reservas.app;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

import br.edu.ifpe.reservas.modelo.*;
import br.edu.ifpe.reservas.servico.*;
import br.edu.ifpe.reservas.excecao.*;
import br.edu.ifpe.reservas.persistencia.ArquivoCSV;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        GerenciadorReservas gerenciador = new GerenciadorReservas();

        // Carrega os locais salvos anteriormente.
        try {
            for (LocalDeEvento local : ArquivoCSV.carregarLocais()) {
                gerenciador.cadastrarLocal(local);
            }

            System.out.println("Locais carregados com sucesso!");

            ArquivoCSV.carregarReservas(gerenciador);
            System.out.println("Reservas carregadas com sucesso!");

        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Erro ao carregar dados: " + e.getMessage());
        }

        boolean executando = true;

        // Mantém o menu funcionando até o usuário escolher sair.
        while (executando) {

            System.out.println("\n===== SISTEMA DE RESERVAS =====");
            System.out.println("1 - Cadastrar local");
            System.out.println("2 - Listar locais");
            System.out.println("3 - Realizar reserva");
            System.out.println("4 - Cancelar reserva");
            System.out.println("5 - Consultar agenda");
            System.out.println("6 - Total de horas reservadas");
            System.out.println("7 - Solicitantes diferentes");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            String opcao = scanner.nextLine();

            switch (opcao) {

                case "1":
                    cadastrarLocal(scanner, gerenciador);
                    break;

                case "2":
                    listarLocais(gerenciador);
                    break;

                case "3":
                    realizarReserva(scanner, gerenciador);
                    break;

                case "4":
                    cancelarReserva(scanner, gerenciador);
                    break;

                case "5":
                    consultarAgenda(scanner, gerenciador);
                    break;

                case "6":
                    System.out.printf(
                        "Total de horas reservadas: %.2f horas%n",
                        gerenciador.calcularTotalHorasReservadas()
                    );
                    break;

                case "7":
                    System.out.println(
                        "Solicitantes diferentes: "
                        + gerenciador.quantidadeSolicitantesDiferentes()
                    );
                    break;

                case "0":
                    try {
                        ArquivoCSV.salvarLocais(gerenciador.listarLocais());
                        ArquivoCSV.salvarReservas(gerenciador.listarReservas());
                        System.out.println("Locais e reservas salvos com sucesso!");

                    } catch (IOException e) {
                        System.out.println(
                            "Erro ao salvar dados: " + e.getMessage()
                        );
                    }

                    executando = false;
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }

        scanner.close();
    }

    // Cadastra um novo local de acordo com o tipo escolhido.
    private static void cadastrarLocal(
            Scanner scanner,
            GerenciadorReservas gerenciador) {

        System.out.println("\n===== CADASTRAR LOCAL =====");

        try {

            System.out.print("Código: ");
            String codigo = scanner.nextLine();

            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            int capacidade = lerInteiro(scanner, "Capacidade: ");

            System.out.println("\nTipo de local:");
            System.out.println("1 - Pátio Coberto");
            System.out.println("2 - Anfiteatro");
            System.out.println("3 - Sala de Exposição");

            System.out.print("Escolha: ");
            String tipo = scanner.nextLine();

            LocalDeEvento local;

            switch (tipo) {

                case "1":
                    local = new PatioCoberto(
                        codigo, nome, capacidade
                    );
                    break;

                case "2":
                    local = new Anfiteatro(
                        codigo, nome, capacidade
                    );
                    break;

                case "3":
                    local = new SalaDeExposicao(
                        codigo, nome, capacidade
                    );
                    break;

                default:
                    System.out.println("Tipo inválido.");
                    return;
            }

            gerenciador.cadastrarLocal(local);

            System.out.println("Local cadastrado com sucesso!");

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    // Exibe todos os locais cadastrados.
    private static void listarLocais(
            GerenciadorReservas gerenciador) {

        System.out.println("\n===== LOCAIS CADASTRADOS =====");

        ArrayList<LocalDeEvento> locais = gerenciador.listarLocais();

        if (locais.isEmpty()) {
            System.out.println("Nenhum local cadastrado.");
            return;
        }

        for (LocalDeEvento local : locais) {

            System.out.println("\nCódigo: " + local.getCodigo());
            System.out.println("Nome: " + local.getNome());
            System.out.println("Tipo: " + local.tipo());
            System.out.println("Capacidade: " + local.getCapacidade());
        }
    }

    // Registra uma reserva após receber os dados do solicitante.
    private static void realizarReserva(
            Scanner scanner,
            GerenciadorReservas gerenciador) {

        System.out.println("\n===== REALIZAR RESERVA =====");

        if (gerenciador.listarLocais().isEmpty()) {
            System.out.println("Cadastre um local primeiro.");
            return;
        }

        listarLocais(gerenciador);

        System.out.print("\nCódigo do local: ");
        String codigo = scanner.nextLine();

        LocalDeEvento local;

        try {
            local = gerenciador.buscarLocal(codigo);

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
            return;
        }

        if (local == null) {
            System.out.println("Local não encontrado.");
            return;
        }

        int numero = lerInteiro(scanner, "Número da reserva: ");

        System.out.print("Nome do solicitante: ");
        String solicitante = scanner.nextLine();

        System.out.print("Data (DD/MM/AAAA): ");
        String data = scanner.nextLine();

        int inicio = lerHorario(scanner, "Horário de início (HH:mm): ");
        int fim = lerHorario(scanner, "Horário de término (HH:mm): ");

        System.out.print("Finalidade: ");
        String finalidade = scanner.nextLine();

        try {

            Reserva reserva = new Reserva(
                numero,
                local,
                solicitante,
                data,
                inicio,
                fim,
                finalidade
            );

            gerenciador.reservar(reserva);

            // Salva os dados imediatamente após uma reserva bem-sucedida.
            ArquivoCSV.salvarLocais(gerenciador.listarLocais());
            ArquivoCSV.salvarReservas(gerenciador.listarReservas());

            System.out.println("Reserva realizada com sucesso!");
            System.out.println("Dados salvos nos arquivos CSV.");

        } catch (ConflitoDeHorarioException |
                 RegraDeReservaException |
                 IllegalArgumentException e) {

            System.out.println("Erro: " + e.getMessage());

        } catch (IOException e) {
            System.out.println("Reserva realizada, mas houve erro ao salvar: "
                    + e.getMessage());
        }
    }

    // Cancela uma reserva através do seu número.
    private static void cancelarReserva(
            Scanner scanner,
            GerenciadorReservas gerenciador) {

        System.out.println("\n===== CANCELAR RESERVA =====");

        int numero = lerInteiro(scanner, "Número da reserva: ");

        try {

            gerenciador.cancelarReserva(numero);

            System.out.println("Reserva cancelada com sucesso!");

        } catch (RegraDeReservaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    // Mostra as reservas vinculadas a um determinado local.
    private static void consultarAgenda(
            Scanner scanner,
            GerenciadorReservas gerenciador) {

        System.out.println("\n===== CONSULTAR AGENDA =====");

        listarLocais(gerenciador);

        System.out.print("\nCódigo do local: ");
        String codigo = scanner.nextLine();

        try {

            ArrayList<Reserva> agenda =
                gerenciador.consultarAgenda(codigo);

            if (agenda.isEmpty()) {
                System.out.println(
                    "Não existem reservas para esse local."
                );
                return;
            }

            for (Reserva reserva : agenda) {

                System.out.println("\nNúmero: " + reserva.getNumero());
                System.out.println(
                    "Solicitante: " + reserva.getSolicitante()
                );
                System.out.println("Data: " + reserva.getData());

                System.out.println(
                    "Início: " + formatarHorario(
                        reserva.getInicioMinutos()
                    )
                );

                System.out.println(
                    "Término: " + formatarHorario(
                        reserva.getFimMinutos()
                    )
                );

                System.out.println(
                    "Finalidade: " + reserva.getFinalidade()
                );
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    // Lê um número inteiro e solicita novamente caso seja inválido.
    private static int lerInteiro(
            Scanner scanner,
            String mensagem) {

        while (true) {

            System.out.print(mensagem);

            try {
                return Integer.parseInt(scanner.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    // Converte um horário HH:mm para minutos desde a meia-noite.
    private static int lerHorario(
            Scanner scanner,
            String mensagem) {

        while (true) {

            System.out.print(mensagem);

            String horario = scanner.nextLine().trim();
            String[] partes = horario.split(":");

            if (partes.length != 2) {
                System.out.println("Formato inválido. Use HH:mm.");
                continue;
            }

            try {

                int horas = Integer.parseInt(partes[0]);
                int minutos = Integer.parseInt(partes[1]);

                if (horas < 0 || horas > 23
                        || minutos < 0 || minutos > 59) {

                    System.out.println("Horário inválido.");
                    continue;
                }

                return horas * 60 + minutos;

            } catch (NumberFormatException e) {
                System.out.println("Horário inválido.");
            }
        }
    }

    // Transforma minutos em um horário no formato HH:mm.
    private static String formatarHorario(int minutos) {

        return String.format(
            "%02d:%02d",
            minutos / 60,
            minutos % 60
        );
    }
}
