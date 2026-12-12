package Academia;

import java.io.File;
import java.util.ArrayList;

/**
 * Guarda os extratos das vendas de diarias e mensalidades no arquivo
 * ExtratoPlanos.json (igual ao ExtratoLojinha da lojinha).
 *
 * @author mathe
 */
public class ExtratoPlanos {

    /**
     * Arquivo onde os extratos sao salvos.
     */
    private static final File file = new File("ExtratoPlanos.json");
    /**
     * Lista das vendas de diarias e mensalidades.
     */
    private static final ArrayList<VendaPlano> vendas = GerenciarJson.lerJson(ExtratoPlanos.file, VendaPlano[].class);

    /**
     * Construtor privado: a classe so tem metodos estaticos.
     */
    private ExtratoPlanos() {
    }

    /**
     * Salva a venda no extrato e imprime o recibo.
     *
     * @param venda venda a registrar
     */
    public static void registrar(VendaPlano venda) {
        ExtratoPlanos.vendas.add(venda);
        GerenciarJson.escreverJson(ExtratoPlanos.vendas, ExtratoPlanos.file);
        venda.imprimirRecibo();
    }

    /**
     * Imprime todos os extratos de diarias e mensalidades.
     */
    public static void exibirExtrato() {
        if (ExtratoPlanos.vendas.isEmpty()) {
            System.out.println("Nenhuma venda de diaria ou mensalidade registrada.");
            return;
        }
        for (VendaPlano v : ExtratoPlanos.vendas) {
            v.imprimirRecibo();
        }
    }

    /**
     * Imprime so os extratos de um cliente.
     *
     * @param idCliente id do cliente
     */
    public static void exibirExtratoCliente(String idCliente) {
        boolean achou = false;
        for (VendaPlano v : ExtratoPlanos.vendas) {
            if (v.getCliente().getId().equals(idCliente)) {
                v.imprimirRecibo();
                achou = true;
            }
        }
        if (!achou) {
            System.out.println("Nenhum extrato encontrado para esse cliente.");
        }
    }

    /**
     * Retorna a lista de vendas de planos.
     *
     * @return a lista de vendas de planos
     */
    public static ArrayList<VendaPlano> getVendas() {
        return ExtratoPlanos.vendas;
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "ExtratoPlanos{quantidade=" + ExtratoPlanos.vendas.size() + '}';
    }
}
