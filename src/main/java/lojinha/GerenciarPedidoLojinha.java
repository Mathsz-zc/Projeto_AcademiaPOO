package lojinha;

import java.io.File;
import java.util.ArrayList;
import Academia.GerenciarJson;
import Academia.Cliente;
import Academia.Funcionario;
import Academia.Caixa;
/**
 * Gerencia os pedidos da lojinha e o extrato (ExtratoLojinha.json).
 *
 * @author mathe
 */
public class GerenciarPedidoLojinha {

    /**
     * Cria o gerenciador de pedidos.
     */
    public GerenciarPedidoLojinha() {
    }

    // "file" precisa vir ANTES de extratoPedidos: os atributos estaticos
    /**
     * Arquivo onde o extrato da lojinha e salvo.
     */
    private static final File file = new File("ExtratoLojinha.json");
    /**
     * Pedidos concluidos (extrato de vendas da lojinha).
     */
    private static final ArrayList<PedidoLojinha> extratoPedidos = GerenciarJson.lerJson(GerenciarPedidoLojinha.file, PedidoLojinha[].class);

    /**
     * Grava o extrato no arquivo ExtratoLojinha.json.
     */
    private void salvar() {
        GerenciarJson.escreverJson(extratoPedidos, file);
    }

    /**
     * Cria um pedido vazio.
     *
     * @param c cliente
     * @param f funcionario
     * @return o pedido criado
     */
    public PedidoLojinha criarPedido(Cliente c, Funcionario f) {
        return new PedidoLojinha(c, f);
    }

    /**
     * Adiciona itens ao pedido.
     *
     * @param pedido pedido da lojinha
     * @param idProduto id do produto
     * @param quantidade quantidade a adicionar
     */
    public void adicionarItensNoPedido(PedidoLojinha pedido, int idProduto, int quantidade) {
        pedido.adicionarItem(idProduto, quantidade);
    }

    /**
     * Diminui a quantidade de um item do pedido.
     *
     * @param pedido pedido da lojinha
     * @param idProduto id do produto
     * @param quantidade quantidade a retirar
     */
    public void removerQuantidadeItensPedido(PedidoLojinha pedido, int idProduto, int quantidade) {
        pedido.removerQuantidadeItemPedido(idProduto, quantidade);
    }

    /**
     * Remove um item do pedido.
     *
     * @param pedido pedido da lojinha
     * @param idProduto id do produto
     */
    public void removerItemPedido(PedidoLojinha pedido, int idProduto) {
        pedido.removerItemPedido(idProduto);
    }

    /**
     * Cancela o pedido: esvazia os itens e nada vai para o extrato nem para o estoque.
     *
     * @param pedido pedido da lojinha
     */
    public void cancelarPedido(PedidoLojinha pedido) {
        pedido.limparItens();
        System.out.println("Pedido cancelado.");
    }

    /**
     * Conclui o pedido: confere o estoque, da baixa nos produtos,
     * grava no extrato e imprime o recibo.
     *
     * @param pedido pedido da lojinha
     * @return true se concluiu; false se o pedido estava vazio ou faltou estoque
     */
    public boolean concluirPedido(PedidoLojinha pedido) {
        if (pedido.getItens().isEmpty()) {
            System.out.println("Pedido vazio: adicione itens antes de concluir.");
            return false;
        }

        // 1) valida TODOS os itens antes de mexer no estoque
        for (ItemVenda item : pedido.getItens()) {
            ItemEstoque estoque = buscarNoEstoque(item.getIdProduto());
            if (estoque == null) {
                System.out.println("Produto nao disponivel no estoque: " + item.getIdProduto());
                return false;
            }
            try {
                estoque.validarQuantidade(item.getQuantidade());
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage() + " (produto " + item.getIdProduto() + ")");
                return false;
            }
        }

        // 2) da baixa no estoque
        for (ItemVenda item : pedido.getItens()) {
            Estoque.removerProdutoEstoque(item.getQuantidade(), item.getIdProduto());
        }

        // 3) registra no extrato e emite o recibo
        extratoPedidos.add(pedido);
        salvar();
        // 4) o dinheiro da venda entra no caixa (aparece no balanco mensal)
        Caixa.registrarEntrada("Venda lojinha " + pedido.getId(), pedido.total(), "lojinha",
                pedido.getCliente().getId());
        pedido.imprimirRecibo();
        return true;
    }

    /**
     * Imprime todos os recibos da lojinha.
     */
    public void exibirExtrato() {
        if (extratoPedidos.isEmpty()) {
            System.out.println("Nenhum pedido registrado.");
            return;
        }
        for (PedidoLojinha p : extratoPedidos) {
            p.imprimirRecibo();
        }
    }

    /**
     * Retorna a lista de pedidos concluidos.
     *
     * @return a lista de pedidos concluidos
     */
    public static ArrayList<PedidoLojinha> getExtratoPedidos() {
        return extratoPedidos;
    }

    /**
     * Procura o item de estoque de um produto.
     *
     * @param idProduto id do produto
     * @return o item de estoque, ou null
     */
    private ItemEstoque buscarNoEstoque(int idProduto) {
        for (ItemEstoque ie : Estoque.getProdutosEmEstoque()) {
            if (ie.getIdProduto() == idProduto) {
                return ie;
            }
        }
        return null;
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "GerenciarPedidoLojinha{pedidos=" + extratoPedidos.size() + '}';
    }
    
}
