package one.digitalinnovation.gof.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.br.CPF;

@Entity
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Positive(message = "O ID deve ser maior que zero")
    private Long id;

    @NotBlank
    @Size(min = 3, max = 100, message = "O nome deve conter entre 3 a 100 caracteres.")
    private String nome;

    @Column(unique = true, length = 11)
    @NotBlank(message = "o CPF deve ser informado.")
    @Pattern(regexp = "[0-9]{11}")
    @CPF(message = "CPF invalido")
    private String cpf;

    @NotBlank(message = "O campo e-mail deve ser preenchido")
    @Size(min = 5, max = 100, message = "O e-mail deve conter entre 5 e 100 caracteres")
    @Email(message = "Formato de e-mail inválido")
    @Column(unique = true, length = 100, nullable = false)
    private String email;


    @NotBlank(message = "O campo telefone deve ser preenchido")
    @Column(length = 11, nullable = false)
    @Pattern(regexp = "[0-9]{10,11}")
    private String telefone;

    @ManyToOne
    private Endereco endereco;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
}
