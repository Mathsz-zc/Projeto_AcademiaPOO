package lojinha;

import java.util.*;
import Academia.GerenciarJson;
import java.io.File;

/**
 * Estoque da lojinha: quantidade de cada produto, salva no arquivo Estoque.json.
 *
 * @author gabri
 */
public class Estoque {

    /**
     * Arquivo onde o estoque e salvo.
     */
    private static File file = new File("Estoque.json");
    /**
     * Quantidade de cada produto em estoque.
     */
    private static ArrayList<ItemEstoque> produtosEmEstoque = GerenciarJson.lerJson(Estoque.file, ItemEstoque[].class);

    /**
     * Construtor privado: a classe so tem metodos estaticos.
     */
    private Estoque() {

    }

    /**
     * Grava o estoque no arquivo Estoque.json.
     */
    private static void salvar() {
        GerenciarJson.escreverJson(Estoque.produtosEmEstoque, Estoque.file);
    }

    /**
     * Adiciona unidades de um produto (cria o item se ele ainda nao estiver no estoque).
     *
     * @param quantidade quantidade a adicionar
     * @param id id do produto
     */
    public static void adicionarProdutoEstoque(int quantidade, int id) {
        try {
            ItemEstoque p = new ItemEstoque(quantidade, id);
            if (Estoque.verificarEstoque(id)) {
                Estoque.produtosEmEstoque.add(p);
                Estoque.salvar();
                return;
            } else {
                for (int i = 0; i < Estoque.produtosEmEstoque.size(); i++) {
                    if (Estoque.produtosEmEstoque.get(i).getIdProduto() == id) {
                        Estoque.produtosEmEstoque.get(i).adicionarQuantidadeProduto(quantidade);
                        Estoque.salvar();
                        return;
                    }
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Não foi possível adicionar");
        }
    }

    /**
     * Verifica se o produto ainda NAO esta no estoque.
     *
     * @param id id do produto
     * @return true se o produto nao estiver no estoque
     */
    private static boolean verificarEstoque(int id) {
        for (ItemEstoque p1 : Estoque.produtosEmEstoque) {
            if (p1.getIdProduto() == id) {
                return false;
            }
        }
        return true;
    }

    /**
     * Retira unidades de um produto e avisa se o estoque ficar baixo.
     *
     * @param quantidade quantidade a retirar
     * @param id id do produto
     */
    public static void removerProdutoEstoque(int quantidade, int id) {
        try {
            if (Estoque.verificarEstoque(id)) {
                throw new IllegalStateException("Produto nao disponivel");
            }
            for (int i = 0; i < Estoque.produtosEmEstoque.size(); i++) {

                if (Estoque.produtosEmEstoque.get(i).getIdProduto() == (id)) {
                    Estoque.produtosEmEstoque.get(i).removerProdutoEstoque(quantidade);
                    Estoque.salvar();
                    Estoque.lowStock(id);

                    return;
                }
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Imprime o estoque inteiro.
     */
    public static void exibirEstoque() {
        System.out.println(Estoque.produtosEmEstoque);
    }

    /**
     * Imprime a quantidade e o nome de um produto.
     *
     * @param id id do produto
     */
    public static void exibirEstoque(int id) {
        for (int i = 0; i < Estoque.produtosEmEstoque.size(); i++) {

            if (Estoque.produtosEmEstoque.get(i).getIdProduto() == (id)) {

                System.out.println(Estoque.produtosEmEstoque.get(i).getQuantidadeProduto() + " " + ItemEstoque.getProduto(id));
                return;
            }
        }
    }

    /**
     * Retorna a lista de produtos em estoque.
     *
     * @return a lista de produtos em estoque
     */
    public static ArrayList<ItemEstoque> getProdutosEmEstoque() {
        return produtosEmEstoque;
    }


    /**
     * Avisa quando restam 2 unidades ou menos de um produto.
     *
     * @param id id do produto
     */
    private static void lowStock(int id) {
        for (ItemEstoque pe : produtosEmEstoque) {
            if (pe.getIdProduto() == id) {
                if (pe.getQuantidadeProduto() <= 2) {
                    System.out.println("BAIXO ESTOQUE DE " + ItemEstoque.getProduto(id)
                            + " = " + pe.getQuantidadeProduto());
                }
                return;
            }
        }
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "Estoque{produtos=" + produtosEmEstoque.size() + '}';
    }
    
}



