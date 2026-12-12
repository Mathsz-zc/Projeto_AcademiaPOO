/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Academia;


/**
 * Funcionario da academia (colaborador ou administrador), com usuario e senha
 * para acessar o sistema.
 *
 * @author gabri
 */
public class Funcionario extends Pessoa{
    
    /**
     * Senha de acesso ao sistema.
     */
    private String senha;
    /**
     * Nome de usuario para o login.
     */
    private String usuario;
    /**
     * true se o funcionario for administrador.
     */
    private boolean isAdm;
    
    /**
     * Cria um funcionario vazio (usado pelo Gson).
     */
    public Funcionario(){
        
    }

    /**
     * Cria um funcionario com os dados pessoais (via super), usuario e senha.
     *
     * @param email e-mail
     * @param usuario nome de usuario
     * @param senha senha
     * @param nome nome
     * @param endereço endereco
     * @param cpf CPF
     * @param telefone telefone
     */
    public Funcionario(String email, String usuario, String senha, String nome, String endereço, String cpf, String telefone){
        super(nome, endereço, cpf, telefone, email);
        this.usuario = usuario;
        this.senha = senha;
        
    }

    /**
     * Indica se o funcionario e administrador.
     *
     * @return true ou false
     */
    public boolean isIsAdm() {
        return isAdm;
    }

    /**
     * Altera se o funcionario e administrador.
     *
     * @param isAdm novo valor de true para administrador
     */
    public void setIsAdm(boolean isAdm) {
        this.isAdm = isAdm;
    }

    /**
     * Retorna a senha.
     *
     * @return a senha
     */
    public String getSenha() {
        return senha;
    }

    /**
     * Altera a senha.
     *
     * @param senha novo valor de senha
     */
    public void setSenha(String senha) {
        this.senha = senha;
    }

    /**
     * Retorna o nome de usuario.
     *
     * @return o nome de usuario
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     * Altera o nome de usuario.
     *
     * @param usuario novo valor de nome de usuario
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
    
    
    
    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString(){
        return "Funcionario: {nome= " + super.getNome() + ", endereço= " + super.getEndereço() + ", telefone= " + super.getTelefone() + ", email= " + super.getEmail() + ", id= " + super.id;
    }
}
