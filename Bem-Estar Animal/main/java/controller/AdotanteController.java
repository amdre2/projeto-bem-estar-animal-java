package controller;

import java.util.List;
import model.Adotante;
import service.AdotanteService;

public class AdotanteController {

    private AdotanteService adotanteService = new AdotanteService();

    public void cadastrarAdotante(String nome, String telefone, String endereco) {
        Adotante novoAdotante = new Adotante(nome, telefone, endereco);
        adotanteService.cadastrarAdotante(novoAdotante);
    }

    public void listarTodosAdotantes() {
        List<Adotante> adotantes = adotanteService.listarAdotantes();
        if (adotantes.isEmpty()) {
            System.out.println("Nenhum adotante cadastrado.");
            return;
        }
        for (Adotante adotante : adotantes) {
            System.out.println(adotante.toString());
        }
    }

    public void atualizarAdotante(int id, String novoEndereco) {
        boolean sucesso = adotanteService.atualizarEnderecoAdotante(id, novoEndereco);
        if (sucesso) {
            System.out.println("Endereço do adotante atualizado.");
        } else {
            System.out.println("Adotante não encontrado.");
        }
    }

    public void removerAdotante(int id) {
        boolean sucesso = adotanteService.deletarAdotante(id);
        if (sucesso) {
            System.out.println("Adotante removido com sucesso.");
        } else {
            System.out.println("Adotante não encontrado.");
        }
    }

    public AdotanteService getService() {
        return this.adotanteService;
    }
}