package br.com.concessionaria.carros.controller;

import br.com.concessionaria.carros.dto.CarroRequest;
import br.com.concessionaria.carros.model.Carro;
import br.com.concessionaria.carros.service.CarroService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

/**
 * Endpoints REST do cadastro de veículos.
 */
@RestController
@RequestMapping("/carros")
public class CarroController {

    private final CarroService carroService;

    public CarroController(CarroService carroService) {
        this.carroService = carroService;
    }

    /** POST /carros — cadastra um novo veículo (201 Created). */
    @PostMapping
    public ResponseEntity<Carro> cadastrar(@RequestBody @Valid CarroRequest dados) {
        Carro carro = carroService.cadastrar(dados);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(carro.getId())
                .toUri();
        return ResponseEntity.created(location).body(carro);
    }

    /** GET /carros — lista todos os veículos (200 OK). */
    @GetMapping
    public ResponseEntity<List<Carro>> listar() {
        return ResponseEntity.ok(carroService.listarTodos());
    }

    /** GET /carros/{id} — consulta um veículo pelo ID (200 OK ou 404). */
    @GetMapping("/{id}")
    public ResponseEntity<Carro> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(carroService.buscarPorId(id));
    }

    /** PUT /carros/{id} — atualiza os dados de um veículo (200 OK ou 404). */
    @PutMapping("/{id}")
    public ResponseEntity<Carro> atualizar(@PathVariable Long id, @RequestBody @Valid CarroRequest dados) {
        return ResponseEntity.ok(carroService.atualizar(id, dados));
    }

    /** DELETE /carros/{id} — exclui um veículo (204 No Content ou 404). */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        carroService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
