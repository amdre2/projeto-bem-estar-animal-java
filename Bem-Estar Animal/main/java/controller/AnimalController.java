package controller;

import java.util.List;
import model.Animal;
import model.StatusAnimal;
import service.AnimalService;

public class AnimalController {

    private AnimalService animalService = new AnimalService();

    public void cadastrarAnimal(String nome, String especie, String raca, int idade) {
        Animal novoAnimal = new Animal(nome, especie, raca, idade);
        animalService.cadastrarAnimal(novoAnimal);
    }

    public void listarTodosAnimais() {
        List<Animal> animais = animalService.listarAnimais();
        if (animais.isEmpty()) {
            System.out.println("Nenhum animal cadastrado.");
            return;
        }
        for (Animal animal : animais) {
            System.out.println(animal.toString());
        }
    }

    public void atualizarAnimal(int id, String novoNome, int novaIdade) {
        boolean sucesso = animalService.atualizarAnimal(id, novoNome, novaIdade);
        if (sucesso) {
            System.out.println("Animal atualizado com sucesso.");
        } else {
            System.out.println("Animal não encontrado.");
        }
    }

    public void marcarComoAdotado(int id) {
        boolean sucesso = animalService.atualizarStatusAnimal(id, StatusAnimal.ADOTADO);
        if (sucesso) {
            System.out.println("Status do animal " + id + " atualizado para ADOTADO.");
        } else {
            System.out.println("Animal não encontrado.");
        }
    }

    public void removerAnimal(int id) {
        boolean sucesso = animalService.deletarAnimal(id);
        if (sucesso) {
            System.out.println("Animal removido com sucesso.");
        } else {
            System.out.println("Animal não encontrado.");
        }
    }

    public AnimalService getService() {
        return this.animalService;
    }
}