package Academia;

import java.util.ArrayList;
import lojinha.GerenciarPedidoLojinha;
import lojinha.ItemEstoque;
import lojinha.ItemVenda;
import lojinha.PedidoLojinha;

/**
 * Nota fiscal (a "conta" do cliente). Junta num documento so tudo o que o
 * cliente consumiu: planos (diarias e mensalidades), compras na lojinha e
 * estornos de cancelamentos. Nao guarda dados novos: so le o que ja existe
 * no ExtratoPlanos, no ExtratoLojinha e no Caixa.
 *
 * @author mathe
 */
public class NotaFiscal {

    /**
     * Construtor privado: a classe so tem metodos estaticos.
     */
    private NotaFiscal() {
    }

    /**
     * Imprime a nota fiscal do cliente: planos + lojinha - estornos.
     *
     * @param cliente cliente
     */
    public static void emitir(Cliente cliente) {
        String id = cliente.getId();
        double total = 0;

        System.out.println("============= NOTA FISCAL =============");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("CPF: " + cliente.getCpfAnonimizado());
        System.out.println("E-mail: " + cliente.getEmail());

        // 1) planos: diarias e mensalidades
        System.out.println("--- PLANOS ---");
        boolean temPlano = false;
        for (VendaPlano v : ExtratoPlanos.getVendas()) {
            if (v.getCliente() != null && v.getCliente().getId().equals(id)) {
                System.out.println(v.getPlano() + " - " + v.getSala()
                        + " (" + v.getInicio() + " a " + v.getFim() + ")"
                        + " | R$ " + String.format("%.2f", v.total()));
                total += v.total();
                temPlano = true;
            }
        }
        if (!temPlano) {
            System.out.println("Nenhum plano.");
        }

        // 2) compras na lojinha
        System.out.println("--- LOJINHA ---");
        boolean temCompra = false;
        for (PedidoLojinha p : GerenciarPedidoLojinha.getExtratoPedidos()) {
            if (p.getCliente() != null && p.getCliente().getId().equals(id)) {
                for (ItemVenda item : p.getItens()) {
                    System.out.println(item.getQuantidade() + " x " + ItemEstoque.getProduto(item.getIdProduto())
                            + " | R$ " + String.format("%.2f", item.subtotal()));
                }
                total += p.total();
                temCompra = true;
            }
        }
        if (!temCompra) {
            System.out.println("Nenhuma compra.");
        }

        // 3) estornos (devolucao de 50% em cancelamentos)
        System.out.println("--- ESTORNOS ---");
        boolean temEstorno = false;
        ArrayList<Lancamento> saidas = Caixa.lancamentosPorTipo(Lancamento.SAIDA);
        for (Lancamento l : saidas) {
            if (l.getCategoria().equals("estorno") && id.equals(l.getIdCliente())) {
                System.out.println(l.getDescricao() + " | -R$ " + String.format("%.2f", l.getValor()));
                total -= l.getValor();
                temEstorno = true;
            }
        }
        if (!temEstorno) {
            System.out.println("Nenhum estorno.");
        }

        System.out.println("---------------------------------------");
        System.out.println("TOTAL A PAGAR: R$ " + String.format("%.2f", total));
        System.out.println("=======================================");
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "NotaFiscal";
    }
}
