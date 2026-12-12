/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lojinha;

        
/**
 * Produto do catalogo da lojinha.
 *
 * @author gabri
 */
public class Produto {
    /**
     * Id do produto no catalogo.
     */
    private int id;
    /**
     * Nome do produto.
     */
    private String nome;
    /**
     * Descricao do produto.
     */
    private String descricao;
    /**
     * Preco do produto.
     */
    private double preco;
    /**
     * Categoria do produto.
     */
    private String categoria;
    /**
     * Contador de produtos criados.
     */
    private static int countProdutos;




    /**
     * Cria um produto e soma 1 no contador de produtos.
     *
     * @param id id do produto
     * @param nome nome
     * @param descricao descricao
     * @param preco preco
     * @param categoria categoria
     */
    public Produto(int id,String nome, String descricao, double preco, String categoria) {
        if (preco < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo");
        }
        this.id =id ;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.categoria = categoria;
        Produto.countProdutos+=1;
        
}

    /**
     * Retorna o nome.
     *
     * @return o nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * Altera o nome.
     *
     * @param nome novo valor de nome
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Retorna a descricao.
     *
     * @return a descricao
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * Altera a descricao.
     *
     * @param descricao novo valor de descricao
     */
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    /**
     * Retorna o preco.
     *
     * @return o preco
     */
    public double getPreco() {
        return preco;
    }

    /**
     * Altera o preco.
     *
     * @param preco novo valor de preco
     */
    public void setPreco(double preco) {
        this.preco = preco;
    }

    /**
     * Retorna a categoria.
     *
     * @return a categoria
     */
    public String getCategoria() {
        return categoria;
    }

    /**
     * Altera a categoria.
     *
     * @param categoria novo valor de categoria
     */
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    
    /**
     * Retorna o id do produto.
     *
     * @return o id do produto
     */
    public int getID(){
        return this.id;
    }

    /**
     * Retorna quantos produtos existem.
     *
     * @return quantos produtos existem
     */
    public static int getCountProdutos() {
        return countProdutos;
    }

    
    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "Produto{" + "id=" + id + ", nome=" + nome + ", descricao=" + descricao + ", preco=" + preco + ", categoria=" + categoria + '}';
    }


}