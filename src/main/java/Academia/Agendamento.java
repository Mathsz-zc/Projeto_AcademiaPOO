/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Academia;
import java.util.*;
import java.time.*;


/**
 * Agendamento de uma aula (diaria ou mensalidade) feito por um cliente em uma sala.
 * Comeca como preliminar e passa a ser definitivo quando o cliente confirma
 * (o valor e cobrado nesse momento).
 *
 * @author mathe
 */
public class Agendamento {

    /**
     * Sala da aula agendada.
     */
    private Sala sala;
    /**
     * Cliente que fez o agendamento.
     */
    private Cliente c1;
    /**
     * Data e hora de inicio (texto ISO, para o Gson salvar sem problemas).
     */
    private final String dataAgendada;
    /**
     * Data e hora em que o agendamento foi criado (texto ISO).
     */
    private final String dataCriacao;
    /**
     * Identificador unico do agendamento.
     */
    private final String id;
    /**
     * true enquanto o cliente nao confirmou o agendamento.
     */
    private boolean preliminar;
    /**
     * Cartao de credito do cliente; guarda so os 4 ultimos digitos, por seguranca.
     */
    private String numeroCartao;  // guarda so os 4 ultimos digitos, por seguranca
    /**
     * Nome do plano: "diaria" ou "mensal".
     */
    private String tipoPlano;   // "diaria" ou "mensal" (texto simples para o JSON)
    /**
     * Ultimo dia de acesso (igual ao inicio na diaria).
     */
    private String dataFim;      // último dia coberto (igual ao início na diária)
    /**
     * Valor gravado na criacao; nao muda se o preco da sala mudar depois.
     */
    private double valor;        // valor gravado na criação; não muda se o preço da sala mudar

    /**
     * Cria um agendamento preliminar de diária ou mensalidade; início = data
     * informada.
     *
     * @param nomeSala nome da sala
     * @param c1 cliente
     * @param plano plano (diaria ou mensal)
     * @param ano ano
     * @param mes mes (1 a 12)
     * @param dia dia do mes
     * @param hora hora
     * @param minuto minuto
     * @param numeroCartao numero do cartao de credito
     */
    public Agendamento(String nomeSala, Cliente c1, Plano plano, int ano, int mes, int dia, int hora, int minuto, String numeroCartao){

        try {
            this.sala = Sala.getSalas(nomeSala);
        } catch (NullPointerException e) {
            System.out.println("Sala nao encontrada");
        }

        this.c1 = c1;
        this.dataAgendada = LocalDateTime.of(ano, mes, dia, hora, minuto).toString();
        this.dataCriacao = LocalDateTime.now().toString();
        this.id = UUID.randomUUID().toString();
        this.preliminar = true;
        this.tipoPlano = plano.getNome();
        this.dataFim = plano.fim(getDataAgendada().toLocalDate()).toString();
        this.valor = (this.sala != null) ? plano.valor(this.sala) : 0;
        this.numeroCartao = mascararCartao(numeroCartao);
    }

    /**
     * Recria o plano a partir do nome gravado.
     *
     * @return o plano (diaria ou mensal)
     */
    public Plano getPlano() {
        return Plano.de(tipoPlano); // registros antigos do JSON (sem plano) viram diária
    }

    /**
     * Guarda so o final do cartao, no formato "**** **** **** 1234".
     *
     * @param numero numero completo do cartao
     * @return o cartao mascarado, ou null se o numero for invalido
     */
    private String mascararCartao(String numero) {
        if (numero == null || numero.length() < 4) {
            System.out.println("Numero de cartao invalido");
            return null;
        }
        String ultimos = numero.substring(numero.length() - 4);
        return "**** **** **** " + ultimos;
    }
    
    /**
     * Retorna o ultimo dia de acesso.
     *
     * @return o ultimo dia de acesso
     */
    public LocalDate getDataFim() {
        return dataFim != null ? LocalDate.parse(dataFim) : getDataAgendada().toLocalDate();
    }

    /**
     * Retorna o cartao (so os 4 ultimos digitos).
     *
     * @return o cartao (so os 4 ultimos digitos)
     */
    public String getNumeroCartao() {
        return numeroCartao;
    }
    
    /**
     * Retorna o valor.
     *
     * @return o valor
     */
    public double getValor() {
        return valor;
    }

    /**
     * Indica se o agendamento dá direito de acesso no dia informado.
     *
     * @param dia dia do mes
     * @return true se o dia estiver dentro do periodo do plano
     */
    public boolean cobre(LocalDate dia) {
        return !dia.isBefore(getDataAgendada().toLocalDate()) && !dia.isAfter(getDataFim());
    }

    /**
     * Retorna a sala.
     *
     * @return a sala
     */
    public Sala getSala() {
        return sala;
    }

    /**
     * Retorna o identificador unico.
     *
     * @return o identificador unico
     */
    public String getId() {
        return id;
    }

    /**
     * Retorna se o agendamento ainda e preliminar.
     *
     * @return se o agendamento ainda e preliminar
     */
    public boolean getPreliminar() {
        return preliminar;
    }

    /**
     * Altera se o agendamento ainda e preliminar.
     *
     * @param preliminar novo valor de true para preliminar, false para confirmado
     */
    public void setPreliminar(boolean preliminar) {
        this.preliminar = preliminar;
    }

    /**
     * Retorna o cliente.
     *
     * @return o cliente
     */
    public Cliente getCliente() {
        return c1;
    }

    /**
     * Altera o cliente.
     *
     * @param c1 novo valor de cliente
     */
    public void setCliente(Cliente c1) {
        this.c1 = c1;
    }

    /**
     * Retorna a data e hora de inicio.
     *
     * @return a data e hora de inicio
     */
    public LocalDateTime getDataAgendada() {
        return LocalDateTime.parse(dataAgendada);
    }

    /**
     * Retorna a data e hora de criacao.
     *
     * @return a data e hora de criacao
     */
    public LocalDateTime getDataCriacao() {
        return LocalDateTime.parse(dataCriacao);
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "\nAgendamento{\n" + sala + ", \nc1=" + c1 + ", \nplano=" + getPlano() + ", \ncartao=" + numeroCartao + ", \ndataAgendada=" + dataAgendada + ", \ndataFim=" + getDataFim() + ", \nvalor=" + valor + ", \ndataCriacao=" + dataCriacao + ", \nid=" + id + ", \nPreliminar=" + preliminar + '}';
    }

}
