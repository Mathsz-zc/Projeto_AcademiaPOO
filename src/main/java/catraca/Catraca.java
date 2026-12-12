/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package catraca;
import Academia.Agendamento;
import Academia.Cliente;
import Academia.GerenciarJson;
import Academia.InterfaceGerenciarAgendamentos;
import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Recebe as acoes da catraca externa (entrada e saida de clientes), guarda tudo
 * no arquivo Catraca.json e gera os relatorios diario, mensal e anual.
 *
 * @author mathe
 */
public class Catraca {

    /**
     * Arquivo onde as marcacoes sao salvas.
     */
    private static final File file = new File("Catraca.json");
    /**
     * Lista de todas as passagens pela catraca, em ordem de tempo.
     */
    private static final ArrayList<MarcacaoCatraca> marcacoes = GerenciarJson.lerJson(Catraca.file, MarcacaoCatraca[].class);

    /**
     * Construtor privado: a classe so tem metodos estaticos.
     */
    private Catraca() {
    }

    // =====================================================
    // ACOES DA CATRACA EXTERNA
    // =====================================================
    /**
     * Cliente passou na catraca para entrar. So entra quem tem agendamento
     * confirmado valendo para hoje e ainda nao esta dentro.
     *
     * @param idCliente id do cliente
     * @return true se a entrada foi liberada
     */
    public static boolean registrarEntrada(String idCliente) {
        Cliente c = buscarClienteComAcessoHoje(idCliente);
        if (c == null) {
            System.out.println("Catraca: acesso negado (sem agendamento confirmado para hoje)");
            return false;
        }
        if (estaDentro(idCliente)) {
            System.out.println("Catraca: " + c.getNome() + " ja esta dentro da academia");
            return false;
        }
        Catraca.marcacoes.add(new MarcacaoCatraca(idCliente, c.getNome(), MarcacaoCatraca.ENTRADA));
        GerenciarJson.escreverJson(Catraca.marcacoes, Catraca.file);
        System.out.println("Catraca: entrada de " + c.getNome());
        return true;
    }

    /**
     * Cliente passou na catraca para sair. So sai quem esta dentro.
     *
     * @param idCliente id do cliente
     * @return true se a saida foi registrada
     */
    public static boolean registrarSaida(String idCliente) {
        if (!estaDentro(idCliente)) {
            System.out.println("Catraca: esse cliente nao esta dentro da academia");
            return false;
        }
        String nome = ultimaMarcacao(idCliente).getNomeCliente();
        Catraca.marcacoes.add(new MarcacaoCatraca(idCliente, nome, MarcacaoCatraca.SAIDA));
        GerenciarJson.escreverJson(Catraca.marcacoes, Catraca.file);
        System.out.println("Catraca: saida de " + nome);
        return true;
    }

    // =====================================================
    // QUEM ESTA DENTRO
    // =====================================================
    /**
     * O cliente esta dentro se a ultima marcacao dele foi uma entrada.
     *
     * @param idCliente id do cliente
     * @return true se o cliente estiver na academia
     */
    public static boolean estaDentro(String idCliente) {
        MarcacaoCatraca ultima = ultimaMarcacao(idCliente);
        return ultima != null && ultima.getTipo().equals(MarcacaoCatraca.ENTRADA);
    }

    /**
     * Mostra e devolve quantas pessoas estao na academia agora.
     *
     * @return quantidade de pessoas dentro
     */
    public static int pessoasDentro() {
        ArrayList<String> jaContados = new ArrayList<>();
        System.out.println("===== PESSOAS NA ACADEMIA AGORA =====");
        for (MarcacaoCatraca m : Catraca.marcacoes) {
            String id = m.getIdCliente();
            if (!jaContados.contains(id) && estaDentro(id)) {
                jaContados.add(id);
                System.out.println("- " + m.getNomeCliente());
            }
        }
        System.out.println("Total: " + jaContados.size() + " pessoa(s)");
        return jaContados.size();
    }

