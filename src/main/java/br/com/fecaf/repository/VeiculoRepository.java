package br.com.fecaf.repository;

import br.com.fecaf.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface VeiculoRepository extends JpaRepository<Veiculo, Integer> {

    List<Veiculo> findByMarca(String marca);
    List<Veiculo> findByModelo(String modelo);
    List<Veiculo> findByAno(int ano);
    List<Veiculo> findByStatus(String status);
    List<Veiculo> findByPrecoBetween(double min, double max);
}
