/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Academia;

import java.util.ArrayList;
import java.io.*;

/**
 * Metodos utilitarios genericos para listas de pessoas (clientes ou
 * funcionarios): adicionar, remover, imprimir e editar dados.
 *
 * @author mathe
 */
public class UtilityGerenciar {

    /**
     * Construtor vazio: os metodos sao estaticos.
     */
    public UtilityGerenciar() {
    }
     
    
    /**
     * Remove a pessoa com o id informado.
     *
     * @param <T> tipo dos elementos da lista
     * @param arrayGenerico lista de pessoas
     * @param ID id da pessoa
     * @return true se a pessoa foi removida
     */
    public static <T extends Pessoa> boolean removerPessoa(ArrayList <T> arrayGenerico,String ID){
        
        try{       
            for(int i = 0; i<arrayGenerico.size(); i++){
                if ((arrayGenerico.get(i).getId()).equals(ID)){
                    arrayGenerico.remove(i);
                    return true;
                }
            }
            System.out.println("Cliente nao encontrado");
            return false;
        }catch(NullPointerException e){
            System.out.println("Nao foi possivel remover");
            return false;
            }
    }

     
    /**
     * Adiciona uma pessoa na lista.
     *
     * @param <T> tipo dos elementos da lista
     * @param arrayGenerico lista de pessoas
     * @param pessoa pessoa a ser adicionada
     * @return true se a pessoa foi adicionada
     */
    public static <T extends Pessoa> boolean adicionarPessoa(ArrayList <T> arrayGenerico, T pessoa){
        
        try{ 
            arrayGenerico.add(pessoa);
            return true;
        }catch(NullPointerException e){
            System.out.println("Nao foi possivel adicionar pessoa");
            return false;
        }
        
     }
     
     
    /**
     * Imprime a lista e o tamanho dela.
     *
     * @param <T> tipo dos elementos da lista
     * @param arrayGenerico lista de pessoas
     */
    public static < T extends Pessoa> void printarArray(ArrayList <T> arrayGenerico){
        System.out.println(arrayGenerico);
        System.out.println("Tamanho do array e " + arrayGenerico.size());
    }
     
     
    /**
     * Altera o nome da pessoa com o id informado.
     *
     * @param <T> tipo dos elementos da lista
     * @param arrayGenerico lista de pessoas
     * @param ID id da pessoa
     * @param nome novo nome
     * @return true se a pessoa foi encontrada e alterada
     */
    public static < T extends Pessoa> boolean editarNome(ArrayList <T> arrayGenerico,String ID,String nome){
        
        try{       
            for(int i = 0; i<arrayGenerico.size(); i++){
                if ((arrayGenerico.get(i).getId()).equals(ID)){
                    arrayGenerico.get(i).setNome(nome);
                    return true;
                }
            }
            System.out.println("Cliente nao encontrado");
            return false;
        }catch(NullPointerException e){
            System.out.println("Nao conseguimos executar a operação");
            return false;
            }
    }
     
    
    /**
     * Altera o endereco da pessoa com o id informado.
     *
     * @param <T> tipo dos elementos da lista
     * @param arrayGenerico lista de pessoas
     * @param ID id da pessoa
     * @param endereço novo endereco
     * @return true se a pessoa foi encontrada e alterada
     */
    public static < T extends Pessoa> boolean editarEndereço(ArrayList <T> arrayGenerico,String ID,String endereço){
        
        try{       
            for(int i = 0; i<arrayGenerico.size(); i++){
                if ((arrayGenerico.get(i).getId()).equals(ID)){
                    arrayGenerico.get(i).setEndereço(endereço);
                    return true;
                }
            }
            System.out.println("Cliente nao encontrado");
            return false;
        }catch(NullPointerException e){
            System.out.println("Nao conseguimos executar a operação");
            return false;
            }
    }
     
    
    /**
     * Altera o CPF da pessoa com o id informado.
     *
     * @param <T> tipo dos elementos da lista
     * @param arrayGenerico lista de pessoas
     * @param ID id da pessoa
     * @param cpf novo CPF
     * @return true se a pessoa foi encontrada e alterada
     */
    public static < T extends Pessoa> boolean editarCpf(ArrayList <T> arrayGenerico,String ID,String cpf){
        
        try{       
            for(int i = 0; i<arrayGenerico.size(); i++){
                if ((arrayGenerico.get(i).getId()).equals(ID)){
                    arrayGenerico.get(i).setCpf(cpf);
                    return true;
                }
            }
            System.out.println("Cliente nao encontrado");
            return false;
        }catch(NullPointerException e){
            System.out.println("Nao conseguimos executar a operação");
            return false;
            }
    }
    
    
    /**
     * Altera o telefone da pessoa com o id informado.
     *
     * @param <T> tipo dos elementos da lista
     * @param arrayGenerico lista de pessoas
     * @param ID id da pessoa
     * @param telefone novo telefone
     * @return true se a pessoa foi encontrada e alterada
     */
    public static < T extends Pessoa> boolean editarTelefone(ArrayList <T> arrayGenerico,String ID,String telefone){
        
        try{       
            for(int i = 0; i<arrayGenerico.size(); i++){
                if ((arrayGenerico.get(i).getId()).equals(ID)){
                    arrayGenerico.get(i).setTelefone(telefone);
                    return true;
                }
            }
            System.out.println("Cliente nao encontrado");
            return false;
        }catch(NullPointerException e){
            System.out.println("Nao conseguimos executar a operação");
            return false;
            }
    }
    
    
    /**
     * Altera o e-mail da pessoa com o id informado.
     *
     * @param <T> tipo dos elementos da lista
     * @param arrayGenerico lista de pessoas
     * @param ID id da pessoa
     * @param email novo e-mail
     * @return true se a pessoa foi encontrada e alterada
     */
    public static < T extends Pessoa> boolean editarEmail(ArrayList <T> arrayGenerico,String ID,String email){
        
        try{       
            for(int i = 0; i<arrayGenerico.size(); i++){
                if ((arrayGenerico.get(i).getId()).equals(ID)){
                    arrayGenerico.get(i).setEmail(email);
                    return true;
                }
            }
            System.out.println("Cliente nao encontrado");
            return false;
        }catch(NullPointerException e){
            System.out.println("Nao conseguimos executar a operação");
            return false;
            }
    }
    
    
    /**
     * Altera a senha do funcionario com o id informado.
     *
     * @param arrayFuncionario lista de funcionarios
     * @param ID id da pessoa
     * @param senha novo senha
     * @return true se o funcionario foi encontrado e alterado
     */
    public static boolean editarSenha(ArrayList <Funcionario> arrayFuncionario,String ID,String senha){
        
        try{       
            for(int i = 0; i<arrayFuncionario.size(); i++){
                if ((arrayFuncionario.get(i).getId()).equals(ID)){
                    arrayFuncionario.get(i).setSenha(senha);
                    return true;
                }
            }
            System.out.println("Cliente nao encontrado");
            return false;
        }catch(NullPointerException e){
            System.out.println("Nao conseguimos executar a operação");
            return false;
            }
    }
    
    
}
    
    
   
    
