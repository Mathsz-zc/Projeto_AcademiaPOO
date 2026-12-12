/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Academia;
import Academia.Funcionario;
import Academia.Cliente;
import java.time.*;
import java.util.UUID;

/**
 * Classe abstrata de uma venda da academia (plano ou pedido da lojinha).
 * Guarda o cliente, o atendente e a data, e define como o recibo e impresso.
 *
 * @author gabri
 */
public abstract class Venda {
    /**
     * Identificador unico da venda.
     */
    private String ID;
    /**
     * Cliente que fez a compra.
     */
    private Cliente c;
    /**
     * Funcionario que fez o atendimento (null nas vendas de planos).
     */
    private Funcionario f;
    /**
     * Data e hora da venda (texto ISO).
     */
    private String datahora; // guardada como texto para o Gson salvar sem problemas

    /**
     * Cria a venda com id unico e a data e hora atuais (chamado via super).
     *
     * @param cliente cliente que fez a compra
     * @param funcionario funcionario que fez o atendimento
     */
    protected Venda(Cliente cliente, Funcionario funcionario) {
        this.ID = UUID.randomUUID().toString();
        this.c = cliente;
        this.f = funcionario;
        this.datahora = LocalDateTime.now().toString();
    }
    
    /**
     * Valor total da venda.
     *
     * @return o total da venda
     */
    public abstract double total();
    /**
     * Monta o texto do recibo da venda.
     *
     * @return o texto do recibo
     */
    protected abstract String gerarRecibo();

    /**
     * Imprime o recibo da venda.
     */
    public void imprimirRecibo() {
        System.out.println(this.gerarRecibo());
    }

    /**
     * Retorna o identificador unico.
     *
     * @return o identificador unico
     */
    public String getId() {
        return ID;
    }

    /**
     * Retorna o cliente.
     *
     * @return o cliente
     */
    public Cliente getCliente() {
        return c;
    }

    /**
     * Retorna o funcionario que fez o atendimento.
     *
     * @return o funcionario que fez o atendimento
     */
    public Funcionario getFuncionario() {
        return f;
    }

    /**
     * Retorna a data e hora.
     *
     * @return a data e hora
     */
    public LocalDateTime getDataHora() {
        return LocalDateTime.parse(datahora);
    }
      
    
    
    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "Venda{" + "ID=" + ID + ", cliente=" + c + ", funcionario=" + f + ", datahora=" + datahora + '}';
    }
    
}
