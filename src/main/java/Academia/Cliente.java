/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Academia;
import java.util.UUID;

/**
 * Cliente da academia. Herda os dados pessoais de Pessoa e conta quantas
 * instancias foram criadas (questao 2.11), de duas formas diferentes.
 *
 * @author gabri
 */
public class Cliente extends Pessoa{
    
    /**
     * Contador de clientes criados (estrategia private static + get, questao 2.11a).
     */
    private static int countClient=0;
    /**
     * Contador de clientes criados (estrategia protected static, questao 2.11b).
     */
    protected static int CountClientProtec=0;
    
    /**
     * Cria um cliente vazio (usado pelo Gson e em buscas) e soma 1 nos contadores.
     */
    public Cliente(){
        Cliente.countClient+=1;
        Cliente.CountClientProtec+=1;
        
    }
    /**
     * Cria um cliente com os dados pessoais (via super) e soma 1 nos contadores.
     *
     * @param nome nome
     * @param endereço endereco
     * @param cpf CPF
     * @param telefone telefone
     * @param email e-mail
     */
    public Cliente(String nome, String endereço, String cpf, String telefone, String email) {
        super(nome, endereço, cpf, telefone, email);
        Cliente.countClient+=1;
        Cliente.CountClientProtec+=1;
     
    }

    /**
     * Retorna quantos clientes foram criados.
     *
     * @return quantos clientes foram criados
     */
    public static int getCountClient() {
        return countClient;
    }
    
   
    
    /**
     * Retorna o CPF pseudo-anonimizado (ex.: 123.***.***-00).
     *
     * @return o CPF pseudo-anonimizado (ex.: 123.***.***-00)
     */
    public String getCpfAnonimizado(){
        String cpf = super.getCpf();
        return cpf.replaceAll("(\\d{3})\\.(\\d{3})\\.(\\d{3})-(\\d{2})", "$1.***.***-$4");
    }
    
    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString(){
        return "Cliente: {Nome= " + super.getNome() + ", endereço= " + super.getEndereço() + ", Cpf= " + getCpfAnonimizado() + ", telefone= " + super.getTelefone() + ", email= " + super.getEmail() +  ", ID= " + super.id;
    }
}
