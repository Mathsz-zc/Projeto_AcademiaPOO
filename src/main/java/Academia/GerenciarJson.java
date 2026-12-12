/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Academia;
import com.google.gson.*;
import java.io.*;
import java.util.*;

/**
 * Classe utilitaria que salva e le listas de objetos em arquivos JSON usando a
 * biblioteca Gson. Os arquivos sao abertos com try-with-resources, que fecha o
 * arquivo automaticamente (questao 2.14).
 *
 * @author mathe
 */
public class GerenciarJson {
   
    /**
     * Objeto do Gson usado para converter objetos em JSON e vice-versa.
     */
    private static final Gson gson = new Gson();
    
    
    /**
     * Construtor vazio: os metodos sao estaticos.
     */
    public GerenciarJson(){
       
    }
    
   
   
   
    /**
     * Grava a lista inteira no arquivo, no formato JSON.
     *
     * @param <T> tipo dos elementos da lista
     * @param arrayGenerico lista a ser salva
     * @param file arquivo JSON
     */
    public static <T> void escreverJson(ArrayList <T> arrayGenerico,File file){
        String serializeGson= GerenciarJson.gson.toJson(arrayGenerico);
       
        try(FileWriter writer = new FileWriter(file)){
           writer.write(serializeGson);
           writer.flush();
        }catch(IOException erro){
           erro.printStackTrace();
        }
    }
   
    /**
     * Le um arquivo JSON e devolve a lista de objetos.
     *
     * @param <T> tipo dos elementos da lista
     * @param file arquivo JSON
     * @param classType classe do vetor de objetos (ex.: Cliente[].class)
     * @return lista com os objetos lidos do arquivo
     */
    public static <T> ArrayList<T> lerJson(File file, Class<T[]> classType){
        T[] lista=null;      
        ArrayList <T> arrayGenerico = new ArrayList<>();
        
        try(FileReader reader= new FileReader(file)){   
            
            lista= gson.fromJson(reader, classType);
                  
        }catch(IOException erro){
            erro.printStackTrace();
        }
        for(T o1: lista){
            arrayGenerico.add(o1);}
        
        
        return arrayGenerico;
      }      
       
    }
   
   
    
    

