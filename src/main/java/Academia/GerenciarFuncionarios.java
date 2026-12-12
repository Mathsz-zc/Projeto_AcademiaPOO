/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Academia;

import java.io.File;
import java.util.ArrayList;

/**
 * Gerencia os funcionarios: cadastro, edicao, remocao, listagem e busca por
 * usuario. Os funcionarios ficam no arquivo GerenciarFuncionarios.json.
 *
 * @author mathe
 */
public class GerenciarFuncionarios {

    /**
     * Lista de funcionarios cadastrados.
     */
    private ArrayList<Funcionario> arrayFuncionarios;
    /**
     * Arquivo onde os funcionarios sao salvos.
     */
    private final File file = new File("GerenciarFuncionarios.json");

    /**
     * Cria o gerenciador e le os funcionarios do arquivo JSON.
     */
    public GerenciarFuncionarios() {
        this.arrayFuncionarios = GerenciarJson.lerJson(file, Funcionario[].class);
    }

    /**
     * Procura um funcionario pelo nome de usuario.
     *
     * @param usuario nome de usuario
     * @return o funcionario encontrado, ou null
     */
    public Funcionario buscarPorUsuario(String usuario) {
        for (Funcionario f : arrayFuncionarios) {
            if (f.getUsuario().equals(usuario)) {
                return f;
            }
        }
        return null;
    }

    /**
     * Remove um funcionario e salva o arquivo.
     *
     * @param ID id do funcionario
     */
    public void removerFuncionario(String ID) {

        if (UtilityGerenciar.removerPessoa(arrayFuncionarios, ID)) {
            System.out.println("remoção concluida");
            GerenciarJson.escreverJson(arrayFuncionarios, file);
        }

    }

    /**
     * Adiciona um funcionario, se o usuario ainda nao existir, e salva o arquivo.
     *
     * @param f1 funcionario
     */
    public void adicionarFuncionario(Funcionario f1) {
        if (buscarPorUsuario(f1.getUsuario()) != null) {
            System.out.println("Usuario ja existe");
            return;
        }
        if (UtilityGerenciar.adicionarPessoa(arrayFuncionarios, f1)) {
            GerenciarJson.escreverJson(arrayFuncionarios, file);
        }
    }

    /**
     * Imprime todos os funcionarios e o total.
     */
    public void printarFuncionario() {

        UtilityGerenciar.printarArray(arrayFuncionarios);
    }

    /**
     * Altera a senha de um funcionario e salva o arquivo.
     *
     * @param ID id do funcionario
     * @param senha novo senha
     */
    public void editarSenha(String ID, String senha) {
        if (UtilityGerenciar.editarSenha(arrayFuncionarios, ID, senha)) {
            GerenciarJson.escreverJson(arrayFuncionarios, file);
        }
    }

    /**
     * Altera o nome de um funcionario e salva o arquivo.
     *
     * @param ID id do funcionario
     * @param nome novo nome
     */
    public void editarNomeFuncionario(String ID, String nome) {

        if (UtilityGerenciar.editarNome(arrayFuncionarios, ID, nome)) {
            GerenciarJson.escreverJson(arrayFuncionarios, file);
        }
    }

    /**
     * Altera o CPF de um funcionario e salva o arquivo.
     *
     * @param ID id do funcionario
     * @param cpf novo CPF
     */
    public void editarCpfFuncionario(String ID, String cpf) {

        if (UtilityGerenciar.editarCpf(arrayFuncionarios, ID, cpf)) {
            GerenciarJson.escreverJson(arrayFuncionarios, file);
        }
    }

    /**
     * Altera o endereco de um funcionario e salva o arquivo.
     *
     * @param ID id do funcionario
     * @param endereço novo endereco
     */
    public void editarEndereçoFuncionario(String ID, String endereço) {

        if (UtilityGerenciar.editarEndereço(arrayFuncionarios, ID, endereço)) {
            GerenciarJson.escreverJson(arrayFuncionarios, file);
        }
    }

    /**
     * Altera o telefone de um funcionario e salva o arquivo.
     *
     * @param ID id do funcionario
     * @param telefone novo telefone
     */
    public void editarTelefoneFuncionario(String ID, String telefone) {

        if (UtilityGerenciar.editarTelefone(arrayFuncionarios, ID, telefone)) {
            GerenciarJson.escreverJson(arrayFuncionarios, file);
        }
    }

    /**
     * Altera o e-mail de um funcionario e salva o arquivo.
     *
     * @param ID id do funcionario
     * @param email novo e-mail
     */
    public void editarEmailFuncionario(String ID, String email) {

        if (UtilityGerenciar.editarEmail(arrayFuncionarios, ID, email)) {
            GerenciarJson.escreverJson(arrayFuncionarios, file);
        }
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "GerenciarFuncionarios{funcionarios=" + arrayFuncionarios.size() + '}';
    }

}
