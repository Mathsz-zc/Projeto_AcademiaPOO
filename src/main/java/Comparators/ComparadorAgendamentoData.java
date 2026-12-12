/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Comparators;

import Academia.Agendamento;
import java.time.LocalDateTime;
import java.util.Comparator;

/**
 *
 * @author gabri
 */
/**
 * Compara dois agendamentos pela data agendada.
 * Usado para ordenar do mais cedo para o mais tarde.
 *
 * @author mathe
 */
public class ComparadorAgendamentoData implements Comparator<Agendamento> {

    /**
     * Cria o comparador por data.
     */
    public ComparadorAgendamentoData() {
    }

    /**
     * Compara a data por partes, da maior para a menor: ano, mes, dia, hora e minuto.
     *
     * @param a1 primeiro agendamento
     * @param a2 segundo agendamento
     * @return negativo se a1 vem antes, positivo se a2 vem antes, zero se for o mesmo horario
     */
    @Override
    public int compare(Agendamento a1, Agendamento a2) {
        LocalDateTime d1 = a1.getDataAgendada();
        LocalDateTime d2 = a2.getDataAgendada();

        // 1) ano diferente? o ano menor vem antes
        if (d1.getYear() != d2.getYear()) {
            return d1.getYear() - d2.getYear();
        }
        // 2) mesmo ano: compara o mes
        if (d1.getMonthValue() != d2.getMonthValue()) {
            return d1.getMonthValue() - d2.getMonthValue();
        }
        // 3) mesmo mes: compara o dia
        if (d1.getDayOfMonth() != d2.getDayOfMonth()) {
            return d1.getDayOfMonth() - d2.getDayOfMonth();
        }
        // 4) mesmo dia: compara a hora
        if (d1.getHour() != d2.getHour()) {
            return d1.getHour() - d2.getHour();
        }
        // 5) mesma hora: compara o minuto (se for igual, da 0 = mesmo horario)
        return d1.getMinute() - d2.getMinute();
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "ComparadorAgendamentoData";
    }
}