
package br.edu.ifpe.reservas.persistencia;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import br.edu.ifpe.reservas.modelo.LocalDeEvento;
import br.edu.ifpe.reservas.modelo.PatioCoberto;
import br.edu.ifpe.reservas.modelo.Anfiteatro;
import br.edu.ifpe.reservas.modelo.SalaDeExposicao;
import br.edu.ifpe.reservas.modelo.Reserva;
import br.edu.ifpe.reservas.excecao.ConflitoDeHorarioException;
import br.edu.ifpe.reservas.excecao.RegraDeReservaException;
import br.edu.ifpe.reservas.servico.GerenciadorReservas;

public class ArquivoCSV {

    private static final Path ARQUIVO_LOCAIS =
            Path.of("dados", "locais.csv");

    private static final Path ARQUIVO_RESERVAS =
            Path.of("dados", "reservas.csv");

    // Salva todos os locais cadastrados no arquivo CSV.
    public static void salvarLocais(List<LocalDeEvento> locais)
            throws IOException {

        Files.createDirectories(ARQUIVO_LOCAIS.getParent());

        List<String> linhas = new ArrayList<>();

        for (LocalDeEvento local : locais) {
            linhas.add(local.paraCsv());
        }

        Files.write(
                ARQUIVO_LOCAIS,
                linhas,
                StandardCharsets.UTF_8
        );
    }

    // Recupera os locais que foram salvos anteriormente.
    public static ArrayList<LocalDeEvento> carregarLocais()
            throws IOException {

        ArrayList<LocalDeEvento> locais = new ArrayList<>();

        // Se o arquivo ainda não existir, retorna uma lista vazia.
        if (!Files.exists(ARQUIVO_LOCAIS)) {
            return locais;
        }

        List<String> linhas = Files.readAllLines(
                ARQUIVO_LOCAIS,
                StandardCharsets.UTF_8
        );

        for (String linha : linhas) {

            if (linha.isBlank()) {
                continue;
            }

            String[] dados = linha.split(";", -1);

            if (dados.length != 4) {
                throw new IOException("Registro de local inválido: " + linha);
            }

            String codigo = dados[1];
            String nome = dados[2];
            int capacidade = Integer.parseInt(dados[3]);

            switch (dados[0]) {

                case "PatioCoberto":
                    locais.add(
                            new PatioCoberto(codigo, nome, capacidade)
                    );
                    break;

                case "Anfiteatro":
                    locais.add(
                            new Anfiteatro(codigo, nome, capacidade)
                    );
                    break;

                case "SalaDeExposicao":
                    locais.add(
                            new SalaDeExposicao(codigo, nome, capacidade)
                    );
                    break;

                default:
                    throw new IOException(
                            "Tipo de local desconhecido: " + dados[0]
                    );
            }
        }

        return locais;
    }


    // Salva todas as reservas cadastradas no arquivo CSV.
    public static void salvarReservas(List<Reserva> reservas)
            throws IOException {

        Files.createDirectories(ARQUIVO_RESERVAS.getParent());

        List<String> linhas = new ArrayList<>();

        for (Reserva reserva : reservas) {
            linhas.add(reserva.paraCsv());
        }

        Files.write(
                ARQUIVO_RESERVAS,
                linhas,
                StandardCharsets.UTF_8
        );
    }

    // Recupera as reservas e as valida pelo gerenciador.
    public static void carregarReservas(GerenciadorReservas gerenciador)
            throws IOException {

        if (!Files.exists(ARQUIVO_RESERVAS)) {
            return;
        }

        List<String> linhas = Files.readAllLines(
                ARQUIVO_RESERVAS,
                StandardCharsets.UTF_8
        );

        for (String linha : linhas) {

            if (linha.isBlank()) {
                continue;
            }

            String[] dados = linha.split(";", -1);

            if (dados.length != 7) {
                throw new IOException(
                        "Registro de reserva inválido: " + linha
                );
            }

            try {
                int numero = Integer.parseInt(dados[0]);
                LocalDeEvento local = gerenciador.buscarLocal(dados[1]);

                if (local == null) {
                    throw new IOException(
                            "Local não encontrado para a reserva " + numero
                    );
                }

                int inicio = converterHorario(dados[4]);
                int fim = converterHorario(dados[5]);

                Reserva reserva = Reserva.restaurar(
                        numero,
                        local,
                        dados[2],
                        dados[3],
                        inicio,
                        fim,
                        dados[6]
                );

                gerenciador.reservar(reserva);

            } catch (IllegalArgumentException e) {
                throw new IOException(
                        "Dados inválidos na reserva: " + linha, e
                );
            } catch (ConflitoDeHorarioException | RegraDeReservaException e) {
                throw new IOException(
                        "Não foi possível recuperar a reserva: "
                                + e.getMessage(), e
                );
            }
        }
    }

    // Converte um horário no formato HH:mm para minutos.
    private static int converterHorario(String horario) {
        String[] partes = horario.split(":", -1);

        if (partes.length != 2) {
            throw new IllegalArgumentException("Horário inválido: " + horario);
        }

        int horas = Integer.parseInt(partes[0]);
        int minutos = Integer.parseInt(partes[1]);

        if (horas < 0 || horas > 23 || minutos < 0 || minutos > 59) {
            throw new IllegalArgumentException("Horário inválido: " + horario);
        }

        return horas * 60 + minutos;
    }
}
