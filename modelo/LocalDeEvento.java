// criando o pacote
package br.edu.ifpe.reservas.modelo;
// criacao de uma classe abstrata que vai representar os locais do evento
public abstract class LocalDeEvento implements Exportavel {
// atributos privados para proteger os dados
    private final String codigo;
    private final String nome;
    private final int capacidade;
//construtor (vai validar os dados)
    public LocalDeEvento(String codigo, String nome, int capacidade) {
//evita que objetos sejam registrados sem código
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("Código inválido.");
        }
//evita que objetos sejam registrados sem nome 
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome inválido.");
        }
//evita que objetos sejam registrados sem o atributo "capacidade" 
        if (capacidade <= 0) {
            throw new IllegalArgumentException("Capacidade deve ser maior que zero.");
        }

        this.codigo = codigo;
        this.nome = nome;
        this.capacidade = capacidade;
    }
// getter do código
    public String getCodigo() {
        return codigo;
    }
// getter do nome
    public String getNome() {
        return nome;
    }
// getter da capacidade
    public int getCapacidade() {
        return capacidade;
    }

    public abstract String tipo();

    public abstract int duracaoMaximaMinutos();

    public abstract int aberturaMinutos();

    public abstract int fechamentoMinutos();

}