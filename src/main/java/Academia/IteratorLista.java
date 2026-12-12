package Academia;

import java.util.ArrayList;
import java.util.Iterator;

/**
 * Iterator feito por nos para percorrer qualquer ArrayList, um elemento
 * por vez. O T e o tipo dos elementos: Cliente, Funcionario, Agendamento...
 * Exemplo: {@code IteratorLista<Cliente> it = new IteratorLista<>(listaDeClientes);}
 *
 * @param <T> tipo dos elementos da lista
 * @author mathe
 */
public class IteratorLista<T> implements Iterator<T> {

    /**
     * Lista que esta sendo percorrida.
     */
    private ArrayList<T> lista;
    /**
     * Posicao do proximo elemento a ser lido (comeca em 0).
     */
    private int posicao = 0;   // comeca no primeiro elemento

    /**
     * Cria um iterator posicionado no primeiro elemento da lista.
     *
     * @param lista lista a ser percorrida
     */
    public IteratorLista(ArrayList<T> lista) {
        this.lista = lista;
    }

    /**
     * Indica se ainda ha elemento para ler.
     *
     * @return true se a posicao ainda estiver dentro da lista
     */
    @Override
    public boolean hasNext() {
        return posicao < lista.size();
    }

    /**
     * Devolve o elemento da posicao atual e avanca uma posicao.
     *
     * @return o elemento atual
     */
    @Override
    public T next() {
        T elemento = lista.get(posicao);
        posicao++;
        return elemento;
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "IteratorLista{posicao=" + posicao + ", tamanho=" + lista.size() + '}';
    }
}
