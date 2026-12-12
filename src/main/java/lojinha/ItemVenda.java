/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lojinha;

/**
 * Um item de um pedido da lojinha: produto, quantidade e preco unitario.
 *
 * @author gabri
 */
public class ItemVenda {
    /**
     * Id do produto vendido.
     */
    private int idProduto;
    /**
     * Quantidade vendida.
     */
    private int quantidade;
    /**
     * Preco de uma unidade no momento da venda.
     */
    private double precoUnitario;
    
    /**
     * Cria o item com o preco atual do produto no catalogo.
     *
     * @param idProduto id do produto
     * @param quantidade quantidade
     */
    public ItemVenda(int idProduto, int quantidade){
        this.idProduto=idProduto;
        this.quantidade=quantidade;
        this.precoUnitario=ItemEstoque.getPreco(idProduto);
    }

    /**
     * Retorna o id do produto.
     *
     * @return o id do produto
     */
    public int getIdProduto() {
        return idProduto;
    }

    /**
     * Altera o id do produto.
     *
     * @param idProduto novo valor de id do produto
     */
    public void setIdProduto(int idProduto) {
        this.idProduto = idProduto;
    }

    /**
     * Retorna a quantidade.
     *
     * @return a quantidade
     */
    public int getQuantidade() {
        return quantidade;
    }

    /**
     * Altera a quantidade.
     *
     * @param quantidade novo valor de quantidade
     */
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    /**
     * Retorna o preco unitario.
     *
     * @return o preco unitario
     */
    public double getPrecoUnitario() {
        return precoUnitario;
    }
    

    /**
     * Altera o preco unitario.
     *
     * @param precoUnitario novo valor de preco unitario
     */
    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }
    
    /**
     * Preco unitario vezes a quantidade.
     *
     * @return o subtotal do item
     */
    public double subtotal(){
        double subtotal=this.quantidade * this.precoUnitario;
        return subtotal;
    }

    /**
     * Confere se a quantidade a retirar e valida.
     *
     * @param quantidade quantidade
     */
    private void validarQuantidade(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser positiva");
        }
        if (quantidade > this.quantidade) {
            throw new IllegalStateException("Estoque insuficiente");
        }
    }

    /**
     * Diminui a quantidade do item.
     *
     * @param quantidade quantidade a retirar
     */
    public void removerQuantidadeProdutoVenda(int quantidade) {
        try {
            validarQuantidade(quantidade);
            this.quantidade -= quantidade;
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
    
    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "ItemVenda{" + "idProduto=" + idProduto + ", quantidade=" + quantidade + ", precoUnitario=" + precoUnitario + '}';
    }
    
    
}
