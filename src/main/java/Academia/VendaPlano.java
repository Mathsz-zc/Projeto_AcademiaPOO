package Academia;

/**
 * Venda de uma diaria ou mensalidade. E criada quando o cliente confirma o
 * agendamento (o cartao e cobrado nesse momento).
 * Herda de Venda o id, o cliente e a data da venda. O cliente fica salvo
 * junto com o extrato, como pede a questao 2.10.
 *
 * @author mathe
 */
public class VendaPlano extends Venda {

    /**
     * Id do agendamento que gerou a venda.
     */
    private String idAgendamento;
    /**
     * Nome da sala (tipo de aula).
     */
    private String sala;
    /**
     * Nome do plano: diaria ou mensal.
     */
    private String plano;
    /**
     * Primeiro dia de acesso.
     */
    private String inicio;
    /**
     * Ultimo dia de acesso.
     */
    private String fim;
    /**
     * Cartao usado (so os 4 ultimos digitos).
     */
    private String cartao;
    /**
     * Valor cobrado.
     */
    private double valor;

    /**
     * Cria a venda a partir do agendamento confirmado. Nao ha atendente, porque
     * a confirmacao e feita pelo sistema.
     *
     * @param ag agendamento
     */
    public VendaPlano(Agendamento ag) {
        // a confirmacao e feita pelo sistema, por isso nao ha atendente (null)
        super(ag.getCliente(), null);
        this.idAgendamento = ag.getId();
        this.sala = ag.getSala().getNome();
        this.plano = ag.getPlano().getNome();
        this.inicio = ag.getDataAgendada().toLocalDate().toString();
        this.fim = ag.getDataFim().toString();
        this.cartao = ag.getNumeroCartao();
        this.valor = ag.getValor();
    }

    /**
     * Retorna o id do agendamento.
     *
     * @return o id do agendamento
     */
    public String getIdAgendamento() {
        return idAgendamento;
    }

    /**
     * Retorna a sala.
     *
     * @return a sala
     */
    public String getSala() {
        return sala;
    }

    /**
     * Retorna o plano.
     *
     * @return o plano
     */
    public String getPlano() {
        return plano;
    }

    /**
     * Retorna o primeiro dia de acesso.
     *
     * @return o primeiro dia de acesso
     */
    public String getInicio() {
        return inicio;
    }

    /**
     * Retorna o ultimo dia de acesso.
     *
     * @return o ultimo dia de acesso
     */
    public String getFim() {
        return fim;
    }

    /**
     * Retorna o cartao usado (so os 4 ultimos digitos).
     *
     * @return o cartao usado (so os 4 ultimos digitos)
     */
    public String getCartao() {
        return cartao;
    }

    // sem setters: depois de vendido, o extrato nao pode ser alterado

    /**
     * Valor cobrado pelo plano.
     *
     * @return o valor do plano
     */
    @Override
    public double total() {
        return valor;
    }

    /**
     * Monta o texto do extrato do plano.
     *
     * @return o texto do extrato
     */
    @Override
    protected String gerarRecibo() {
        String linha = "====================================";
        String recibo = linha + "\n";
        recibo = recibo + "EXTRATO - " + plano.toUpperCase() + "\n";
        recibo = recibo + linha + "\n";
        recibo = recibo + "Venda: " + this.getId() + "\n";
        recibo = recibo + "Data: " + this.getDataHora().toLocalDate() + "\n";
        recibo = recibo + "Cliente: " + this.getCliente().getNome() + "\n";
        recibo = recibo + "CPF: " + this.getCliente().getCpfAnonimizado() + "\n";
        recibo = recibo + "------------------------------------\n";
        recibo = recibo + "Aula: " + sala + "\n";
        recibo = recibo + "Periodo: " + inicio + " ate " + fim + "\n";
        recibo = recibo + "Cartao: " + cartao + "\n";
        recibo = recibo + "Agendamento: " + idAgendamento + "\n";
        recibo = recibo + "------------------------------------\n";
        recibo = recibo + "TOTAL: R$ " + String.format("%.2f", valor) + "\n";
        recibo = recibo + linha;
        return recibo;
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "VendaPlano{" + "id=" + getId() + ", cliente=" + getCliente().getNome() + ", plano=" + plano
                + ", sala=" + sala + ", inicio=" + inicio + ", fim=" + fim + ", valor=" + valor + '}';
    }
}
