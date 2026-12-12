/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Academia;



/**
 * Controla o login dos funcionarios e as permissoes de acesso.
 * Colaboradores acessam quase tudo; despesas e balanco mensal sao so do administrador.
 *
 * @author mathe
 */
public class Autenticacao {

    /**
     * Gerenciador onde os funcionarios sao procurados no login.
     */
    private GerenciarFuncionarios gerenciador;
    /**
     * Funcionario logado no momento (null se ninguem estiver logado).
     */
    private Funcionario usuarioLogado;

    /**
     * Cria o controle de login.
     *
     * @param gerenciador gerenciador de funcionarios
     */
    public Autenticacao(GerenciarFuncionarios gerenciador) {
        this.gerenciador = gerenciador;
    }

    /**
     * Faz o login. A mensagem de erro nao diz se errou o usuario ou a senha.
     *
     * @param usuario nome de usuario
     * @param senha senha
     * @return true se o login deu certo
     */
    public boolean login(String usuario, String senha) {
        Funcionario f = gerenciador.buscarPorUsuario(usuario);
        if (f != null && f.getSenha() != null && f.getSenha().equals(senha)) {
            this.usuarioLogado = f;
            System.out.println("Bem-vindo, " + f.getNome());
            return true;
        }
        // mensagem generica: nao revela se o erro foi no usuario ou na senha
        System.out.println("Usuario ou senha invalidos");
        return false;
    }

    /**
     * Encerra a sessao do usuario logado.
     */
    public void logout() {
        this.usuarioLogado = null;
    }

    /**
     * Indica se ha alguem logado.
     *
     * @return true se houver um usuario logado
     */
    public boolean estaLogado() {
        return usuarioLogado != null;
    }

    /**
     * Indica se o usuario logado e administrador.
     *
     * @return true ou false
     */
    public boolean isAdmin() {
        return usuarioLogado != null && usuarioLogado.isIsAdm();
    }

    /**
     * Retorna o funcionario logado (null se ninguem estiver logado).
     *
     * @return o funcionario logado (null se ninguem estiver logado)
     */
    public Funcionario getUsuarioLogado() {
        return usuarioLogado;
    }

    /**
     * Use antes de qualquer funcao do sistema.
     *
     * @return true se houver login; senao imprime "Acesso negado"
     */
    public boolean exigirLogin() {
        if (!estaLogado()) {
            System.out.println("Acesso negado: faca login.");
            return false;
        }
        return true;
    }

    /**
     * Use antes de despesas e balanco mensal.
     *
     * @return true se for administrador; senao imprime "Acesso negado"
     */
    public boolean exigirAdmin() {
        if (!exigirLogin()) {
            return false;
        }
        if (!isAdmin()) {
            System.out.println("Acesso negado: apenas administrador.");
            return false;
        }
        return true;
    }

    /**
     * Caso de uso "Alterar a senha de um administrador".
     *
     * @param idFuncionario id do funcionario
     * @param novaSenha nova senha
     */
    public void alterarSenha(String idFuncionario, String novaSenha) {
        if (exigirAdmin()) {
            gerenciador.editarSenha(idFuncionario, novaSenha);
        }
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
       return "Autenticacao{logado=" + (usuarioLogado != null ? usuarioLogado.getNome() : "ninguem") + '}';
    }
    
}
