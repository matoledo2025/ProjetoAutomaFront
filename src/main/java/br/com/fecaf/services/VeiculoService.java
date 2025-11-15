package br.com.fecaf.services;
import br.com.fecaf.model.Veiculo;
import br.com.fecaf.repository.VeiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VeiculoService {

    @Autowired
    private VeiculoRepository repository;

    public List<Veiculo> listarTodos() {
        return repository.findAll();
    }

    public Optional<Veiculo> buscarPorId(int id) {
        return repository.findById(id);
    }

    public Veiculo cadastrar(Veiculo veiculo) {
        return repository.save(veiculo);
    }

    public Veiculo atualizar(int id, Veiculo novosDados) {
        Optional<Veiculo> veiculoExistente = repository.findById(id);

        if (veiculoExistente.isPresent()) {
            Veiculo v = veiculoExistente.get();
            v.setModelo(novosDados.getModelo());
            v.setMarca(novosDados.getMarca());
            v.setAno(novosDados.getAno());
            v.setCor(novosDados.getCor());
            v.setPreco(novosDados.getPreco());
            v.setQuilometragem(novosDados.getQuilometragem());
            v.setStatus(novosDados.getStatus());
            v.setFoto(novosDados.getFoto());
            return repository.save(v);
        } else {
            return null;
        }
    }

    public boolean deletar(int id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
    // Filtros personalizados
    public List<Veiculo> buscarPorMarca(String marca) {
        return repository.findByMarca(marca);
    }

    public List<Veiculo> buscarPorModelo(String modelo) {
        return repository.findByModelo(modelo);
    }

    public List<Veiculo> buscarPorAno(int ano) {
        return repository.findByAno(ano);
    }

    public List<Veiculo> buscarPorStatus(String status) {
        return repository.findByStatus(status);
    }

    public List<Veiculo> buscarPorFaixaDePreco(double min, double max) {
        return repository.findByPrecoBetween(min, max);
    }
}



