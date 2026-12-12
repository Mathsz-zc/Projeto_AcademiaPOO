/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Academia;


/**
 * Proxy dos agendamentos: confere as regras de negocio (data, vaga, prazos de
 * confirmacao e de reembolso) antes de repassar a operacao para o
 * GerenciarAgendamentoReal.
 *
 * @author gabri
 */
public class GerenciarAgendamentoProxy implements InterfaceGerenciarAgendamentos {

    /**
     * Objeto real que executa as operacoes depois das verificacoes.
     */
    private InterfaceGerenciarAgendamentos realObject;

    /**
     * Cria o proxy e o objeto real que ele protege.
     */
    public GerenciarAgendamentoProxy() {
        this.realObject = new GerenciarAgendamentoReal();

    }

    /**
     * Lista os agendamentos de um cliente.
     *
     * @param ID id do cliente
     */
    @Override
    public void listarAgendamento(String ID) {
        realObject.listarAgendamento(ID);
    }

    /**
     * Cancela um agendamento. Se estiver confirmado e faltarem 3 dias ou mais,
     * registra o reembolso de 50% no caixa.
     *
     * @param ID id do agendamento
     */
    @Override
    public void removerAgendamento(String ID) {
        int retornoP = RegrasAgendamento.verificarPrazoManual(ID);

        if (retornoP == 1) {
            // preliminar ou fora do prazo: cancela sem devolver nada
            System.out.println("Agendamento cancelado sem reembolso");
            realObject.removerAgendamento(ID);

        } else if (retornoP == 0) {
            // confirmado e dentro do prazo: devolve metade do valor
            Agendamento ag = null;
            for (Agendamento a : InterfaceGerenciarAgendamentos.arrayAgendamento) {
                if (a.getId().equals(ID)) {
                    ag = a;
                }
            }

            double reembolso = ag.getValor() / 2;
            String descricao = "Estorno 50% - " + ag.getPlano().getNome() + " - " + ag.getSala().getNome();
            Caixa.registrarEstorno(descricao, reembolso, ag.getCliente().getId());

            System.out.println("Agendamento cancelado. Reembolso de R$ " + reembolso);
            realObject.removerAgendamento(ID);
        }
        // retornoP == -1: o RegrasAgendamento ja avisou que nao encontrou
    }

    /**
     * Confirma um agendamento, se ele existir, ainda for preliminar e faltarem
     * pelo menos 5 dias para a aula.
     *
     * @param ID id do agendamento
     */
     @Override
    public void confirmarAgendamento(String ID) {
        // procura o agendamento pelo id
        Agendamento ag = null;
        for (Agendamento a : InterfaceGerenciarAgendamentos.arrayAgendamento) {
            if (a.getId().equals(ID)) {
                ag = a;
            }
        }

        if (ag == null) {
            System.out.println("Agendamento nao encontrado");
        } else if (!ag.getPreliminar()) {
            System.out.println("Esse agendamento ja foi confirmado");
        } else if (!RegrasAgendamento.podeConfirmar(ag)) {
            System.out.println("Prazo para confirmar acabou (minimo 5 dias antes)");
        } else {
            realObject.confirmarAgendamento(ID);
        }
    }
    
    /**
     * Adiciona um agendamento, se a data nao tiver passado e houver vaga.
     *
     * @param ag1 agendamento
     */
    @Override
    public void adicionaAgendamento(Agendamento ag1) {
        if (!RegrasAgendamento.inicioValido(ag1)) {
            System.out.println("Data de inicio ja passou");
        } else if (!RegrasAgendamento.temVaga(ag1)) {
            System.out.println("Sem vaga na sala para o periodo");
        } else {
            realObject.adicionaAgendamento(ag1);
        }
    }

    /**
     * Imprime todos os agendamentos.
     */
    @Override
    public void printarAgendamento() {
        realObject.printarAgendamento();
    }

    /**
     * Cancelamento automatico dos preliminares vencidos (chamado pelo construtor
     * do Sistema, sempre que o sistema e iniciado).
     */
    @Override
    public void cancelarAgendamento() {
        realObject.cancelarAgendamento();
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "GerenciarAgendamentoProxy{real=" + realObject + '}';
    }
    
}
