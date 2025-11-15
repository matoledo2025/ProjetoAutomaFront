package br.com.fecaf.controller;

import br.com.fecaf.model.Veiculo;
import br.com.fecaf.services.VeiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/veiculos")
@CrossOrigin(origins = "http://127.0.0.1:5500") // Libera o CORS para seu front-end local
public class VeiculoController {

    @Autowired
    private VeiculoService service;

    // 🔹 Listar todos
    @GetMapping("/listar")
    public ResponseEntity<List<Veiculo>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    // 🔹 Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Veiculo> buscarPorId(@PathVariable int id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🔹 Cadastrar
    @PostMapping("/cadastrar")
    public ResponseEntity<Veiculo> cadastrar(@RequestBody Veiculo veiculo) {
        return ResponseEntity.ok(service.cadastrar(veiculo));
    }

    // 🔹 Atualizar
    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Veiculo> atualizar(@PathVariable int id, @RequestBody Veiculo novosDados) {
        Veiculo atualizado = service.atualizar(id, novosDados);
        if (atualizado != null) {
            return ResponseEntity.ok(atualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // 🔹 Deletar
    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(@PathVariable int id) {
        return service.deletar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    // 🔹 Filtros
    @GetMapping("/marca/{marca}")
    public ResponseEntity<List<Veiculo>> buscarPorMarca(@PathVariable String marca) {
        return ResponseEntity.ok(service.buscarPorMarca(marca));
    }

    @GetMapping("/modelo/{modelo}")
    public ResponseEntity<List<Veiculo>> buscarPorModelo(@PathVariable String modelo) {
        return ResponseEntity.ok(service.buscarPorModelo(modelo));
    }

    @GetMapping("/ano/{ano}")
    public ResponseEntity<List<Veiculo>> buscarPorAno(@PathVariable int ano) {
        return ResponseEntity.ok(service.buscarPorAno(ano));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Veiculo>> buscarPorStatus(@PathVariable String status) {
        return ResponseEntity.ok(service.buscarPorStatus(status));
    }

    @GetMapping("/preco")
    public ResponseEntity<List<Veiculo>> buscarPorFaixaDePreco(@RequestParam double min, @RequestParam double max) {
        return ResponseEntity.ok(service.buscarPorFaixaDePreco(min, max));
    }
}

