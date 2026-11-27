package br.com.concessionaria.carros.exception;

/**
 * Lançada quando nenhum veículo é encontrado para o ID informado.
 */
public class CarroNaoEncontradoException extends RuntimeException {

    public CarroNaoEncontradoException(Long id) {
        super("Carro com ID " + id + " não encontrado");
    }
}
