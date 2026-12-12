/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Academia;

/**
 * Interface das operacoes financeiras do administrador, implementada pelo
 * proxy e pela classe real (padrao Proxy).
 *
 * @author mathe
 */
public interface InterfaceGerenciarFinanceiro {
    /**
     * Lanca uma despesa da academia.
     *
     * @param descricao descricao
     * @param valor valor (deve ser positivo)
     */
    void lancarDespesa(String descricao, double valor);
    /**
     * Mostra as despesas da academia.
     */
    void exibirDespesas();
    /**
     * Gera o balanco de receitas e despesas de um mes.
     *
     * @param ano ano
     * @param mes mes (1 a 12)
     */
    void gerarBalancoMensal(int ano, int mes);
}
