package one.digitalinnovation.gof.service.impl;

import one.digitalinnovation.gof.model.Cliente;

public interface ClienteService {

    Iterable<Cliente> findAll();

    Cliente findById(Long id);

    Cliente findByCpf(String cpf);

    void insert(Cliente cliente);

    void atualizar(Long id, Cliente cliente);

    void delete(Long id);
}
