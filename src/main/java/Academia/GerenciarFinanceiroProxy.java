/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Academia;

/**
 * Proxy do financeiro: so deixa o administrador lancar despesas, ver despesas
 * e gerar o balanco mensal.
 *
 * @author mathe
 */
public class GerenciarFinanceiroProxy implements InterfaceGerenciarFinanceiro {

    /**
     * Objeto real que executa as operacoes financeiras.
     */
    private InterfaceGerenciarFinanceiro realObject;
    /**
     * Autenticacao usada para conferir se o usuario e administrador.
     */
    private Autenticacao auth;

    /**
     * Cria o proxy do financeiro.
     *
     * @param auth autenticacao do sistema
     */
    public GerenciarFinanceiroProxy(Autenticacao auth) {
        this.auth = auth;
        this.realObject = new GerenciarFinanceiroReal();
    }

    /**
     * Lanca uma despesa (so administrador).
     *
     * @param descricao descricao
     * @param valor valor (deve ser positivo)
     */
    @Override
    public void lancarDespesa(String descricao, double valor) {
        if (auth.exigirAdmin()) {
            realObject.lancarDespesa(descricao, valor);
        }
    }

    /**
     * Mostra as despesas (so administrador).
     */
    @Override
    public void exibirDespesas() {
        if (auth.exigirAdmin()) {
            realObject.exibirDespesas();
        }
    }

    /**
     * Gera o balanco do mes (so administrador).
     *
     * @param ano ano
     * @param mes mes (1 a 12)
     */
    @Override
    public void gerarBalancoMensal(int ano, int mes) {
        if (auth.exigirAdmin()) {
            realObject.gerarBalancoMensal(ano, mes);
        }
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "GerenciarFinanceiroProxy{admin=" + auth.isAdmin() + '}';
    }
    
}
