/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Academia;
import java.io.File;
import java.util.ArrayList;
/**
 * Interface das operacoes de agendamento, implementada pelo proxy e pela
 * classe real (padrao Proxy). Tambem guarda a lista de agendamentos.
 *
 * @author gabri
 */
public interface InterfaceGerenciarAgendamentos {
    /**
     * Confirma um agendamento preliminar.
     *
     * @param ID id do agendamento
     */
    public void confirmarAgendamento(String ID);
    /**
     * Lista os agendamentos de um cliente.
     *
     * @param ID id do cliente
     */
    public void listarAgendamento(String ID);
    /**
     * Cancela (remove) um agendamento.
     *
     * @param ID id do agendamento
     */
    public void removerAgendamento(String ID);
    /**
     * Adiciona um agendamento.
     *
     * @param ag1 agendamento
     */
    public void adicionaAgendamento(Agendamento ag1);
    /**
     * Imprime todos os agendamentos.
     */
    public void printarAgendamento();
    /**
     * Cancela automaticamente os agendamentos preliminares vencidos.
     */
    public void cancelarAgendamento();
    /**
     * Arquivo onde os agendamentos sao salvos.
     */
    public final File file = new File("GerenciarAgendamento.json");
    /**
     * Lista de agendamentos, lida do arquivo ao iniciar o sistema.
     */
    public final ArrayList <Agendamento> arrayAgendamento=GerenciarJson.lerJson(file, Agendamento[].class);
    
    
}
