/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Academia;

import java.util.Comparator;
import com.google.gson.*;
import java.io.File;
import java.util.ArrayList;
/**
 * Classe Responsavel por manipular os objetos clientes.
 * Faz operaçoes de remover e adicionar clientes.
 *
 * @author mathe
 */
public class GerenciarClientes {
    
/**
 * Atributo responsável por armazenar caminho do nosso json.
 */    
    private final File file = new File("GerenciarClientes.json");
    
/**
 * Atributo responsavel por guardar um array de clientes.
 * Através dele é possivel manipular nosso json posteriormente.
 */    
    
    private ArrayList <Cliente> arrayClientes = new ArrayList();
    
/**
 * Atributo responsavel por transformações json.
 * Serialize e descerialize.
 */    
    
    
    private Gson gson = new Gson ();
     
/**
 * Metodo responsavel por ler o json.
 * Realiza a instanciação dos objetos no arraylist
 */
    public GerenciarClientes() {
        this.arrayClientes=GerenciarJson.lerJson(this.file, Cliente[].class);     
    }
    
      
    /**
     * Remove um cliente e salva o arquivo.
     *
     * @param ID id do cliente
     */
    public void removerCliente(String ID){
        
       if(UtilityGerenciar.removerPessoa(arrayClientes, ID)){
           System.out.println("remoção concluida");
           GerenciarJson.escreverJson(arrayClientes, file);
       }
        
       
    }
    
   
    /**
     * Altera o nome de um cliente e salva o arquivo.
     *
     * @param ID id do cliente
     * @param nome novo nome
     */
    public void editarNomeCliente(String ID,String nome){
        
        if(UtilityGerenciar.editarNome(arrayClientes, ID, nome)){
            GerenciarJson.escreverJson(arrayClientes, file);
        }  
       }
    
    /**
     * Altera o CPF de um cliente e salva o arquivo.
     *
     * @param ID id do cliente
     * @param cpf novo CPF
     */
    public void editarCpfCliente(String ID,String cpf){
        
        if(UtilityGerenciar.editarCpf(arrayClientes, ID, cpf)){
            GerenciarJson.escreverJson(arrayClientes, file);
        }  
       }
    
    /**
     * Altera o endereco de um cliente e salva o arquivo.
     *
     * @param ID id do cliente
     * @param endereço novo endereco
     */
    public void editarEndereçoCliente(String ID,String endereço){
        
        if(UtilityGerenciar.editarEndereço(arrayClientes, ID, endereço)){
            GerenciarJson.escreverJson(arrayClientes, file);
        }  
       }
    
    /**
     * Altera o telefone de um cliente e salva o arquivo.
     *
     * @param ID id do cliente
     * @param telefone novo telefone
     */
    public void editarTelefoneCliente(String ID,String telefone){
        
        if(UtilityGerenciar.editarTelefone(arrayClientes, ID, telefone)){
            GerenciarJson.escreverJson(arrayClientes, file);
        }  
       }
    
    /**
     * Altera o e-mail de um cliente e salva o arquivo.
     *
     * @param ID id do cliente
     * @param email novo e-mail
     */
    public void editarEmailCliente(String ID,String email){
        
        if(UtilityGerenciar.editarEmail(arrayClientes, ID, email)){
            GerenciarJson.escreverJson(arrayClientes, file);
        }  
       }
    
    /**
     * Adiciona um cliente e salva o arquivo.
     *
     * @param c1 cliente
     */
    public void adicionarCliente(Cliente c1){
        if(UtilityGerenciar.adicionarPessoa(arrayClientes, c1)){
           GerenciarJson.escreverJson(arrayClientes, file);
        }
        
      }
      
    /**
     * Imprime todos os clientes e o total.
     */
    public void printarClientes(){
        UtilityGerenciar.printarArray(arrayClientes);
     }

    /**
     * Devolve uma copia da lista, para ordenar sem mexer na original.
     *
     * @return nova lista com os mesmos clientes
     */
    public ArrayList<Cliente> getClientes() {
        return new ArrayList<>(arrayClientes);
    }

    /**
     * Busca linear com o IteratorLista e um comparador (questao 2.20).
     * Devolve o primeiro cliente que o comparador considera igual ao procurado.
     *
     * @param procurado cliente modelo, com o atributo procurado preenchido
     * @param comparador comparador que define por qual atributo comparar
     * @return o cliente encontrado, ou null
     */
    public Cliente encontrar(Cliente procurado, Comparator<Cliente> comparador) {
        IteratorLista<Cliente> it = new IteratorLista<>(arrayClientes);
        while (it.hasNext()) {
            Cliente c = it.next();
            if (comparador.compare(c, procurado) == 0) {
                return c;   // achou
            }
        }
        return null;        // nao achou
    }
    
    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "GerenciarClientes{clientes=" + arrayClientes.size() + '}';
    }
}
          

