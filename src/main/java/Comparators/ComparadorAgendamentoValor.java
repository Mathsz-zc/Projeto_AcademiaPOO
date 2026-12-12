package Comparators;
import Academia.Agendamento;
import java.util.Comparator;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author gabri
 */
/**
 * Compara dois agendamentos pelo valor cobrado.
 * Usado para ordenar do mais barato para o mais caro.
 *
 * @author mathe
 */
public class ComparadorAgendamentoValor implements Comparator<Agendamento> {

    /**
     * Cria o comparador por valor.
     */
    public ComparadorAgendamentoValor() {
    }

    /**
     * Compara os valores dos dois agendamentos.
     *
     * @param a1 primeiro agendamento
     * @param a2 segundo agendamento
     * @return -1 se a1 for mais barato, 1 se for mais caro, 0 se o valor for igual
     */
    @Override
    public int compare(Agendamento a1, Agendamento a2) {
        // a1 e mais barato -> negativo (a1 vem primeiro)
        if (a1.getValor() < a2.getValor()) {
            return -1;
        }
        // a1 e mais caro -> positivo (a2 vem primeiro)
        if (a1.getValor() > a2.getValor()) {
            return 1;
        }
        // mesmo valor
        return 0;
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "ComparadorAgendamentoValor";
    }
}