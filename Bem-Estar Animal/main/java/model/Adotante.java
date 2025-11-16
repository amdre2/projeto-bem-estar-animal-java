package model;

import model.Pessoa;

public class Adotante extends Pessoa {

    private int idAdotante;
    private String endereco;
    private static int proximoId = 1;

    public Adotante(String nome, String telefone, String endereco) {
        super(nome, telefone);
        this.endereco = endereco;
        this.idAdotante = proximoId++;
    }

    public int getIdAdotante() {
        return idAdotante;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    @Override
    public String toString() {
        return "Adotante [ID=" + idAdotante + ", " + super.toString() +
                ", Endereco=" + endereco + "]";
    }
}