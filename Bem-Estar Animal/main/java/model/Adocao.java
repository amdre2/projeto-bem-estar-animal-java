package model;

import java.time.LocalDate;
import model.Animal;
import model.Adotante;
import model.StatusAnimal;

public class Adocao {

    private int idAdocao;
    private Animal animal;
    private Adotante adotante;
    private LocalDate dataAdocao;
    private static int proximoId = 1;

    public Adocao(Animal animal, Adotante adotante, LocalDate dataAdocao) {
        this.idAdocao = proximoId++;
        this.animal = animal;
        this.adotante = adotante;
        this.dataAdocao = dataAdocao;

        this.animal.setStatus(StatusAnimal.ADOTADO);
    }

    public int getIdAdocao() {
        return idAdocao;
    }

    public Animal getAnimal() {
        return animal;
    }

    public Adotante getAdotante() {
        return adotante;
    }

    public LocalDate getDataAdocao() {
        return dataAdocao;
    }

    @Override
    public String toString() {
        return "Adocao [ID=" + idAdocao + ", Data=" + dataAdocao +
                "\n  Animal: " + animal.getNome() + " (ID: " + animal.getId() + ")" +
                "\n  Adotante: " + adotante.getNome() + " (ID: " + adotante.getIdAdotante() + ")" +
                "\n]";
    }
}