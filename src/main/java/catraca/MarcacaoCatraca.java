package catraca;

import java.time.LocalDateTime;

/**
 * Uma passagem pela catraca: quem passou, se entrou ou saiu e quando.
 *
 * @author mathe
 */
public class MarcacaoCatraca {

    /**
     * Tipo de marcacao: o cliente entrou.
     */
    public static final String ENTRADA = "entrada";
    /**
     * Tipo de marcacao: o cliente saiu.
     */
    public static final String SAIDA = "saida";

    /**
     * Id do cliente que passou na catraca.
     */
    private final String idCliente;
    /**
     * Nome do cliente que passou na catraca.
     */
    private final String nomeCliente;
    /**
     * Tipo da marcacao: "entrada" ou "saida".
     */
    private final String tipo;      // "entrada" ou "saida"
    /**
     * Data e hora da passagem (texto ISO).
     */
    private final String dataHora;  // texto para o Gson salvar sem problemas

    /**
     * Cria a marcacao com a data e hora atuais.
     *
     * @param idCliente id do cliente
     * @param nomeCliente nome do cliente
     * @param tipo MarcacaoCatraca.ENTRADA ou MarcacaoCatraca.SAIDA
     */
    public MarcacaoCatraca(String idCliente, String nomeCliente, String tipo) {
        this.idCliente = idCliente;
        this.nomeCliente = nomeCliente;
        this.tipo = tipo;
        this.dataHora = LocalDateTime.now().toString();
    }

    /**
     * Retorna o id do cliente.
     *
     * @return o id do cliente
     */
    public String getIdCliente() {
        return idCliente;
    }

    /**
     * Retorna o nome do cliente.
     *
     * @return o nome do cliente
     */
    public String getNomeCliente() {
        return nomeCliente;
    }

    /**
     * Retorna o tipo.
     *
     * @return o tipo
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Retorna a data e hora.
     *
     * @return a data e hora
     */
    public LocalDateTime getDataHora() {
        return LocalDateTime.parse(dataHora);
    }

    // sem setters: uma marcacao da catraca e um registro e nao pode ser alterada

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return getDataHora().toLocalDate() + " " + getDataHora().toLocalTime().withNano(0)
                + " | " + tipo.toUpperCase() + " | " + nomeCliente;
    }
}