    // =====================================================
    // RELATORIOS
    // =====================================================
    /**
     * Relatorio das passagens de um dia.
     *
     * @param ano ano
     * @param mes mes (1 a 12)
     * @param dia dia do mes
     */
    public static void relatorioDiario(int ano, int mes, int dia) {
        ArrayList<MarcacaoCatraca> lista = new ArrayList<>();
        for (MarcacaoCatraca m : Catraca.marcacoes) {
            LocalDate data = m.getDataHora().toLocalDate();
            if (data.getYear() == ano && data.getMonthValue() == mes && data.getDayOfMonth() == dia) {
                lista.add(m);
            }
        }
        imprimirRelatorio("CATRACA - DIA " + dia + "/" + mes + "/" + ano, lista);
    }

    /**
     * Relatorio das passagens de um mes.
     *
     * @param ano ano
     * @param mes mes (1 a 12)
     */
    public static void relatorioMensal(int ano, int mes) {
        ArrayList<MarcacaoCatraca> lista = new ArrayList<>();
        for (MarcacaoCatraca m : Catraca.marcacoes) {
            LocalDate data = m.getDataHora().toLocalDate();
            if (data.getYear() == ano && data.getMonthValue() == mes) {
                lista.add(m);
            }
        }
        imprimirRelatorio("CATRACA - MES " + mes + "/" + ano, lista);
    }

    /**
     * Relatorio das passagens de um ano.
     *
     * @param ano ano
     */
    public static void relatorioAnual(int ano) {
        ArrayList<MarcacaoCatraca> lista = new ArrayList<>();
        for (MarcacaoCatraca m : Catraca.marcacoes) {
            if (m.getDataHora().getYear() == ano) {
                lista.add(m);
            }
        }
        imprimirRelatorio("CATRACA - ANO " + ano, lista);
    }

    /**
     * Imprime as marcacoes e um resumo: entradas, saidas e clientes diferentes.
     *
     * @param titulo titulo do relatorio
     * @param lista lista a ser percorrida
     */
    private static void imprimirRelatorio(String titulo, ArrayList<MarcacaoCatraca> lista) {
        System.out.println("========== " + titulo + " ==========");
        if (lista.isEmpty()) {
            System.out.println("Nenhuma marcacao no periodo.");
            return;
        }

        int entradas = 0;
        int saidas = 0;
        ArrayList<String> clientesDiferentes = new ArrayList<>();

        for (MarcacaoCatraca m : lista) {
            System.out.println(m);
            if (m.getTipo().equals(MarcacaoCatraca.ENTRADA)) {
                entradas++;
            } else {
                saidas++;
            }
            if (!clientesDiferentes.contains(m.getIdCliente())) {
                clientesDiferentes.add(m.getIdCliente());
            }
        }

        System.out.println("--------------------------------------");
        System.out.println("Entradas: " + entradas);
        System.out.println("Saidas: " + saidas);
        System.out.println("Clientes diferentes: " + clientesDiferentes.size());
        System.out.println("======================================");
    }

    // =====================================================
    // AUXILIARES
    // =====================================================
    /**
     * Procura a marcacao mais recente de um cliente.
     *
     * @param idCliente id do cliente
     * @return a ultima marcacao, ou null se o cliente nunca passou
     */
    private static MarcacaoCatraca ultimaMarcacao(String idCliente) {
        MarcacaoCatraca ultima = null;
        for (MarcacaoCatraca m : Catraca.marcacoes) {
            if (m.getIdCliente().equals(idCliente)) {
                ultima = m;   // a lista esta em ordem de tempo, entao a ultima achada e a mais recente
            }
        }
        return ultima;
    }

    /**
     * Procura um agendamento CONFIRMADO do cliente que valha para hoje.
     * Devolve o cliente, ou null se ele nao pode entrar.
     *
     * @param idCliente id do cliente
     * @return o cliente, ou null se ele nao pode entrar
     */
    private static Cliente buscarClienteComAcessoHoje(String idCliente) {
        LocalDate hoje = LocalDate.now();
        for (Agendamento ag : InterfaceGerenciarAgendamentos.arrayAgendamento) {
            if (ag.getCliente().getId().equals(idCliente) && !ag.getPreliminar() && ag.cobre(hoje)) {
                return ag.getCliente();
            }
        }
        return null;
    }

    /**
     * Retorna a lista de marcacoes da catraca.
     *
     * @return a lista de marcacoes da catraca
     */
    public static ArrayList<MarcacaoCatraca> getMarcacoes() {
        return Catraca.marcacoes;
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "Catraca{marcacoes=" + Catraca.marcacoes.size() + '}';
    }
}