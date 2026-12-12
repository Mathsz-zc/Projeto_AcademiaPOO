/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Academia;

import java.util.ArrayList;

/**
 * Parte "real" do financeiro: lanca despesas, lista despesas e gera o
 * balanco mensal. Quem confere se o usuario e administrador e o
 * GerenciarFinanceiroProxy, por isso aqui nao ha verificacao de login.
 *
 * @author mathe
 */
/**
 * Parte real do financeiro: lanca despesas, lista despesas e gera o balanco
 * mensal. Quem confere se o usuario e administrador e o GerenciarFinanceiroProxy.
 *
 * @author mathe
 */
class GerenciarFinanceiroReal implements InterfaceGerenciarFinanceiro {

    /**
     * Cria o financeiro real.
     */
    GerenciarFinanceiroReal() {
    }

    /**
     * Cria uma despesa (saida) e manda para o Caixa guardar.
     *
     * @param descricao descricao
     * @param valor valor (deve ser positivo)
     */
    @Override
    public void lancarDespesa(String descricao, double valor) {
        try {
            Lancamento despesa = new Lancamento(Lancamento.SAIDA, descricao, valor, "despesa", null);
            if (Caixa.receberDespesa(despesa)) {
                System.out.println("Despesa lancada: " + descricao + " = R$ " + String.format("%.2f", valor));
            }
        } catch (IllegalArgumentException e) {
            // o Lancamento nao aceita valor zero ou negativo
            System.out.println("Despesa nao lancada: " + e.getMessage());
        }
    }

    /**
     * Mostra todas as despesas da academia. Estornos de clientes tambem sao
     * saidas, mas nao sao despesas, entao ficam de fora.
     */
    @Override
    public void exibirDespesas() {
        ArrayList<Lancamento> saidas = Caixa.lancamentosPorTipo(Lancamento.SAIDA);
        double total = 0;
        int quantidade = 0;

        System.out.println("===== DESPESAS DA ACADEMIA =====");
        for (Lancamento l : saidas) {
            if (!l.getCategoria().equals("estorno")) {
                System.out.println(l.getDataHora().toLocalDate() + " | " + l.getDescricao()
                        + " | R$ " + String.format("%.2f", l.getValor()));
                total += l.getValor();
                quantidade++;
            }
        }

        if (quantidade == 0) {
            System.out.println("Nenhuma despesa lancada.");
        } else {
            System.out.println("Total: R$ " + String.format("%.2f", total) + " (" + quantidade + " despesas)");
        }
    }

    /**
     * Balanco do mes: receitas, estornos, despesas, saldo e estatisticas
     * basicas (quantidades, media e maior valor).
     *
     * @param ano ano
     * @param mes mes (1 a 12)
     */
    @Override
    public void gerarBalancoMensal(int ano, int mes) {
        ArrayList<Lancamento> entradas = Caixa.lancamentosNoMes(Lancamento.ENTRADA, ano, mes);
        ArrayList<Lancamento> saidas = Caixa.lancamentosNoMes(Lancamento.SAIDA, ano, mes);

        // receitas separadas por categoria
        double diarias = 0;
        double mensalidades = 0;
        double lojinha = 0;
        double outrasReceitas = 0;
        for (Lancamento l : entradas) {
            if (l.getCategoria().equals("diaria")) {
                diarias += l.getValor();
            } else if (l.getCategoria().equals("mensal")) {
                mensalidades += l.getValor();
            } else if (l.getCategoria().equals("lojinha")) {
                lojinha += l.getValor();
            } else {
                outrasReceitas += l.getValor();
            }
        }
        double receitas = diarias + mensalidades + lojinha + outrasReceitas;

        // saidas: estornos de clientes e despesas da academia
        double estornos = 0;
        double despesas = 0;
        int qtdDespesas = 0;
        Lancamento maiorDespesa = null;
        for (Lancamento l : saidas) {
            if (l.getCategoria().equals("estorno")) {
                estornos += l.getValor();
            } else {
                despesas += l.getValor();
                qtdDespesas++;
                if (maiorDespesa == null || l.getValor() > maiorDespesa.getValor()) {
                    maiorDespesa = l;
                }
            }
        }

        double saldo = receitas - estornos - despesas;

        System.out.println("========== BALANCO " + mes + "/" + ano + " ==========");
        System.out.println("RECEITAS");
        System.out.println("  Diarias:       R$ " + String.format("%.2f", diarias));
        System.out.println("  Mensalidades:  R$ " + String.format("%.2f", mensalidades));
        System.out.println("  Lojinha:       R$ " + String.format("%.2f", lojinha));
        if (outrasReceitas > 0) {
            System.out.println("  Outras:        R$ " + String.format("%.2f", outrasReceitas));
        }
        System.out.println("  Total:         R$ " + String.format("%.2f", receitas));
        System.out.println("SAIDAS");
        System.out.println("  Estornos (50%): R$ " + String.format("%.2f", estornos));
        System.out.println("  Despesas:       R$ " + String.format("%.2f", despesas));
        System.out.println("SALDO DO MES:     R$ " + String.format("%.2f", saldo));

        System.out.println("ESTATISTICAS");
        System.out.println("  Receitas recebidas: " + entradas.size());
        if (entradas.size() > 0) {
            System.out.println("  Valor medio por receita: R$ " + String.format("%.2f", receitas / entradas.size()));
        }
        System.out.println("  Despesas lancadas: " + qtdDespesas);
        if (maiorDespesa != null) {
            System.out.println("  Maior despesa: " + maiorDespesa.getDescricao()
                    + " (R$ " + String.format("%.2f", maiorDespesa.getValor()) + ")");
        }
        System.out.println(saldo >= 0 ? "  Resultado: LUCRO" : "  Resultado: PREJUIZO");
        System.out.println("=======================================");
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "GerenciarFinanceiroReal";
    }
}