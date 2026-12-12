package Comparators;

import Academia.Cliente;
import java.util.Comparator;

/**
 * Comparator que compara clientes pelo nome, letra por letra, sem
 * diferenciar maiusculas (questoes 2.13 e 2.19).
 *
 * @author mathe
 */
public class ComparadorClienteNome implements Comparator<Cliente> {

    /**
     * Cria o comparador por nome.
     */
    public ComparadorClienteNome() {
    }

    /**
     * Compara os nomes letra por letra, sem diferenciar maiusculas.
     *
     * @param c1 primeiro cliente
     * @param c2 segundo cliente
     * @return negativo se c1 vem antes, positivo se c2 vem antes, zero se o nome for igual
     */
    @Override
    public int compare(Cliente c1, Cliente c2) {
        String nome1 = c1.getNome().toLowerCase();
        String nome2 = c2.getNome().toLowerCase();

        int i = 0;
        while (i < nome1.length() && i < nome2.length()) {
            if (nome1.charAt(i) != nome2.charAt(i)) {
                return nome1.charAt(i) - nome2.charAt(i); // negativo = c1 vem antes
            }
            i++;
        }
        // se uma palavra acabou antes, a menor vem primeiro
        return nome1.length() - nome2.length();
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "ComparadorClienteNome";
    }
}
