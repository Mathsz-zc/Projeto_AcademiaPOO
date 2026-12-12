/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Academia;
import java.time.LocalDate;
/**
 *
 * @author gabri
 */
/**
 * Acesso por um mês: começa em 10/12 e termina em 09/01.
 *
 * @author mathe
 */
public class PlanoMensal extends Plano {

    /**
     * Cria um plano mensal.
     */
    public PlanoMensal() {
    }

    /**
     * Valor da mensalidade na sala informada.
     *
     * @param sala sala da aula
     * @return o preco da mensalidade
     */
    @Override
    public double valor(Sala sala) {
        return sala.getMensal();
    }

    /**
     * Na mensalidade, o acesso vai ate o dia anterior ao mesmo dia do mes seguinte.
     *
     * @param inicio primeiro dia de acesso
     * @return o ultimo dia de acesso
     */
    @Override
    public LocalDate fim(LocalDate inicio) {
        return inicio.plusMonths(1).minusDays(1);
    }

    /**
     * Nome do plano.
     *
     * @return "mensal"
     */
    @Override
    public String getNome() {
        return "mensal";
    }
}
