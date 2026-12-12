package Comparators;

import Academia.Cliente;
import java.util.Comparator;

// Compara dois clientes pelo e-mail, letra por letra.
/**
 * Comparator que compara clientes pelo e-mail, letra por letra, sem
 * diferenciar maiusculas (questoes 2.13, 2.19 e 2.20).
 *
 * @author mathe
 */
public class ComparadorClienteEmail implements Comparator<Cliente> {

    /**
     * Cria o comparador por e-mail.
     */
    public ComparadorClienteEmail() {
    }

    /**
     * Compara os e-mails letra por letra, sem diferenciar maiusculas.
     *
     * @param c1 primeiro cliente
     * @param c2 segundo cliente
     * @return negativo se c1 vem antes, positivo se c2 vem antes, zero se o e-mail for igual
     */
    @Override
    public int compare(Cliente c1, Cliente c2) {
        // e-mail nao diferencia maiuscula: "Ana@x.com" e "ana@x.com" sao o mesmo
        String email1 = c1.getEmail().toLowerCase();
        String email2 = c2.getEmail().toLowerCase();

        int i = 0;
        while (i < email1.length() && i < email2.length()) {
            if (email1.charAt(i) != email2.charAt(i)) {
                return email1.charAt(i) - email2.charAt(i); // negativo = c1 vem antes
            }
            i++;
        }
        // se um e-mail acabou antes, o menor vem primeiro
        return email1.length() - email2.length();
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "ComparadorClienteEmail";
    }
}
