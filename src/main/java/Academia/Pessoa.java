/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Academia;

import java.util.UUID;

/**
 * Classe abstrata com os dados pessoais comuns a clientes e funcionarios.
 *
 * @author gabri
 */
public abstract class Pessoa {
    /**
     * Nome completo.
     */
    private String nome;
    /**
     * Endereco.
     */
    private String endereço;
    /**
     * CPF.
     */
    private String cpf;
    /**
     * Telefone.
     */
    private String telefone;
    /**
     * E-mail.
     */
    private String email;
    /**
     * Identificador unico (UUID), gerado automaticamente.
     */
    String id;
    
    /**
     * Cria uma pessoa vazia, so com o id (usado pelo Gson).
     */
    public Pessoa(){
        this.id = UUID.randomUUID().toString();
    }

    /**
     * Cria uma pessoa com os dados pessoais e um id unico.
     *
     * @param nome nome
     * @param endereço endereco
     * @param cpf CPF
     * @param telefone telefone
     * @param email e-mail
     */
    public Pessoa(String nome, String endereço, String cpf, String telefone, String email) {
        this.nome = nome;
        this.endereço = endereço;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;
        this.id = UUID.randomUUID().toString();
    }

    /**
     * Retorna o identificador unico.
     *
     * @return o identificador unico
     */
    public String getId() {
        return id;
    }

    
    
    /**
     * Retorna o nome.
     *
     * @return o nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * Altera o nome.
     *
     * @param nome novo valor de nome
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Retorna o endereco.
     *
     * @return o endereco
     */
    public String getEndereço() {
        return endereço;
    }

    /**
     * Altera o endereco.
     *
     * @param endereço novo valor de endereco
     */
    public void setEndereço(String endereço) {
        this.endereço = endereço;
    }

    /**
     * Retorna o CPF.
     *
     * @return o CPF
     */
    public String getCpf() {
        return cpf;
    }
    

    /**
     * Altera o CPF.
     *
     * @param cpf novo valor de CPF
     */
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    /**
     * Retorna o telefone.
     *
     * @return o telefone
     */
    public String getTelefone() {
        return telefone;
    }

    /**
     * Altera o telefone.
     *
     * @param telefone novo valor de telefone
     */
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    /**
     * Retorna o e-mail.
     *
     * @return o e-mail
     */
    public String getEmail() {
        return email;
    }

    /**
     * Altera o e-mail.
     *
     * @param email novo valor de e-mail
     */
    public void setEmail(String email) {
        this.email = email;
    }   
}
