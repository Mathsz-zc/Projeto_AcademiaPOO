/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Academia;
import java.util.ArrayList;
import java.util.List;
/**
 * Executa as operacoes de agendamento (adicionar, listar, confirmar, remover)
 * e salva a lista no arquivo GerenciarAgendamento.json. As regras sao
 * conferidas antes, pelo GerenciarAgendamentoProxy.
 *
 * @author gabri
 */
public class GerenciarAgendamentoReal implements InterfaceGerenciarAgendamentos{

    /**
     * Cria o gerenciador real de agendamentos.
     */
    public GerenciarAgendamentoReal() {
    }
    
    
    /**
     * Imprime os agendamentos de um cliente.
     *
     * @param ID id do cliente
     */
    @Override
    public void listarAgendamento(String ID){
        ArrayList <Agendamento> lista = new ArrayList<>();
        for(int i = 0; i<InterfaceGerenciarAgendamentos.arrayAgendamento.size(); i++){
                Agendamento ag = InterfaceGerenciarAgendamentos.arrayAgendamento.get(i);
                if (ag.getCliente().getId().equals(ID)){
                    lista.add(ag);
                }
            }

            if(lista.isEmpty()){
                System.out.println("Nenhum agendamento encontrado para esse cliente");
            }else{
                System.out.println(lista);
            }
        }
   
    /**
     * Remove um agendamento e salva o arquivo.
     *
     * @param ID id do agendamento
     */
    @Override
    public void removerAgendamento(String ID){
         try{       
            for(int i = 0; i<InterfaceGerenciarAgendamentos.arrayAgendamento.size(); i++){
                if ((InterfaceGerenciarAgendamentos.arrayAgendamento.get(i).getId()).equals(ID)){
                    InterfaceGerenciarAgendamentos.arrayAgendamento.remove(i);
                    GerenciarJson.escreverJson(arrayAgendamento, InterfaceGerenciarAgendamentos.file);
                }
            }
           
        }catch(NullPointerException e){
            System.out.println("Nao foi possivel remover");         
            }
       }
 
    /**
     * Adiciona um agendamento e salva o arquivo.
     *
     * @param ag1 agendamento
     */
    @Override
    public void adicionaAgendamento(Agendamento ag1){
          
          InterfaceGerenciarAgendamentos.arrayAgendamento.add(ag1);
          GerenciarJson.escreverJson(arrayAgendamento, InterfaceGerenciarAgendamentos.file);
      }
    
    /**
     * Confirma o agendamento: deixa de ser preliminar, cobra no cartao (entrada
     * no caixa) e emite o extrato.
     *
     * @param ID id do agendamento
     */
     @Override
    public void confirmarAgendamento(String ID) {
        for (Agendamento ag : InterfaceGerenciarAgendamentos.arrayAgendamento) {
            if (ag.getId().equals(ID)) {
                ag.setPreliminar(false);

                // debito no cartao do cliente = entrada no caixa
                String descricao = ag.getPlano().getNome() + " - " + ag.getSala().getNome();
                Caixa.registrarEntrada(descricao, ag.getValor(), ag.getPlano().getNome(), ag.getCliente().getId());

                GerenciarJson.escreverJson(arrayAgendamento, InterfaceGerenciarAgendamentos.file);
                System.out.println("Agendamento confirmado! Valor cobrado: R$ " + ag.getValor());
                ExtratoPlanos.registrar(new VendaPlano(ag));
                return;
            }
        }
        System.out.println("Agendamento nao encontrado");
    }
      
    /**
     * Imprime todos os agendamentos e o total.
     */
    @Override
    public void printarAgendamento(){
         System.out.println(InterfaceGerenciarAgendamentos.arrayAgendamento);
         System.out.println("Tamanho do array e " + InterfaceGerenciarAgendamentos.arrayAgendamento.size());
     }
    
    /**
     * Remove os agendamentos preliminares que passaram do prazo de confirmacao.
     */
     @Override
    public void cancelarAgendamento() {
        List<String> vencidos = RegrasAgendamento.verificarPrazoAuto();
        for (String ID : vencidos) {
            removerAgendamento(ID);
        }
        if (!vencidos.isEmpty()) {
            System.out.println("Cancelamento automatico: " + vencidos.size()
                    + " agendamento(s) preliminar(es) vencido(s) removido(s)");
        }
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "GerenciarAgendamentoReal{agendamentos=" + arrayAgendamento.size() + '}';
    }
    
}   
