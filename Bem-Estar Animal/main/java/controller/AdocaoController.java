package controller;

import java.time.LocalDate;
import service.AdocaoService;
import service.AnimalService;
import service.AdotanteService;

public class AdocaoController {

    private AdocaoService adocaoService;

    public AdocaoController(AnimalService animalService, AdotanteService adotanteService) {
        this.adocaoService = new AdocaoService(animalService, adotanteService);
    }

    public void registrarAdocao(int idAnimal, int idAdotante, LocalDate data) {
        adocaoService.registrarAdocao(idAnimal, idAdotante, data);
    }

    public void listarTodasAdocoes() {
        adocaoService.listarAdocoes();
    }
}