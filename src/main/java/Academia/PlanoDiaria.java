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
 * Acesso por um único dia.
 *
 * @author mathe
 */
public class PlanoDiaria extends Plano {

    /**
     * Cria um plano de diaria.
     */
    public PlanoDiaria() {
    }

    /**
     * Valor da diaria na sala informada.
     *
     * @param sala sala da aula
     * @return o preco da diaria
     */
    @Override
    public double valor(Sala sala) {
        return sala.getDiaria();
    }

    /**
     * Na diaria, o ultimo dia e o proprio dia de inicio.
     *
     * @param inicio primeiro dia de acesso
     * @return o mesmo dia de inicio
     */
    @Override
    public LocalDate fim(LocalDate inicio) {
        return inicio;
    }

    /**
     * Nome do plano.
     *
     * @return "diaria"
     */
    @Override
    public String getNome() {
        return "diaria";
    }
}
