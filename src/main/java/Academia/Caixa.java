/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Academia;

/**
 *
 * @author mathe
 */
import java.io.File;
import java.util.ArrayList;

/**
 * Caixa da academia. Aqui ficam apenas as operacoes automaticas do sistema
 * (entradas, pendentes, estornos). Despesas e balanco sao do administrador: os
 * metodos dele sao de acesso de pacote e so a classe de despesas os usa.
 *
 * @author mathe
 */
public class Caixa {

    /**
     * Arquivo onde os lancamentos sao salvos.
     */
    private static final File file = new File("Caixa.json");
    /**
     * Lista de todos os lancamentos do caixa.
     */
    private static final ArrayList<Lancamento> lancamentos = GerenciarJson.lerJson(Caixa.file, Lancamento[].class);

    /**
     * Construtor privado: a classe so tem metodos estaticos.
     */
    private Caixa() {
    }

    /**
     * Grava todos os lancamentos no arquivo Caixa.json.
     */
    private static void salvar() {
        GerenciarJson.escreverJson(Caixa.lancamentos, Caixa.file);
    }

    // =====================================================
    // PUBLICO: operacoes automaticas (nao precisam de admin)
    // =====================================================
    /**
     * Dinheiro que entrou: diaria, mensalidade, venda da lojinha.
     *
     * @param descricao descricao
     * @param valor valor (deve ser positivo)
     * @param categoria categoria
     * @param idCliente id do cliente
     * @return true se o lancamento foi registrado
     */
    public static boolean registrarEntrada(String descricao, double valor, String categoria, String idCliente) {
        try {
            Caixa.lancamentos.add(new Lancamento(Lancamento.ENTRADA, descricao, valor, categoria, idCliente));
            Caixa.salvar();
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    /**
     * Devolucao ao cliente por cancelamento (os 50%). E automatica, nao e
     * despesa da academia.
     *
     * @param descricao descricao
     * @param valor valor (deve ser positivo)
     * @param idCliente id do cliente
     * @return true se o estorno foi registrado
     */
    public static boolean registrarEstorno(String descricao, double valor, String idCliente) {
        try {
            Caixa.lancamentos.add(new Lancamento(Lancamento.SAIDA, descricao, valor, "estorno", idCliente));
            Caixa.salvar();
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    /**
     * Valor a receber (ex: agendamento preliminar). Devolve o id do pendente,
     * ou null se invalido.
     *
     * @param descricao descricao
     * @param valor valor (deve ser positivo)
     * @param categoria categoria
     * @param idCliente id do cliente
     * @return o id do pendente, ou null se o valor for invalido
     */
    public static String registrarPendente(String descricao, double valor, String categoria, String idCliente) {
        try {
            Lancamento l = new Lancamento(Lancamento.PENDENTE, descricao, valor, categoria, idCliente);
            Caixa.lancamentos.add(l);
            Caixa.salvar();
            return l.getId();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    /**
     * O cliente pagou: o pendente vira entrada.
     *
     * @param id identificador
     * @return true se o pendente foi recebido
     */
    public static boolean receberPendente(String id) {
        for (Lancamento l : Caixa.lancamentos) {
            if (l.getId().equals(id)) {
                try {
                    l.receber();
                    Caixa.salvar();
                    return true;
                } catch (IllegalStateException e) {
                    System.out.println(e.getMessage());
                    return false;
                }
            }
        }
        System.out.println("Lancamento nao encontrado");
        return false;
    }

    /**
     * O pendente nao sera mais cobrado (ex: cliente nao confirmou).
     *
     * @param id identificador
     * @return true se o pendente foi removido
     */
    public static boolean cancelarPendente(String id) {
        for (int i = 0; i < Caixa.lancamentos.size(); i++) {
            Lancamento l = Caixa.lancamentos.get(i);
            if (l.getId().equals(id) && Lancamento.PENDENTE.equals(l.getTipo())) {
                Caixa.lancamentos.remove(i);
                Caixa.salvar();
                return true;
            }
        }
        System.out.println("Pendente nao encontrado");
        return false;
    }

    /**
     * Imprime todos os valores pendentes.
     */
    public static void exibirPendentes() {
        boolean achou = false;
        for (Lancamento l : Caixa.lancamentos) {
            if (Lancamento.PENDENTE.equals(l.getTipo())) {
                System.out.println(l);
                achou = true;
            }
        }
        if (!achou) {
            System.out.println("Nenhum pendente.");
        }
    }

    
        // =====================================================
    // RELATORIO DE VENDAS (publico: funcionarios tambem podem emitir)
    // =====================================================
    /**
     * Relatorio das vendas de um dia: diarias, mensalidades e lojinha.
     *
     * @param ano ano
     * @param mes mes (1 a 12)
     * @param dia dia do mes
     */
    public static void relatorioVendasDia(int ano, int mes, int dia) {
        ArrayList<Lancamento> vendasDoDia = new ArrayList<>();
        for (Lancamento l : lancamentosNoMes(Lancamento.ENTRADA, ano, mes)) {
            if (l.getDataHora().getDayOfMonth() == dia) {
                vendasDoDia.add(l);
            }
        }
        imprimirRelatorio("RELATORIO DE VENDAS - " + dia + "/" + mes + "/" + ano, vendasDoDia);
    }

    /**
     * Relatorio das vendas de um mes inteiro.
     *
     * @param ano ano
     * @param mes mes (1 a 12)
     */
    public static void relatorioVendasMes(int ano, int mes) {
        ArrayList<Lancamento> vendasDoMes = lancamentosNoMes(Lancamento.ENTRADA, ano, mes);
        imprimirRelatorio("RELATORIO DE VENDAS - " + mes + "/" + ano, vendasDoMes);
    }

    /**
     * Imprime a lista de vendas e os totais por categoria.
     * Usado pelos dois relatorios acima.
     *
     * @param titulo titulo do relatorio
     * @param vendas vendas a imprimir
     */
    private static void imprimirRelatorio(String titulo, ArrayList<Lancamento> vendas) {
        System.out.println("========== " + titulo + " ==========");

        if (vendas.isEmpty()) {
            System.out.println("Nenhuma venda no periodo.");
            return;
        }

        double diarias = 0;
        double mensalidades = 0;
        double lojinha = 0;

        for (Lancamento l : vendas) {
            System.out.println(l.getDataHora().toLocalDate() + " " + l.getDataHora().toLocalTime().withNano(0)
                    + " | " + l.getCategoria() + " | " + l.getDescricao()
                    + " | R$ " + String.format("%.2f", l.getValor()));

            if (l.getCategoria().equals("diaria")) {
                diarias += l.getValor();
            } else if (l.getCategoria().equals("mensal")) {
                mensalidades += l.getValor();
            } else if (l.getCategoria().equals("lojinha")) {
                lojinha += l.getValor();
            }
        }

        double total = diarias + mensalidades + lojinha;
        System.out.println("--------------------------------------");
        System.out.println("Diarias:      R$ " + String.format("%.2f", diarias));
        System.out.println("Mensalidades: R$ " + String.format("%.2f", mensalidades));
        System.out.println("Lojinha:      R$ " + String.format("%.2f", lojinha));
        System.out.println("TOTAL:        R$ " + String.format("%.2f", total) + " (" + vendas.size() + " vendas)");
        System.out.println("======================================");
    }
    
    // =====================================================
    // ACESSO DE PACOTE (sem "public"): lado do administrador
    // =====================================================
    /**
     * Recebe uma despesa criada pela classe de despesas. O Caixa nao decide o
     * que e despesa: so confere que e uma saida e guarda.
     *
     * @param despesa lancamento de saida (despesa)
     * @return true se a despesa foi guardada
     */
    static boolean receberDespesa(Lancamento despesa) {
        if (despesa == null) {
            System.out.println("Despesa invalida");
            return false;
        }
        if (!Lancamento.SAIDA.equals(despesa.getTipo())) {
            System.out.println("Somente lancamentos de saida podem ser recebidos como despesa");
            return false;
        }
        Caixa.lancamentos.add(despesa);
        Caixa.salvar();
        return true;
    }
    
    /**
     * Lancamentos de um tipo feitos no mes informado.
     *
     * @param tipo tipo do lancamento (Lancamento.ENTRADA, SAIDA ou PENDENTE)
     * @param ano ano
     * @param mes mes (1 a 12)
     * @return lista com os lancamentos encontrados
     */
    static ArrayList<Lancamento> lancamentosNoMes(String tipo, int ano, int mes) {
        ArrayList<Lancamento> lista = new ArrayList<>();
        for (Lancamento l : Caixa.lancamentos) {
            if (l.getTipo().equals(tipo)
                    && l.getDataHora().getYear() == ano
                    && l.getDataHora().getMonthValue() == mes) {
                lista.add(l);
            }
        }
        return lista;
    }

    /**
     * Todos os lancamentos de um tipo, de qualquer data.
     *
     * @param tipo tipo do lancamento (Lancamento.ENTRADA, SAIDA ou PENDENTE)
     * @return lista com os lancamentos encontrados
     */
    static ArrayList<Lancamento> lancamentosPorTipo(String tipo) {
        ArrayList<Lancamento> lista = new ArrayList<>();
        for (Lancamento l : Caixa.lancamentos) {
            if (l.getTipo().equals(tipo)) {
                lista.add(l);
            }
        }
        return lista;
    }
    
    /**
     * Soma os lancamentos de um tipo no mes informado.
     *
     * @param tipo tipo do lancamento (Lancamento.ENTRADA, SAIDA ou PENDENTE)
     * @param ano ano
     * @param mes mes (1 a 12)
     * @return a soma dos valores
     */
    static double totalNoMes(String tipo, int ano, int mes) {
        double soma = 0;
        for (Lancamento l : Caixa.lancamentos) {
            if (l.getTipo().equals(tipo)
                    && l.getDataHora().getYear() == ano
                    && l.getDataHora().getMonthValue() == mes) {
                soma += l.getValor();
            }
        }
        return soma;
    }

    /**
     * Soma todos os lancamentos de um tipo.
     *
     * @param tipo tipo do lancamento (Lancamento.ENTRADA, SAIDA ou PENDENTE)
     * @return a soma dos valores
     */
    static double total(String tipo) {
        double soma = 0;
        for (Lancamento l : Caixa.lancamentos) {
            if (l.getTipo().equals(tipo)) {
                soma += l.getValor();
            }
        }
        return soma;
    }

    /**
     * Saldo = entradas - saidas. Pendentes nao entram, pois o dinheiro ainda
     * nao chegou.
     *
     * @return o saldo do caixa
     */
    static double saldo() {
        return total(Lancamento.ENTRADA) - total(Lancamento.SAIDA);
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "Caixa{lancamentos=" + lancamentos.size() + '}';
    }
    
}
