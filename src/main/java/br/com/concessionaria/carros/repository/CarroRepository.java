package br.com.concessionaria.carros.repository;

import br.com.concessionaria.carros.model.Carro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositório de acesso aos dados da entidade Carro.
 * O JpaRepository já fornece save, findAll, findById, existsById, deleteById etc.
 */
@Repository
public interface CarroRepository extends JpaRepository<Carro, Long> {
}
