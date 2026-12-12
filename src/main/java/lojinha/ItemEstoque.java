/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lojinha;

import Academia.GerenciarJson;
import java.util.*;
import java.io.File;

/**
 * Quantidade de um produto no estoque. Tambem guarda, de forma estatica, o
 * catalogo de produtos (arquivo Catalogo.json).
 *
 * @author gabri
 */
public class ItemEstoque {

    /**
     * Arquivo onde o catalogo e salvo.
     */
    private static File file = new File("Catalogo.json");
    /**
     * Catalogo com todos os produtos da lojinha.
     */
    private static ArrayList<Produto> catalogo = GerenciarJson.lerJson(file, Produto[].class);
    /**
     * Quantidade disponivel do produto.
     */
    private int quantidadeProduto;
    /**
     * Id do produto no catalogo.
     */
    private int idProduto;

    /**
     * Cria um item de estoque para um produto que existe no catalogo.
     *
     * @param quantidadeProduto quantidade inicial
     * @param idProduto id do produto
     */
    public ItemEstoque(int quantidadeProduto, int idProduto) {
        if (quantidadeProduto < 0) {
            throw new IllegalArgumentException("Quantidade não pode ser negativa");
        }
        setIdProduto(idProduto);
        this.quantidadeProduto = quantidadeProduto;
    }

    /**
     * Define o produto, conferindo se o id existe no catalogo.
     *
     * @param id id do produto
     */
    private void setIdProduto(int id) {
        if (!ItemEstoque.idExisteNoCatalogo(id)) {
            throw new IllegalArgumentException("Id deste produto nao encontrado");

        }
        this.idProduto = id;

    }

    /**
     * Verifica se existe um produto com o id informado.
     *
     * @param id id do produto
     * @return true se o id existir no catalogo
     */
    private static boolean idExisteNoCatalogo(int id) {
        for (Produto p : ItemEstoque.catalogo) {
            if (p.getID() == id) {
                return true;
            }
        }
        return false;
    }

    /**
     * Retorna a quantidade em estoque.
     *
     * @return a quantidade em estoque
     */
    public int getQuantidadeProduto() {
        return quantidadeProduto;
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
     * Retorna quantos produtos existem.
     *
     * @return quantos produtos existem
     */
    public static int getCountProdutos() {
        return ItemEstoque.catalogo.size();
    }

    /**
     * Soma unidades ao estoque do produto.
     *
     * @param quantidade quantidade a adicionar
     * @return a quantidade adicionada
     */
    public int adicionarQuantidadeProduto(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser positiva");
        }
        this.quantidadeProduto += quantidade;
        return quantidade;
    }

    /**
     * Confere se a quantidade e positiva e se ha estoque suficiente.
     *
     * @param quantidade quantidade
     */
    public void validarQuantidade(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser positiva");
        }
        if (quantidade > this.quantidadeProduto) {
            throw new IllegalStateException("Estoque insuficiente");
        }
    }

    /**
     * Retira unidades do estoque do produto.
     *
     * @param quantidade quantidade a retirar
     */
    public void removerProdutoEstoque(int quantidade) {
        try {
            validarQuantidade(quantidade);
            this.quantidadeProduto -= quantidade;
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Imprime o catalogo de produtos.
     */
    public static void mostrarCatalogo() {
        System.out.println(ItemEstoque.catalogo);
    }

    /**
     * Procura o nome de um produto pelo id.
     *
     * @param id id do produto
     * @return o nome do produto
     */
    public static String getProduto(int id) {
        for (Produto pd : ItemEstoque.catalogo) {
            if (pd.getID() == id) {
                return pd.getNome();
            }
        }
        throw new IllegalArgumentException("Id nao encontrado");
    }

    /**
     * Procura o preco de um produto pelo id.
     *
     * @param id id do produto
     * @return o preco do produto
     */
    public static double getPreco(int id) {
        for (Produto pd : ItemEstoque.catalogo) {
            if (pd.getID() == id) {
                return pd.getPreco();
            }
        }
        throw new IllegalArgumentException("Id nao encontrado");
    }

    /**
     * Grava o catalogo no arquivo Catalogo.json.
     */
    private static void salvarCatalogo() {
        GerenciarJson.escreverJson(ItemEstoque.catalogo, ItemEstoque.file);
    }

    /**
     * Calcula o proximo id livre do catalogo.
     *
     * @return o maior id + 1
     */
    private static int proximoId() {
        int maior = 0;
        for (Produto p : ItemEstoque.catalogo) {
            if (p.getID() > maior) {
                maior = p.getID();
            }
        }
        return maior + 1;
    }

    /**
     * Adiciona um produto ao catalogo, se o id ainda nao existir.
     *
     * @param p produto
     * @return true se o produto foi adicionado
     */
    public static boolean adicionarProdutoCatalogo(Produto p) {
        if (p == null) {
            System.out.println("Produto invalido");
            return false;
        }
        if (idExisteNoCatalogo(p.getID())) {
            System.out.println("Ja existe um produto com o id " + p.getID());
            return false;
        }
        ItemEstoque.catalogo.add(p);
        salvarCatalogo();
        return true;
    }

    /**
     * Cria um produto com o proximo id livre e adiciona ao catalogo.
     *
     * @param nome nome
     * @param descricao descricao
     * @param preco preco
     * @param categoria categoria
     * @return true se o produto foi adicionado
     */
    public static boolean adicionarProdutoCatalogo(String nome, String descricao, double preco, String categoria) {
        try {
            Produto p = new Produto(proximoId(), nome, descricao, preco, categoria);
            return adicionarProdutoCatalogo(p);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "ProdutoEstoque{" + "quantidadeProduto=" + quantidadeProduto + ", idProduto=" + idProduto + '}';
    }

}
