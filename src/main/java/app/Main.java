package app;

import Academia.*;
import Comparators.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import lojinha.*;

/**
 * Testes do sistema da academia, separados por questao (2.1 a 2.21).
 * Login inicial do administrador: usuario "admin", senha "admin123".
 * Observacao sobre as datas: os agendamentos sao criados a partir da data
 * de HOJE (LocalDate.now()), para que os testes funcionem em qualquer dia.
 *
 * @author mathe
 */
public class Main {

    /**
     * Construtor padrao (a classe so tem o metodo main).
     */
    public Main() {
    }

    /**
     * Numero de cartao usado nos testes (so os 4 ultimos digitos sao guardados).
     */
    private static final String CARTAO = "5555444433331234";

    /**
     * Cria um agendamento a partir de uma data (LocalDate), so para nao repetir
     * ano, mes e dia em todas as chamadas.
     *
     * @param sala sala da aula
     * @param c cliente
     * @param plano plano (diaria ou mensal)
     * @param data data da aula
     * @param hora hora
     * @return o agendamento criado (ainda nao adicionado ao sistema)
     */
    private static Agendamento novoAgendamento(String sala, Cliente c, Plano plano, LocalDate data, int hora) {
        return new Agendamento(sala, c, plano, data.getYear(), data.getMonthValue(), data.getDayOfMonth(), hora, 0, CARTAO);
    }

    /**
     * Simula um agendamento para HOJE que ja foi confirmado dias antes.
     * Pelas regras, a confirmacao so pode ser feita ate 5 dias antes da aula,
     * entao numa unica execucao nao da para confirmar e entrar no mesmo dia.
     * Por isso fazemos aqui o mesmo que a confirmacao faz, sem a checagem do
     * prazo: marca como confirmado, cobra no caixa e emite o extrato.
     *
     * @param s sistema
     * @param sala sala da aula
     * @param c cliente
     * @param plano plano (diaria ou mensal)
     * @param hora hora
     * @return o agendamento criado
     */
    private static Agendamento agendamentoConfirmadoHoje(Sistema s, String sala, Cliente c, Plano plano, int hora) {
        Agendamento ag = novoAgendamento(sala, c, plano, LocalDate.now(), hora);
        s.adicionarAgendamento(ag);
        ag.setPreliminar(false);
        Caixa.registrarEntrada(plano.getNome() + " - " + sala, ag.getValor(), plano.getNome(), c.getId());
        ExtratoPlanos.registrar(new VendaPlano(ag));
        return ag;
    }

    /**
     * Imprime o titulo de uma questao.
     *
     * @param texto texto do titulo
     */
    private static void titulo(String texto) {
        System.out.println("\n##################################################");
        System.out.println("# " + texto);
        System.out.println("##################################################");
    }

