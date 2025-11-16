package service;

import java.util.ArrayList;
import java.util.List;
import model.Animal;
import model.StatusAnimal;

public class AnimalService {

    private List<Animal> bancoDeDadosAnimais = new ArrayList<>();

    public void cadastrarAnimal(Animal animal) {
        bancoDeDadosAnimais.add(animal);
        System.out.println("Animal cadastrado: " + animal.getNome());
    }

    public List<Animal> listarAnimais() {
        return bancoDeDadosAnimais;
    }

    public Animal buscarAnimalPorId(int id) {
        for (Animal animal : bancoDeDadosAnimais) {
            if (animal.getId() == id) {
                return animal;
            }
        }
        return null;
    }

    public boolean atualizarAnimal(int id, String novoNome, int novaIdade) {
        Animal animal = buscarAnimalPorId(id);
        if (animal != null) {
            animal.setNome(novoNome);
            animal.setIdade(novaIdade);
            return true;
        }
        return false;
    }

    public boolean atualizarStatusAnimal(int id, StatusAnimal novoStatus) {
        Animal animal = buscarAnimalPorId(id);
        if (animal != null) {
            animal.setStatus(novoStatus);
            return true;
        }
        return false;
    }

    public boolean deletarAnimal(int id) {
        Animal animal = buscarAnimalPorId(id);
        if (animal != null) {
            bancoDeDadosAnimais.remove(animal);
            return true;
        }
        return false;
    }
}