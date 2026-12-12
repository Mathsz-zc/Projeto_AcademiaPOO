/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Academia;

import java.util.ArrayList;

/**
 * Sala de exercicios da academia. As 4 salas (pilates, musculacao, spinning e
 * fit dance) ficam guardadas de forma estatica (questao 2.5).
 *
 * @author mathe
 */
public class Sala  {
    /**
     * As 4 salas da academia, guardadas de forma estatica.
     */
    private static Sala[] salas;
    /**
     * Nome da sala (tipo de aula).
     */
    private final String nome;
    /**
     * Preco da diaria nesta sala.
     */
    private double diaria;
    /**
     * Preco da mensalidade nesta sala.
     */
    private double mensal;
    /**
     * Quantidade maxima de alunos por horario.
     */
    private final int capacidade;
    /**
     * Instrutores que dao aula nesta sala.
     */
    private ArrayList <Funcionario> arrayProfessores = new ArrayList();
   
    
    /**
     * Cria uma sala com capacidade para 10 alunos por horario.
     *
     * @param nome nome
     * @param diaria preco da diaria
     * @param mensal preco da mensalidade
     */
    public Sala (String nome,double diaria, double mensal){
        this.nome=nome;
        this.diaria=diaria;
        this.mensal=mensal;
        this.capacidade=10;
        
        
    }
   
    
    
    /**
     * Cria as 4 salas da academia e os instrutores de cada uma. Deve ser
     * chamado uma vez, no inicio do programa.
     */
    public static void criarSalas(){
        Sala.salas=new Sala[]{
            new Sala("pilates",20,60),
            new Sala("musculação",14,50),
            new Sala("spinning",30,70),
            new Sala("fit dance",28,40)};
        Sala.salas[0].arrayProfessores.add(new Funcionario("matheus.magalhaes@academia.com", "matheus.admin", "senhaAdmin123", "Matheus Cordeiro Magalhães", "Rua Principal, 123 - Milho Verde", "***.123.456-**", "(38) 91111-1111"));
        Sala.salas[1].arrayProfessores.add(new Funcionario("carlos.musculacao@academia.com", "carlos.treino", "forca100", "Carlos Eduardo", "Beco do Moinho, 8 - Milho Verde", "***.456.789-**", "(38) 94444-4444"));
        Sala.salas[1].arrayProfessores.add(new Funcionario("gabriel.silva@academia.com", "gabriel.instrutor", "senhaGab456", "Gabriel Silva", "Rua do Rosário, 45 - Diamantina", "***.234.567-**", "(38) 92222-2222"));
        Sala.salas[2].arrayProfessores.add(new Funcionario("julia.spinning@academia.com", "julia.pedal", "spinFast99", "Júlia Mendes", "Rua da Cachoeira, 55 - Milho Verde", "***.567.890-**", "(38) 95555-5555"));
        Sala.salas[2].arrayProfessores.add(new Funcionario("pedro.bike@academia.com", "pedro.pedal", "bike2026", "Pedro Henrique", "Rua Principal, 50 - Milho Verde", "***.333.444-**", "(38) 99888-7777"));
        Sala.salas[3].arrayProfessores.add(new Funcionario("marcos.fitdance@academia.com", "marcos.danca", "ritmo2026", "Marcos Vinícius", "Vila das Flores, 22 - Diamantina", "***.678.901-**", "(38) 96666-6666"));
        Sala.salas[3].arrayProfessores.add(new Funcionario("camila.dance@academia.com", "camila.danca", "dance123", "Camila Souza", "Praça Central, 5 - Milho Verde", "***.555.666-**", "(38) 93333-1111"));
    }

    /**
     * Retorna a capacidade da sala.
     *
     * @return a capacidade da sala
     */
    public int getCapacidade() {
        return capacidade;
    }
    
    
   
    /**
     * Procura uma sala pelo nome.
     *
     * @param nomeSala nome da sala (pilates, musculação, spinning ou fit dance)
     * @return a sala encontrada, ou null
     */
    public static Sala getSalas(String nomeSala) {
      for (Sala s : Sala.salas) {
          if (s.getNome().equals(nomeSala)) {
              return s; 
          }
      }
      System.out.println("Sala não encontrada");
      return null;
  }

    /**
     * Retorna o nome.
     *
     * @return o nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * Retorna o preco da diaria.
     *
     * @return o preco da diaria
     */
    public double getDiaria() {
        return diaria;
    }

    /**
     * Altera o preco da diaria.
     *
     * @param diaria novo valor de preco da diaria
     */
    public void setDiaria(double diaria) {
        this.diaria = diaria;
    }

    /**
     * Retorna o preco da mensalidade.
     *
     * @return o preco da mensalidade
     */
    public double getMensal() {
        return mensal;
    }

    /**
     * Altera o preco da mensalidade.
     *
     * @param mensal novo valor de preco da mensalidade
     */
    public void setMensal(double mensal) {
        this.mensal = mensal;
    }

    

    /**
     * Retorna a lista de instrutores da sala.
     *
     * @return a lista de instrutores da sala
     */
    public ArrayList<Funcionario> getArrayProfessores() {
        return arrayProfessores;
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "Sala{" + "nome=" + nome + ", diaria=" + diaria + ", mensal=" + mensal + ", capacidade=" + capacidade + ", arrayProfessores=" + arrayProfessores + '}';
    }

   

   
    
    
}