    /**
     * Executa os testes de todas as questoes, em ordem.
     *
     * @param args argumentos da linha de comando (nao usados)
     */
    public static void main(String[] args) {

        // as 4 salas sao criadas uma vez, de forma estatica (questao 2.5)
        Sala.criarSalas();
        Sistema sistema = new Sistema();
        LocalDate hoje = LocalDate.now();

        // Questao 2.1
        
            // Implementar todas as classes com base no diagrama de classes.
            // Todas classes foram implementadas
        

        // Questao 2.2
        {
            // O sistema sera utilizado pelos colaboradores e pelo administrador.
            titulo("Questao 2.2 - Colaborador x Administrador");

            // sem login, nada funciona
            sistema.printarClientes();

            // administrador cadastra um colaborador (se ja existir, o sistema avisa)
            sistema.login("admin", "admin123");
            Funcionario recepcao = new Funcionario("recepcao@academia.com", "recepcao", "rec123",
                    "Rita Recepcao", "Rua do Rosario, 10 - Milho Verde", "333.333.333-33", "(38) 93333-3333");
            sistema.adicionarFuncionario(recepcao);
            sistema.logout();

            // colaborador: acessa clientes, mas NAO acessa despesas nem balanco
            System.out.println("-- login do colaborador --");
            sistema.login("recepcao", "rec123");
            System.out.println("E administrador? " + sistema.isAdmin());
            sistema.lancarDespesa("Tentativa do colaborador", 50);
            sistema.gerarBalancoMensal(hoje.getYear(), hoje.getMonthValue());
            sistema.logout();

            // senha errada
            sistema.login("recepcao", "senhaErrada");

            // administrador: acesso total
            System.out.println("-- login do administrador --");
            sistema.login("admin", "admin123");
            System.out.println("E administrador? " + sistema.isAdmin());
            // o administrador continua logado nas proximas questoes
        }

        // Questao 2.3
        {
            // Sobrescrever o metodo toString() de todas as classes.
            // Todos sobreescritos, exceto utilitários
        }

        // Questao 2.4
        {
            // Utilizar super nos construtores das subclasses.
            // Todos implementados
        }

        // Questao 2.5
        {
            // Armazenar de forma ESTATICA as informacoes das 4 salas.
            // Armazenado
        }

        // Questao 2.6
        {
            // Cadastrar colaboradores, alterar ou editar seus atributos.
            titulo("Questao 2.6 - Colaboradores");
            Funcionario novo = new Funcionario("temp@academia.com", "temp.2026", "temp123",
                    "Colaborador Temporario", "Rua F, 6", "666.777.888-99", "(38) 97777-0000");
            sistema.adicionarFuncionario(novo);
            sistema.editarNomeFuncionario(novo.getId(), "Colaborador Editado");
            sistema.editarEmailFuncionario(novo.getId(), "editado@academia.com");
            sistema.editarTelefoneFuncionario(novo.getId(), "(38) 97777-1111");
            sistema.editarEnderecoFuncionario(novo.getId(), "Rua G, 7");
            sistema.editarCpfFuncionario(novo.getId(), "666.777.888-00");
            sistema.printarFuncionarios();

            // um segundo administrador, para testar a alteracao de senha de administrador
            Funcionario gerente = new Funcionario("gerente@academia.com", "gerente.2026", "ger123",
                    "Gerente Teste", "Rua H, 8", "777.888.999-00", "(38) 98888-0000");
            gerente.setIsAdm(true);
            sistema.adicionarFuncionario(gerente);
            sistema.alterarSenhaAdministrador(gerente.getId(), "novaSenha456");

            // remove os dois para nao acumular a cada execucao
            sistema.removerFuncionario(novo.getId());
            sistema.removerFuncionario(gerente.getId());
        }

        // Questao 2.7
        {
            // Cadastrar, alterar ou excluir clientes.
            titulo("Questao 2.7 - Clientes");
            Cliente c = new Cliente("Cliente 2.7", "Rua I, 9", "888.999.000-11", "(38) 99999-0000", "cliente27@mail.com");
            sistema.adicionarCliente(c);
            System.out.println("ID definido para o cliente: " + c.getId());
            sistema.editarNomeCliente(c.getId(), "Cliente 2.7 Editado");
            sistema.editarEmailCliente(c.getId(), "editado27@mail.com");
            sistema.editarTelefoneCliente(c.getId(), "(38) 99999-1111");
            sistema.editarEnderecoCliente(c.getId(), "Rua J, 10");
            sistema.editarCpfCliente(c.getId(), "888.999.000-22");
            sistema.removerCliente(c.getId());
            sistema.removerCliente("id-que-nao-existe");
        }

        // Questao 2.8
        {
            // Verificar e imprimir vendas de diarias e mensalidades e dados dos clientes.
            titulo("Questao 2.8 - Vendas de diarias/mensalidades e dados dos clientes");
            Cliente c = new Cliente("Cliente 2.8", "Rua K, 11", "123.123.123-12", "(38) 91212-1212", "cliente28@mail.com");
            sistema.adicionarCliente(c);
            Agendamento mensal = novoAgendamento("musculação", c, new PlanoMensal(), hoje.plusDays(10), 7);
            Agendamento diaria = novoAgendamento("spinning", c, new PlanoDiaria(), hoje.plusDays(12), 7);
            sistema.adicionarAgendamento(mensal);
            sistema.adicionarAgendamento(diaria);
            sistema.confirmarAgendamento(mensal.getId());
            sistema.confirmarAgendamento(diaria.getId());

            System.out.println("-- relatorio de vendas do dia --");
            sistema.relatorioVendasDia(hoje.getYear(), hoje.getMonthValue(), hoje.getDayOfMonth());
            System.out.println("-- relatorio de vendas do mes --");
            sistema.relatorioVendasMes(hoje.getYear(), hoje.getMonthValue());
            System.out.println("-- dados dos clientes --");
            sistema.printarClientes();
        }

        // Questao 2.9
        {
            // Reservas, acoes da catraca e clientes salvos de forma DINAMICA (ArrayList).
            titulo("Questao 2.9 - Armazenamento dinamico e catraca");
            int antes = InterfaceGerenciarAgendamentos.arrayAgendamento.size();
            Cliente c = new Cliente("Cliente 2.9", "Rua L, 12", "234.234.234-23", "(38) 92323-2323", "cliente29@mail.com");
            sistema.adicionarCliente(c);
            agendamentoConfirmadoHoje(sistema, "fit dance", c, new PlanoDiaria(), 20);
            System.out.println("Agendamentos antes: " + antes + " | depois: " + InterfaceGerenciarAgendamentos.arrayAgendamento.size());

            // acoes da catraca externa (automaticas, nao exigem login)
            sistema.catracaEntrada(c.getId());
            sistema.pessoasNaAcademia();
            sistema.catracaSaida(c.getId());

            // relatorios da catraca: diario, mensal e anual
            sistema.relatorioCatracaDiario(hoje.getYear(), hoje.getMonthValue(), hoje.getDayOfMonth());
            sistema.relatorioCatracaMensal(hoje.getYear(), hoje.getMonthValue());
            sistema.relatorioCatracaAnual(hoje.getYear());
        }

        // Questao 2.10
        {
            // Cada venda gera um extrato impresso e salvo com os dados do cliente.
            titulo("Questao 2.10 - Extrato de cada venda");
            Cliente c = new Cliente("Cliente 2.10", "Rua M, 13", "345.345.345-34", "(38) 93434-3434", "cliente210@mail.com");
            sistema.adicionarCliente(c);
            Agendamento ag = novoAgendamento("pilates", c, new PlanoDiaria(), hoje.plusDays(8), 10);
            sistema.adicionarAgendamento(ag);
            // ao confirmar, o extrato e impresso e salvo em ExtratoPlanos.json
            sistema.confirmarAgendamento(ag.getId());

            // venda da lojinha: o recibo e impresso e salvo em ExtratoLojinha.json
            sistema.adicionarProdutoEstoque(5, 4);   // repoe estoque para o teste
            PedidoLojinha pedido = sistema.criarPedido(c);
            sistema.adicionarItensNoPedido(pedido, 4, 1);
            sistema.concluirPedido(pedido);

            System.out.println("-- extratos salvos deste cliente --");
            sistema.exibirExtratoCliente(c.getId());
        }

        // Questao 2.11
        {
            // Duas variaveis static que contam as instancias de Cliente:
            //   a) private static + get (countClient)
            //   b) protected static     (CountClientProtec)
            titulo("Questao 2.11 - Contadores de instancias de Cliente");
            int antes = Cliente.getCountClient();
            new Cliente("Contador 1", "Rua N", "456.456.456-45", "(38) 9", "cont1@mail.com");
            new Cliente("Contador 2", "Rua N", "456.456.456-46", "(38) 9", "cont2@mail.com");
            System.out.println("a) private static (via getCountClient): antes " + antes + ", depois " + Cliente.getCountClient());

            // b) Cliente.CountClientProtec NAO pode ser usado aqui: o Main esta no
            //    pacote "app", e protected so libera acesso para o mesmo pacote
            //    (Academia) e para subclasses. A linha abaixo nao compilaria:
            //    System.out.println(Cliente.CountClientProtec);
            System.out.println("b) protected static: acessivel so no pacote Academia e em subclasses de Cliente");

            /*
             * c) VANTAGENS E DESVANTAGENS
             *
             * ESTRATEGIA A: private static + get (e set)
             *   Vantagens:
             *   - Encapsulamento: nenhuma outra classe altera o valor diretamente;
             *     o acesso passa pelos metodos.
             *   - Da para validar a alteracao (ex.: nao aceitar valor negativo).
             *   - Se a forma de contar mudar, so a classe Cliente muda.
             *   Desvantagens:
             *   - Mais codigo (metodos get/set).
             *   - Um set publico permitiria alterar a contagem de fora; por isso,
             *     neste projeto, o contador so muda no construtor.
             *   - Menor desempenho e maior segurança
             *
             * ESTRATEGIA B: protected static
             *   Vantagens:
             *   - Mais simples: e so usar Cliente.CountClientProtec.
             *   - Subclasses de Cliente usam o atributo direto, sem metodos.
             *   Desvantagens:
             *   - Em Java, protected tambem libera acesso para TODAS as classes do
             *     mesmo pacote (Academia): o Sistema, o Caixa etc. poderiam fazer
             *     CountClientProtec = 0 e estragar a contagem.
             *   - Nao ha validacao.
             *   - Quem usa o atributo direto depende do nome e do tipo dele.
             *   - Mais desempenho e menos segurança
             
             */
        }

        // Questao 2.12
        {
            // Metodo de classe do Sistema que retorna quantos Clientes e Produtos foram criados.
            titulo("Questao 2.12 - Metodos de classe do Sistema");
            System.out.print("Clientes criados: ");
            Sistema.returnCountClientes();
            System.out.print("Produtos criados: ");
            Sistema.returnCountProduto();
        }

        // Questao 2.13
        {
            // Interface Comparator para Agendamento e Cliente, por atributos diferentes.
            titulo("Questao 2.13 - Comparators de Agendamento e Cliente");

            // ----- Agendamento: por data e por valor -----
            Cliente c = new Cliente("Cliente 2.13", "Rua O, 14", "567.567.567-56", "(38) 95656-5656", "cliente213@mail.com");
            ArrayList<Agendamento> ags = new ArrayList<>();
            ags.add(novoAgendamento("spinning", c, new PlanoDiaria(), hoje.plusDays(20), 18));
            ags.add(novoAgendamento("pilates", c, new PlanoMensal(), hoje.plusDays(6), 8));
            ags.add(novoAgendamento("musculação", c, new PlanoDiaria(), hoje.plusDays(15), 6));

            Collections.sort(ags, new ComparadorAgendamentoData());
            System.out.println("Agendamentos por DATA:");
            for (Agendamento a : ags) {
                System.out.println("  " + a.getDataAgendada() + " | " + a.getSala().getNome() + " | R$ " + a.getValor());
            }
            Collections.sort(ags, new ComparadorAgendamentoValor());
            System.out.println("Agendamentos por VALOR:");
            for (Agendamento a : ags) {
                System.out.println("  R$ " + a.getValor() + " | " + a.getSala().getNome() + " | " + a.getDataAgendada());
            }

            // ----- Cliente: compare direto entre dois clientes -----
            Cliente ana = new Cliente("Ana", "Rua", "1", "1", "zeta@mail.com");
            Cliente bia = new Cliente("Bia", "Rua", "2", "2", "alfa@mail.com");
            System.out.println("compare por nome (Ana x Bia): " + new ComparadorClienteNome().compare(ana, bia) + "  -> negativo: Ana vem antes");
            System.out.println("compare por email (Ana x Bia): " + new ComparadorClienteEmail().compare(ana, bia) + "  -> positivo: Bia vem antes");
            System.out.println("compare de um cliente com ele mesmo: " + new ComparadorClienteNome().compare(ana, ana) + "  -> zero: iguais");
            // a ordenacao de listas de clientes esta na questao 2.19
        }

        // Questao 2.14
        {
            // Salvar e recuperar as informacoes em arquivos JSON.
            // Feito GerenciarJson
        }

        // Questao 2.15
        {
            // Gerar o JavaDoc do projeto.
            // Feito
        }



        // lista de clientes usada nas questoes 2.18, 2.19 e 2.20
        ArrayList<Cliente> listaClientes = new ArrayList<>();

        // Questao 2.18
        {
            // Iterator para a ArrayList de clientes: while(iterator.hasNext()).
            titulo("Questao 2.18 - Iterator e foreach");
            listaClientes.add(new Cliente("Carla Dias", "Rua P, 1", "300.000.000-03", "(38) 90000-0003", "carla@mail.com"));
            listaClientes.add(new Cliente("Ana Souza", "Rua P, 2", "100.000.000-01", "(38) 90000-0001", "zana@mail.com"));
            listaClientes.add(new Cliente("Bruno Lima", "Rua P, 3", "200.000.000-02", "(38) 90000-0002", "bruno@mail.com"));
            listaClientes.add(new Cliente("Eduarda Reis", "Rua P, 4", "500.000.000-05", "(38) 90000-0005", "aeduarda@mail.com"));
            listaClientes.add(new Cliente("Diego Alves", "Rua P, 5", "400.000.000-04", "(38) 90000-0004", "diego@mail.com"));

            System.out.println("-- percorrendo com o nosso iterator --");
            IteratorLista<Cliente> iterator = new IteratorLista<>(listaClientes);
            while (iterator.hasNext()) {
                System.out.println(iterator.next());
            }

            System.out.println("-- percorrendo com o foreach --");
            for (Cliente c : listaClientes) {
                System.out.println(c);
            }

            /*
             * COMO O ITERATOR FUNCIONA
             * O IteratorLista guarda a lista e uma posicao (comeca em 0).
             * - hasNext() pergunta se a proxima posicao ainda esta dentro da lista
             *   (posicao < lista.size()).
             * - next() devolve o elemento da posicao atual e avanca uma casa.
             * O while repete enquanto hasNext() for true; quando a posicao chega
             * ao tamanho da lista, hasNext() devolve false e o laco termina.
             * Quem usa o iterator nao precisa saber como a lista e guardada.
             *
             * RELACAO COM O FOREACH
            
             * O foreach usa exatamente hasNext() e next() por baixo dos
             * panos. Por isso ele so funciona com arrays e com classes que
             * implementam Iterable (como a ArrayList).
             */
        }

        // Questao 2.19
        {
            // Testes do comparator e Collections.sort com dois parametros diferentes.
            titulo("Questao 2.19 - Collections.sort com dois comparators");

            Collections.sort(listaClientes, new ComparadorClienteNome());
            System.out.println("-- ordenado por NOME --");
            IteratorLista<Cliente> it1 = new IteratorLista<>(listaClientes);
            while (it1.hasNext()) {
                Cliente c = it1.next();
                System.out.println("  " + c.getNome() + " | " + c.getEmail());
            }

            Collections.sort(listaClientes, new ComparadorClienteEmail());
            System.out.println("-- ordenado por E-MAIL --");
            IteratorLista<Cliente> it2 = new IteratorLista<>(listaClientes);
            while (it2.hasNext()) {
                Cliente c = it2.next();
                System.out.println("  " + c.getEmail() + " | " + c.getNome());
            }
            // a mesma lista ficou em ordens diferentes: so o comparator mudou
        }

        // Questao 2.20
        {
            // Metodo encontrar (iterator + comparator) x Collections.binarySearch.
            titulo("Questao 2.20 - encontrar x binarySearch");

            // os clientes da questao 2.18 sao cadastrados no sistema para o encontrar
            GerenciarClientes gerenciador = new GerenciarClientes();
            for (Cliente c : listaClientes) {
                gerenciador.adicionarCliente(c);
            }

            ComparadorClienteEmail porEmail = new ComparadorClienteEmail();
            Cliente procurado = new Cliente();   // cliente "chave": so o e-mail importa
            procurado.setEmail("bruno@mail.com");

            // 1) nosso metodo: busca linear com IteratorLista + comparator
            Cliente achado = gerenciador.encontrar(procurado, porEmail);
            System.out.println("encontrar (bruno@mail.com): " + (achado != null ? achado.getNome() : "nao achou"));

            procurado.setEmail("ninguem@mail.com");
            achado = gerenciador.encontrar(procurado, porEmail);
            System.out.println("encontrar (ninguem@mail.com): " + (achado != null ? achado.getNome() : "nao achou"));

            // 2) binarySearch do Java: a lista PRECISA estar ordenada pelo mesmo comparator
            Collections.sort(listaClientes, porEmail);
            procurado.setEmail("bruno@mail.com");
            int pos = Collections.binarySearch(listaClientes, procurado, porEmail);
            System.out.println("binarySearch (bruno@mail.com): posicao " + pos + " -> " + listaClientes.get(pos).getNome());

            procurado.setEmail("ninguem@mail.com");
            pos = Collections.binarySearch(listaClientes, procurado, porEmail);
            System.out.println("binarySearch (ninguem@mail.com): " + pos + " (negativo = nao achou)");

            // 3) binarySearch com a lista FORA de ordem pelo e-mail
            Collections.sort(listaClientes, new ComparadorClienteNome());
            procurado.setEmail("aeduarda@mail.com");
            pos = Collections.binarySearch(listaClientes, procurado, porEmail);
            System.out.println("binarySearch com lista ordenada por NOME (errado): " + pos
                    + "  | encontrar: " + gerenciador.encontrar(procurado, porEmail).getNome());

            /*
             * COMPARACAO
             * - encontrar (nosso): busca LINEAR. Percorre a lista do inicio ao
             *   fim com o IteratorLista e usa o comparator para ver se achou
             *   (compare == 0). Funciona com a lista em qualquer ordem.
             *   Custo: O(n) - no pior caso olha todos os elementos.
             *   Devolve o proprio Cliente, ou null se nao achar.
             *
             * - Collections.binarySearch: busca BINARIA. Compara com o elemento
             *   do meio e descarta metade da lista a cada passo.
             *   Custo: O(log n) - bem mais rapido em listas grandes.
             *   Exige a lista ORDENADA pelo mesmo comparator; senao o resultado
             *   e imprevisivel (como no teste 3 acima).
             *   Devolve a POSICAO do elemento, ou um numero negativo se nao achar.
             */
        }

        // Questao 2.21
        {
            // Teste de cenarios: atendimento de 10 clientes, cada um com um fluxo diferente.
            titulo("Questao 2.21 - Teste de cenarios (10 clientes)");

            // estoque reposto para os testes da lojinha
            sistema.adicionarProdutoEstoque(10, 1);   // Luva de Musculacao
            sistema.adicionarProdutoEstoque(10, 3);   // Garrafa Termica
            sistema.adicionarProdutoEstoque(10, 10);  // Shake de Whey
            sistema.exibirEstoque(1);

            // ---------------------------------------------------------------
            // CLIENTE 1 - Turista: diaria hoje, entra e sai pela catraca,
            // compra na lojinha e recebe a nota fiscal
            // ---------------------------------------------------------------
            System.out.println("\n===== Cliente 1: diaria + catraca + lojinha =====");
            Cliente c1 = new Cliente("Alice Turista", "Belo Horizonte - MG", "101.101.101-10", "(31) 91010-1010", "alice@mail.com");
            sistema.adicionarCliente(c1);
            agendamentoConfirmadoHoje(sistema, "musculação", c1, new PlanoDiaria(), 9);
            sistema.catracaEntrada(c1.getId());
            PedidoLojinha p1 = sistema.criarPedido(c1);
            sistema.adicionarItensNoPedido(p1, 10, 2);   // 2 shakes
            sistema.concluirPedido(p1);
            sistema.catracaSaida(c1.getId());
            sistema.emitirNotaFiscal(c1);

            // ---------------------------------------------------------------
            // CLIENTE 2 - Morador: mensalidade agendada para daqui a 10 dias e
            // confirmada (cartao debitado, extrato emitido)
            // ---------------------------------------------------------------
            System.out.println("\n===== Cliente 2: mensalidade confirmada =====");
            Cliente c2 = new Cliente("Bernardo Morador", "Milho Verde - MG", "202.202.202-20", "(38) 92020-2020", "bernardo@mail.com");
            sistema.adicionarCliente(c2);
            Agendamento a2 = novoAgendamento("pilates", c2, new PlanoMensal(), hoje.plusDays(10), 7);
            sistema.adicionarAgendamento(a2);
            sistema.confirmarAgendamento(a2.getId());
            sistema.confirmarAgendamento(a2.getId());   // segunda confirmacao: recusada
            sistema.emitirNotaFiscal(c2);

            // ---------------------------------------------------------------
            // CLIENTE 3 - Nao confirmou: agendamento para daqui a 2 dias fica
            // preliminar, nao pode mais ser confirmado e e cancelado automaticamente
            // ---------------------------------------------------------------
            System.out.println("\n===== Cliente 3: nao confirmou (cancelamento automatico) =====");
            Cliente c3 = new Cliente("Clara Indecisa", "Diamantina - MG", "303.303.303-30", "(38) 93030-3030", "clara@mail.com");
            sistema.adicionarCliente(c3);
            Agendamento a3 = novoAgendamento("fit dance", c3, new PlanoDiaria(), hoje.plusDays(2), 19);
            sistema.adicionarAgendamento(a3);
            sistema.confirmarAgendamento(a3.getId());   // prazo de 5 dias ja passou
            sistema.cancelarAgendamentosVencidos();     // acao automatica do sistema
            sistema.listarAgendamentosDoCliente(c3.getId());
            sistema.emitirNotaFiscal(c3);

            // ---------------------------------------------------------------
            // CLIENTE 4 - Desistiu depois de confirmar: mensalidade confirmada e
            // cancelada com mais de 3 dias de antecedencia -> reembolso de 50%
            // ---------------------------------------------------------------
            System.out.println("\n===== Cliente 4: desistencia com reembolso de 50% =====");
            Cliente c4 = new Cliente("Daniel Desistente", "Serro - MG", "404.404.404-40", "(38) 94040-4040", "daniel@mail.com");
            sistema.adicionarCliente(c4);
            Agendamento a4 = novoAgendamento("spinning", c4, new PlanoMensal(), hoje.plusDays(9), 18);
            sistema.adicionarAgendamento(a4);
            sistema.confirmarAgendamento(a4.getId());
            sistema.cancelarAgendamento(a4.getId());
            sistema.emitirNotaFiscal(c4);

            // ---------------------------------------------------------------
            // CLIENTE 5 - Barrada na catraca sem agendamento; depois agenda,
            // entra, tenta comprar mais do que o estoque, ajusta e compra
            // ---------------------------------------------------------------
            System.out.println("\n===== Cliente 5: catraca negada + estoque insuficiente =====");
            Cliente c5 = new Cliente("Elisa Apressada", "Milho Verde - MG", "505.505.505-50", "(38) 95050-5050", "elisa@mail.com");
            sistema.adicionarCliente(c5);
            sistema.catracaEntrada(c5.getId());   // sem agendamento: acesso negado
            agendamentoConfirmadoHoje(sistema, "spinning", c5, new PlanoDiaria(), 10);
            sistema.catracaEntrada(c5.getId());
            sistema.catracaEntrada(c5.getId());   // ja esta dentro
            PedidoLojinha p5 = sistema.criarPedido(c5);
            sistema.adicionarItensNoPedido(p5, 3, 999);   // mais do que o estoque
            sistema.adicionarItensNoPedido(p5, 3, 1);
            sistema.concluirPedido(p5);
            sistema.catracaSaida(c5.getId());
            sistema.emitirNotaFiscal(c5);

            // ---------------------------------------------------------------
            // CLIENTE 6 - So lojinha: monta um pedido, remove itens, cancela o
            // pedido; depois faz um novo pedido e conclui
            // ---------------------------------------------------------------
            System.out.println("\n===== Cliente 6: so lojinha (pedido cancelado e novo pedido) =====");
            Cliente c6 = new Cliente("Fabio Comprador", "Diamantina - MG", "606.606.606-60", "(38) 96060-6060", "fabio@mail.com");
            sistema.adicionarCliente(c6);
            PedidoLojinha p6 = sistema.criarPedido(c6);
            sistema.adicionarItensNoPedido(p6, 1, 2);
            sistema.adicionarItensNoPedido(p6, 3, 1);
            sistema.removerQuantidadeItensPedido(p6, 1, 1);   // fica 1 luva
            sistema.removerItemPedido(p6, 3);                  // tira a garrafa
            sistema.cancelarPedido(p6);
            sistema.concluirPedido(p6);                        // pedido vazio: recusado
            PedidoLojinha p6b = sistema.criarPedido(c6);
            sistema.adicionarItensNoPedido(p6b, 1, 1);
            sistema.concluirPedido(p6b);
            sistema.emitirNotaFiscal(c6);

            // ---------------------------------------------------------------
            // CLIENTE 7 - Data invalida: tenta agendar no passado, reagenda
            // para o futuro e confirma
            // ---------------------------------------------------------------
            System.out.println("\n===== Cliente 7: agendamento no passado e reagendamento =====");
            Cliente c7 = new Cliente("Gabriela Atrasada", "Serro - MG", "707.707.707-70", "(38) 97070-7070", "gabriela@mail.com");
            sistema.adicionarCliente(c7);
            Agendamento a7errado = novoAgendamento("pilates", c7, new PlanoDiaria(), hoje.minusDays(3), 8);
            sistema.adicionarAgendamento(a7errado);   // data ja passou: recusado
            Agendamento a7 = novoAgendamento("pilates", c7, new PlanoDiaria(), hoje.plusDays(7), 8);
            sistema.adicionarAgendamento(a7);
            sistema.confirmarAgendamento(a7.getId());
            sistema.emitirNotaFiscal(c7);

            // ---------------------------------------------------------------
            // CLIENTE 8 - Duas aulas: uma confirmada e uma preliminar; cancela a
            // preliminar (sem cobranca) e depois CANCELA A MATRICULA
            // ---------------------------------------------------------------
            System.out.println("\n===== Cliente 8: duas aulas + cancelamento de matricula =====");
            Cliente c8 = new Cliente("Heitor Mudanca", "Milho Verde - MG", "808.808.808-80", "(38) 98080-8080", "heitor@mail.com");
            sistema.adicionarCliente(c8);
            Agendamento a8a = novoAgendamento("musculação", c8, new PlanoMensal(), hoje.plusDays(11), 17);
            Agendamento a8b = novoAgendamento("fit dance", c8, new PlanoDiaria(), hoje.plusDays(13), 17);
            sistema.adicionarAgendamento(a8a);
            sistema.adicionarAgendamento(a8b);
            sistema.confirmarAgendamento(a8a.getId());
            sistema.cancelarAgendamento(a8b.getId());   // preliminar: sem reembolso
            // cancelamento da matricula: cancela o que restou, emite a nota e remove o cadastro
            sistema.cancelarAgendamento(a8a.getId());   // confirmado: reembolso de 50%
            sistema.emitirNotaFiscal(c8);
            sistema.removerCliente(c8.getId());
            System.out.println("Matricula de " + c8.getNome() + " cancelada.");

            // ---------------------------------------------------------------
            // CLIENTE 9 - Atualiza o cadastro, faz diaria hoje, entra e continua
            // dentro da academia no fim do dia
            // ---------------------------------------------------------------
            System.out.println("\n===== Cliente 9: atualiza cadastro e fica na academia =====");
            Cliente c9 = new Cliente("Isabela Treino", "Milho Verde - MG", "909.909.909-90", "(38) 99090-9090", "isabela@mail.com");
            sistema.adicionarCliente(c9);
            sistema.editarTelefoneCliente(c9.getId(), "(38) 99090-0000");
            sistema.editarEmailCliente(c9.getId(), "isabela.treino@mail.com");
            agendamentoConfirmadoHoje(sistema, "pilates", c9, new PlanoDiaria(), 21);
            sistema.catracaEntrada(c9.getId());
            sistema.pessoasNaAcademia();
            sistema.emitirNotaFiscal(c9);

            // ---------------------------------------------------------------
            // CLIENTE 10 - Mensalidade confirmada, compra na lojinha e depois
            // CANCELA A MATRICULA (reembolso de 50% da mensalidade)
            // ---------------------------------------------------------------
            System.out.println("\n===== Cliente 10: mensal + lojinha + cancelamento de matricula =====");
            Cliente c10 = new Cliente("Joao Viajante", "Sao Paulo - SP", "110.110.110-11", "(11) 91100-1100", "joao@mail.com");
            sistema.adicionarCliente(c10);
            Agendamento a10 = novoAgendamento("spinning", c10, new PlanoMensal(), hoje.plusDays(14), 6);
            sistema.adicionarAgendamento(a10);
            sistema.confirmarAgendamento(a10.getId());
            PedidoLojinha p10 = sistema.criarPedido(c10);
            sistema.adicionarItensNoPedido(p10, 3, 1);
            sistema.adicionarItensNoPedido(p10, 10, 1);
            sistema.concluirPedido(p10);
            sistema.cancelarAgendamento(a10.getId());
            sistema.emitirNotaFiscal(c10);
            sistema.removerCliente(c10.getId());
            System.out.println("Matricula de " + c10.getNome() + " cancelada.");

            // ---------------------------------------------------------------
            // FECHAMENTO DO DIA (administrador)
            // ---------------------------------------------------------------
            System.out.println("\n===== Fechamento do dia =====");
            sistema.pessoasNaAcademia();
            sistema.relatorioCatracaDiario(hoje.getYear(), hoje.getMonthValue(), hoje.getDayOfMonth());
            sistema.relatorioVendasDia(hoje.getYear(), hoje.getMonthValue(), hoje.getDayOfMonth());
            sistema.exibirPendentes();
            sistema.exibirExtratoLojinha();
            sistema.exibirExtratoPlanos();
            sistema.lancarDespesa("Limpeza das salas", 150);
            sistema.lancarDespesa("Salario dos instrutores", 1200);
            sistema.lancarDespesa("Material de uso diario", 80);
            sistema.exibirDespesas();
            sistema.gerarBalancoMensal(hoje.getYear(), hoje.getMonthValue());
            sistema.catracaSaida(c9.getId());   // ultima cliente sai
            sistema.logout();
        }
    }
}