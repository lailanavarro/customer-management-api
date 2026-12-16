package one.digitalinnovation.gof.service.impl;

import one.digitalinnovation.gof.model.Cliente;
import one.digitalinnovation.gof.model.ClienteRepository;
import one.digitalinnovation.gof.model.Endereco;
import one.digitalinnovation.gof.model.EnderecoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private EnderecoRepository enderecoRepository;

    @Autowired
    private ViaCepService viaCepService;

    // Strategy: Implementar os metodos definidos na interface.
    // Facade: Abstrair integracoes com subsistemas, promovendo uma interface simples.

    @Override
    public Iterable<Cliente> findAll(){
        return clienteRepository.findAll();
    }

    @Override
    public Cliente findById(Long id){
        return clienteRepository.findById(id).orElse(null);
    }

    @Override
    public Cliente findByCpf(String cpf){
        return clienteRepository.findByCpf(cpf).orElse(null);
    }

    @Override
    public void insert(Cliente cliente){
        salvarClienteComCep(cliente);
    }

    private void salvarClienteComCep(Cliente cliente) {
        // Verificar se o endereco do cliente ja existe via CEP
        String cep = cliente.getEndereco().getCep();
        Endereco endereco = enderecoRepository.findById(cep).orElseGet(() -> {
            // Caso nao exista, integrar com o ViaCEP e persistir o retorno.
            Endereco novoEndereco = viaCepService.consultarCep(cep);
            enderecoRepository.save(novoEndereco);
            return novoEndereco;
        });
        cliente.setEndereco(endereco);
        // Inserir cliente, vinculando o endereco (novo ou existente).
        clienteRepository.save(cliente);
    }

    @Override
    public void atualizar(Long id, Cliente cliente){
        // Buscar cliente por ID, caso exista.
        Optional<Cliente> clienteBd = clienteRepository.findById(id);
        if (clienteBd.isPresent()){
            cliente.setId(id);
            salvarClienteComCep(cliente);
        }
        else {
            System.out.println("Cliente inexistente");
        }
    }

    @Override
    public void delete(Long id){
        // Deletar cliente pelo id
        clienteRepository.deleteById(id);
    }
}
