package Academia;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.time.LocalDate;

/**
 * Tipo de plano de um agendamento (diaria ou mensalidade). Cada plano sabe o
 * proprio valor e o ultimo dia de acesso.
 *
 * @author gabri
 */
public abstract class Plano {

    /**
     * Construtor usado pelas subclasses.
     */
    public Plano() {
    }

    /**
     * Valor do plano na sala informada.
     *
     * @param sala sala da aula
     * @return o preco do plano nessa sala
     */
    public abstract double valor(Sala sala);

    /**
     * Último dia de acesso para um plano que começa em {@code inicio}.
     *
     * @param inicio primeiro dia de acesso
     * @return o ultimo dia de acesso
     */
    public abstract LocalDate fim(LocalDate inicio);

    /**
     * Nome usado para gravar o plano no JSON.
     *
     * @return "diaria" ou "mensal"
     */
    public abstract String getNome();

    /** Recria o plano a partir do nome gravado; sem nome (registro antigo) vira diária. */
    /**
     * Recria o plano a partir do nome gravado; sem nome (registro antigo) vira diária.
     *
     * @param nome nome gravado ("diaria" ou "mensal")
     * @return o plano correspondente ao nome
     */
    public static Plano de(String nome) {
        if ("diaria".equals(nome)) {
            return new PlanoDiaria();
        }
        if ("mensal".equals(nome)) {
            return new PlanoMensal();
        }
        throw new IllegalArgumentException("Plano invalido: " + nome);
    }


    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return getNome();
    }
}
