package lojinha;

import Academia.Venda;
import Academia.Funcionario;
import Academia.Cliente;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * Pedido (venda) da lojinha: lista de itens comprados por um cliente.
 *
 * @author mathe
 */
public class PedidoLojinha extends Venda {

    /**
     * Itens do pedido.
     */
    private ArrayList<ItemVenda> pedido = new ArrayList<>();

    /**
     * Cria um pedido vazio (cliente e atendente vao para a Venda via super).
     *
     * @param c cliente
     * @param f funcionario
     */
    public PedidoLojinha(Cliente c, Funcionario f) {
        super(c, f);
    }

    /**
     * Retorna os itens do pedido.
     *
     * @return os itens do pedido
     */
    public List<ItemVenda> getItens() {
        return this.pedido;
    }

    /**
     * Remove todos os itens do pedido.
     */
    public void limparItens() {
        this.pedido.clear();
    }

    /**
     * Procura o item de um produto no pedido.
     *
     * @param idProduto id do produto
     * @return o item, ou null
     */
    private ItemVenda buscarItem(int idProduto) {
        for (ItemVenda iv : this.pedido) {
            if (iv.getIdProduto() == idProduto) {
                return iv;
            }
        }
        return null;
    }

    /**
     * Remove um produto do pedido.
     *
     * @param idProduto id do produto
     */
    public void removerItemPedido(int idProduto) {
        ItemVenda item = buscarItem(idProduto);
        if (item == null) {
            System.out.println("Produto nao esta no pedido.");
            return;
        }
        this.pedido.remove(item);
    }

    /**
     * Diminui a quantidade de um produto; se chegar a zero, remove o item.
     *
     * @param idProduto id do produto
     * @param quantidade quantidade a retirar
     */
    public void removerQuantidadeItemPedido(int idProduto, int quantidade) {
        ItemVenda item = buscarItem(idProduto);
        if (item == null) {
            System.out.println("Produto nao esta no pedido.");
            return;
        }
        item.removerQuantidadeProdutoVenda(quantidade);
        if (item.getQuantidade() == 0) {
            this.pedido.remove(item);
        }
    }

    /**
     * Adiciona um produto ao pedido, conferindo o estoque (soma se ja estiver no pedido).
     *
     * @param idProduto id do produto
     * @param quantidade quantidade a adicionar
     */
    public void adicionarItem(int idProduto, int quantidade) {
        try {
            ItemEstoque estoque = null;
            for (ItemEstoque pr : Estoque.getProdutosEmEstoque()) {
                if (pr.getIdProduto() == idProduto) {
                    estoque = pr;
                    break;
                }
            }
            if (estoque == null) {
                throw new IllegalStateException("Produto nao disponivel no estoque");
            }

            // quantidade positiva e dentro do estoque
            estoque.validarQuantidade(quantidade);

            ItemVenda existente = buscarItem(idProduto);
            if (existente == null) {
                this.pedido.add(new ItemVenda(idProduto, quantidade));
            } else {
                // soma no item existente, conferindo o TOTAL contra o estoque
                int novoTotal = existente.getQuantidade() + quantidade;
                estoque.validarQuantidade(novoTotal);
                existente.setQuantidade(novoTotal);
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Soma os subtotais dos itens.
     *
     * @return o total do pedido
     */
    @Override
    public double total() {
        double total = 0;
        for (ItemVenda v : this.pedido) {
            total += v.subtotal();
        }
        return total;
    }

    /**
     * Monta o texto do recibo da lojinha.
     *
     * @return o texto do recibo
     */
    @Override
    protected String gerarRecibo() {
        String linha = "====================================";
        String recibo = linha + "\n";
        recibo = recibo + "RECIBO - LOJINHA\n";
        recibo = recibo + linha + "\n";
        recibo = recibo + "Venda: " + this.getId() + "\n";
        recibo = recibo + "Data: " + this.getDataHora() + "\n";
        recibo = recibo + "Cliente: " + this.getCliente().getNome() + "\n";
        recibo = recibo + "Atendente: " + this.getFuncionario().getNome() + "\n";
        recibo = recibo + "------------------------------------\n";
        for (ItemVenda item : this.pedido) {
            recibo = recibo + item.getQuantidade() + " x " + ItemEstoque.getProduto(item.getIdProduto())
                    + " (R$ " + item.getPrecoUnitario() + ") = R$ " + item.subtotal() + "\n";
        }
        recibo = recibo + "------------------------------------\n";
        recibo = recibo + "TOTAL: R$ " + this.total() + "\n";
        recibo = recibo + linha;
        return recibo;
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "PedidoLojinha{" + super.toString() + ", itens=" + pedido + ", total=" + total() + '}';
    }
    
    
}
