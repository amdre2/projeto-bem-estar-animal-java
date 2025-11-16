package model;

public class Animal {

    private int id;
    private String nome;
    private String especie;
    private String raca;
    private int idade;
    private StatusAnimal status;

    private static int proximoId = 1;

    public Animal(String nome, String especie, String raca, int idade) {
        this.id = proximoId++;
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.idade = idade;
        this.status = StatusAnimal.DISPONIVEL;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecie() {
        return especie;
    }

    public String getRaca() {
        return raca;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public StatusAnimal getStatus() {
        return status;
    }

    public void setStatus(StatusAnimal status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Animal [ID=" + id + ", Nome=" + nome + ", Especie=" + especie +
                ", Raca=" + raca + ", Idade=" + idade + ", Status=" + status + "]";
    }
}