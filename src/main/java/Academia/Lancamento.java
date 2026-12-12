/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Academia;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Uma linha do caixa: entrada, saida ou valor pendente a receber.
 *
 * @author mathe
 */
public class Lancamento {

    /**
     * Tipo de lancamento: dinheiro que entrou.
     */
    public static final String ENTRADA = "entrada";
    /**
     * Tipo de lancamento: dinheiro que saiu (despesa ou estorno).
     */
    public static final String SAIDA = "saida";
    /**
     * Tipo de lancamento: valor a receber.
     */
    public static final String PENDENTE = "pendente";

    /**
     * Identificador unico do lancamento.
     */
    private final String id;
    /**
     * Tipo do lancamento: ENTRADA, SAIDA ou PENDENTE.
     */
    private String tipo;
    /**
     * Descricao do lancamento.
     */
    private final String descricao;
    /**
     * Valor do lancamento (sempre positivo).
     */
    private final double valor;
    /**
     * Categoria (ex.: diaria, mensal, lojinha, estorno, despesa).
     */
    private final String categoria;   // ex: diaria, mensalidade, lojinha, limpeza, salario
    /**
     * Id do cliente ligado ao lancamento (pode ser null).
     */
    private final String idCliente;      // so usado nos pendentes (pode ser null)
    /**
     * Data e hora do lancamento (texto ISO).
     */
    private String dataHora;          // texto para o Gson salvar sem problemas

    /**
     * Cria um lancamento ligado a um cliente.
     *
     * @param tipo tipo do lancamento (ENTRADA, SAIDA ou PENDENTE)
     * @param descricao descricao
     * @param valor valor (deve ser positivo)
     * @param categoria categoria
     * @param idCliente id do cliente
     */
    public Lancamento(String tipo, String descricao, double valor, String categoria, String idCliente) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor deve ser positivo");
        }
        this.id = UUID.randomUUID().toString();
        this.tipo = tipo;
        this.descricao = descricao;
        this.valor = valor;
        this.categoria = categoria;
        this.idCliente = idCliente;
        this.dataHora = LocalDateTime.now().toString();
    }

    /**
     * Cria um lancamento sem cliente (ex.: despesa).
     *
     * @param tipo tipo do lancamento (ENTRADA, SAIDA ou PENDENTE)
     * @param descricao descricao
     * @param valor valor (deve ser positivo)
     * @param categoria categoria
     */
    public Lancamento(String tipo, String descricao, double valor, String categoria) {
        this.id = UUID.randomUUID().toString();
        this.tipo = tipo;
        this.descricao = descricao;
        this.valor = valor;
        this.categoria = categoria;
        this.idCliente = null;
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
     * O pendente foi pago: vira entrada e a data passa a ser a do recebimento.
     */
    public void receber() {
        if (!PENDENTE.equals(this.tipo)) {
            throw new IllegalStateException("Lancamento nao esta pendente");
        }
        this.tipo = ENTRADA;
        this.dataHora = LocalDateTime.now().toString();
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
     * Retorna o tipo.
     *
     * @return o tipo
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Retorna a descricao.
     *
     * @return a descricao
     */
    public String getDescricao() {
        return descricao;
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
     * Retorna a categoria.
     *
     * @return a categoria
     */
    public String getCategoria() {
        return categoria;
    }


    /**
     * Retorna a data e hora.
     *
     * @return a data e hora
     */
    public LocalDateTime getDataHora() {
        return LocalDateTime.parse(dataHora);
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "Lancamento{" + "id=" + id + ", tipo=" + tipo + ", descricao=" + descricao
                + ", valor=" + valor + ", categoria=" + categoria + ", idCliente=" + idCliente
                + ", dataHora=" + dataHora + '}';
    }
}
