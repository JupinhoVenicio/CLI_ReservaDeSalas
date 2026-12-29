package classes;

public class Sala {

    private final Integer id;

    private String nome;
    private int capacidade;
    private boolean temProjetor;

    @Override
    public String toString() {
        return String.format("Sala: %s%n\tCapacidade: %s%n\tTem projetor: %s",
                nome,
                capacidade,
                getProjetor());
    }

    public Sala(Integer id, String nome, int capacidade, boolean temProjetor) {

        validarNome(nome);
        validarCapacidade(capacidade);
        this.nome = nome;
        this.id = id;
        this.capacidade = capacidade;
        this.temProjetor = temProjetor;
    }

    public Sala(String nome, int capacidade, boolean temProjetor) {

        this(null, nome, capacidade, temProjetor);
    }

    public void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("\nEntrada Inválida: Campo de nome vazio.");
        }
    }

    public void setNome(String nome) {
        validarNome(nome);
        this.nome = nome;
    }

    public void validarCapacidade(int capacidade) {
        if (capacidade <= 0) {
            throw new IllegalArgumentException("\nEntrada Inválida: Salá não pode abrigar menos de 1 pessoa.");
        }
    }

    public void setCapacidade(int capacidade) {
        validarCapacidade(capacidade);
        this.capacidade = capacidade;
    }

    public void setProjetor(boolean temProjetor) {
        this.temProjetor = temProjetor;
    }

    public Integer getId(){
        return id;
    }
    public String getNome() {
        return nome;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public boolean temProjetor() {
        return temProjetor;
    }

    public String getProjetor() {

        String projetor = "";

        if (temProjetor == true) {
            projetor = "Sim";

        } else if (temProjetor == false) {
            projetor = "Não";

        }
        return projetor;

    }

}
