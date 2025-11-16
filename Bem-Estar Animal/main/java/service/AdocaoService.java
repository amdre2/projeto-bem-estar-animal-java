package service;

import java.util.ArrayList;
import java.util.List;
import model.Adocao;
import model.Animal;
import model.Adotante;
import model.StatusAnimal;
import java.time.LocalDate;

public class AdocaoService {

    private List<Adocao> bancoDeDadosAdocoes = new ArrayList<>();

    private AnimalService animalService;
    private AdotanteService adotanteService;

    public AdocaoService(AnimalService animalService, AdotanteService adotanteService) {
        this.animalService = animalService;
        this.adotanteService = adotanteService;
    }

    public boolean registrarAdocao(int idAnimal, int idAdotante, LocalDate data) {
        Animal animal = animalService.buscarAnimalPorId(idAnimal);
        Adotante adotante = adotanteService.buscarAdotantePorId(idAdotante);

        if (animal == null) {
            System.out.println("Erro: Animal não encontrado.");
            return false;
        }
        if (adotante == null) {
            System.out.println("Erro: Adotante não encontrado.");
            return false;
        }
        if (animal.getStatus() != StatusAnimal.DISPONIVEL) {
            System.out.println("Erro: Animal não está disponível para adoção.");
            return false;
        }

        Adocao novaAdocao = new Adocao(animal, adotante, data);
        bancoDeDadosAdocoes.add(novaAdocao);
        System.out.println("Adoção registrada com sucesso!");
        return true;
    }

    public void listarAdocoes() {
        if (bancoDeDadosAdocoes.isEmpty()) {
            System.out.println("Nenhuma adoção registrada.");
            return;
        }
        for (Adocao adocao : bancoDeDadosAdocoes) {
            System.out.println(adocao.toString());
        }
    }
}