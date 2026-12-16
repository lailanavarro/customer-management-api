package one.digitalinnovation.gof.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import one.digitalinnovation.gof.model.Cliente;
import one.digitalinnovation.gof.service.impl.ClienteService;
import org.hibernate.validator.constraints.br.CPF;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/clientes")
public class ClienteRestController {

    @Autowired
    private ClienteService clienteService;

    @Operation(summary = "Buscar todos os clientes")
    @GetMapping
    public ResponseEntity<Iterable<Cliente>> buscarTodos() {
        return ResponseEntity.ok(clienteService.findAll());
    }

    @Operation(summary = "Buscar cliente por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarPorId(@PathVariable @Positive Long id) {
        return ResponseEntity.ofNullable(clienteService.findById(id));
    }

    @Operation(summary = "Buscar cliente por CPF")
    @GetMapping("/cpf/{cpf}")
    public ResponseEntity<Cliente> buscarPorCpf(@PathVariable @CPF @Pattern(regexp = "[0-9]{11}")
                                                    String cpf) {
        return ResponseEntity.ofNullable(clienteService.findByCpf(cpf));
    }


    @Operation(summary = "Incluir novo cliente")
    @PostMapping
    public ResponseEntity<Cliente> inserir(@Valid @RequestBody Cliente cliente) {
        clienteService.insert(cliente);
        return ResponseEntity.status(201).body(cliente);
    }

    @Operation(summary = "Atualizar dados de um cliente")
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> atualizar(@PathVariable @Positive Long id,
                                             @Valid @RequestBody Cliente cliente) {
        clienteService.atualizar(id, cliente);
        return ResponseEntity.ok(cliente);
    }

    @Operation(summary = "Deletar um cliente")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable @Positive Long id) {
        clienteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}