package service;

import java.util.ArrayList;
import java.util.List;
import model.Adotante;

public class AdotanteService {

    private List<Adotante> bancoDeDadosAdotantes = new ArrayList<>();

    public void cadastrarAdotante(Adotante adotante) {
        bancoDeDadosAdotantes.add(adotante);
        System.out.println("Adotante cadastrado: " + adotante.getNome());
    }

    public List<Adotante> listarAdotantes() {
        return bancoDeDadosAdotantes;
    }

    public Adotante buscarAdotantePorId(int id) {
        for (Adotante adotante : bancoDeDadosAdotantes) {
            if (adotante.getIdAdotante() == id) {
                return adotante;
            }
        }
        return null;
    }

    public boolean atualizarEnderecoAdotante(int id, String novoEndereco) {
        Adotante adotante = buscarAdotantePorId(id);
        if (adotante != null) {
            adotante.setEndereco(novoEndereco);
            return true;
        }
        return false;
    }

    public boolean deletarAdotante(int id) {
        Adotante adotante = buscarAdotantePorId(id);
        if (adotante != null) {
            bancoDeDadosAdotantes.remove(adotante);
            return true;
        }
        return false;
    }
}