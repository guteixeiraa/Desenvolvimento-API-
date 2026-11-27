package br.com.concessionaria.carros.service;

import br.com.concessionaria.carros.dto.CarroRequest;
import br.com.concessionaria.carros.exception.CarroNaoEncontradoException;
import br.com.concessionaria.carros.model.Carro;
import br.com.concessionaria.carros.repository.CarroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Regras de negócio do cadastro de veículos.
 */
@Service
public class CarroService {

    private final CarroRepository carroRepository;

    public CarroService(CarroRepository carroRepository) {
        this.carroRepository = carroRepository;
    }

    @Transactional
    public Carro cadastrar(CarroRequest dados) {
        Carro carro = new Carro();
        copiarDados(dados, carro);
        return carroRepository.save(carro);
    }

    @Transactional(readOnly = true)
    public List<Carro> listarTodos() {
        return carroRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Carro buscarPorId(Long id) {
        return carroRepository.findById(id)
                .orElseThrow(() -> new CarroNaoEncontradoException(id));
    }

    @Transactional
    public Carro atualizar(Long id, CarroRequest dados) {
        Carro carro = buscarPorId(id);
        copiarDados(dados, carro);
        return carroRepository.save(carro);
    }

    @Transactional
    public void excluir(Long id) {
        if (!carroRepository.existsById(id)) {
            throw new CarroNaoEncontradoException(id);
        }
        carroRepository.deleteById(id);
    }

    private void copiarDados(CarroRequest dados, Carro carro) {
        carro.setMarca(dados.marca());
        carro.setModelo(dados.modelo());
        carro.setAnoFabricacao(dados.anoFabricacao());
        carro.setAnoModelo(dados.anoModelo());
        carro.setMotorizacao(dados.motorizacao());
    }
}
