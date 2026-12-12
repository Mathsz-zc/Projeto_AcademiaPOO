/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Academia;
import java.util.Comparator;
import catraca.Catraca;
import java.util.ArrayList;
import lojinha.*;
/**
 * Fachada do sistema: e por ela que o main acessa todas as funcionalidades.
 * Confere o login antes de cada operacao e o perfil de administrador nas
 * operacoes financeiras.
 *
 * @author mathe
 */
public class Sistema {

    /**
     * Usuario do administrador criado na primeira execucao.
     */
    private static final String ADMIN_USUARIO = "admin";
    /**
     * Senha inicial do administrador criado na primeira execucao.
     */
    private static final String ADMIN_SENHA_INICIAL = "admin123";

    /**
     * Gerenciador de funcionarios.
     */
    private final GerenciarFuncionarios funcionarios = new GerenciarFuncionarios();
    /**
     * Controle de login e permissoes.
     */
    private final Autenticacao auth = new Autenticacao(funcionarios);
    /**
     * Gerenciador de clientes.
     */
    private final GerenciarClientes clientes = new GerenciarClientes();
    /**
     * Gerenciador de pedidos da lojinha.
     */
    private final GerenciarPedidoLojinha lojinha = new GerenciarPedidoLojinha();

    /**
     * Agendamentos (acessados pelo proxy, que confere as regras).
     */
    private final InterfaceGerenciarAgendamentos agendamentos = new GerenciarAgendamentoProxy();
    /**
     * Financeiro (acessado pelo proxy, que exige administrador).
     */
    private final InterfaceGerenciarFinanceiro financeiro = new GerenciarFinanceiroProxy(auth);

    /**
     * Cria a fachada e garante que exista um administrador para o primeiro login.
     * Troque a senha inicial com alterarSenhaAdministrador().
     */
    public Sistema() {
        if (funcionarios.buscarPorUsuario(ADMIN_USUARIO) == null) {
            Funcionario admin = new Funcionario("admin@academia.com", ADMIN_USUARIO, ADMIN_SENHA_INICIAL,
                    "Administrador", "Milho Verde", "***.000.000-**", "(38) 90000-0000");
            admin.setIsAdm(true);
            funcionarios.adicionarFuncionario(admin);
        }
        this.cancelarAgendamentosVencidos();
    }

    // =====================================================
    // SESSAO
    // =====================================================
    /**
     * Autentica o usuario. Nao exige login (e ele que cria a sessao).
     *
     * @param usuario nome de usuario
     * @param senha senha
     * @return true se o login deu certo
     */
    public boolean login(String usuario, String senha) {
        return auth.login(usuario, senha);
    }

    /** Encerra a sessao. */
    public void logout() {
        auth.logout();
    }

    /**
     * Indica se o usuario logado e administrador.
     *
     * @return true ou false
     */
    public boolean isAdmin() {
        return auth.isAdmin();
    }

    // =====================================================
    // CLIENTES (exige login)
    // =====================================================
    /**
     * Cadastra um cliente (exige login).
     *
     * @param c cliente
     */
    public void adicionarCliente(Cliente c) {
        if (auth.exigirLogin()) {
            clientes.adicionarCliente(c);
        }
    }

    /**
     * Remove um cliente (exige login).
     *
     * @param id id do cliente
     */
    public void removerCliente(String id) {
        if (auth.exigirLogin()) {
            clientes.removerCliente(id);
        }
    }

    /**
     * Altera o nome de um cliente (exige login).
     *
     * @param id id do cliente
     * @param nome novo nome
     */
    public void editarNomeCliente(String id, String nome) {
        if (auth.exigirLogin()) {
            clientes.editarNomeCliente(id, nome);
        }
    }

    /**
     * Altera o CPF de um cliente (exige login).
     *
     * @param id id do cliente
     * @param cpf novo CPF
     */
    public void editarCpfCliente(String id, String cpf) {
        if (auth.exigirLogin()) {
            clientes.editarCpfCliente(id, cpf);
        }
    }

    /**
     * Altera o endereco de um cliente (exige login).
     *
     * @param id id do cliente
     * @param endereco novo endereco
     */
    public void editarEnderecoCliente(String id, String endereco) {
        if (auth.exigirLogin()) {
            clientes.editarEndereçoCliente(id, endereco);
        }
    }

    /**
     * Altera o telefone de um cliente (exige login).
     *
     * @param id id do cliente
     * @param telefone novo telefone
     */
    public void editarTelefoneCliente(String id, String telefone) {
        if (auth.exigirLogin()) {
            clientes.editarTelefoneCliente(id, telefone);
        }
    }

    /**
     * Altera o e-mail de um cliente (exige login).
     *
     * @param id id do cliente
     * @param email novo e-mail
     */
    public void editarEmailCliente(String id, String email) {
        if (auth.exigirLogin()) {
            clientes.editarEmailCliente(id, email);
        }
    }

    /**
     * Imprime todos os clientes (exige login).
     */
    public void printarClientes() {
        if (auth.exigirLogin()) {
            clientes.printarClientes();
        }
    }

    // =====================================================
    // FUNCIONARIOS (exige ADMINISTRADOR)
    // Decisao de projeto: o enunciado so reserva ao administrador despesas e
    // balanco; aqui o cadastro de funcionarios tambem e restrito a ele.
    // Para liberar a colaboradores, troque exigirAdmin() por exigirLogin().
    // =====================================================
    /**
     * Cadastra um funcionario (exige administrador).
     *
     * @param f funcionario
     */
    public void adicionarFuncionario(Funcionario f) {
        if (auth.exigirAdmin()) {
            funcionarios.adicionarFuncionario(f);
        }
    }

    /**
     * Remove um funcionario (exige administrador).
     *
     * @param id id do funcionario
     */
    public void removerFuncionario(String id) {
        if (auth.exigirAdmin()) {
            funcionarios.removerFuncionario(id);
        }
    }

    /**
     * Altera o nome de um funcionario (exige administrador).
     *
     * @param id id do funcionario
     * @param nome novo nome
     */
    public void editarNomeFuncionario(String id, String nome) {
        if (auth.exigirAdmin()) {
            funcionarios.editarNomeFuncionario(id, nome);
        }
    }

    /**
     * Altera o CPF de um funcionario (exige administrador).
     *
     * @param id id do funcionario
     * @param cpf novo CPF
     */
    public void editarCpfFuncionario(String id, String cpf) {
        if (auth.exigirAdmin()) {
            funcionarios.editarCpfFuncionario(id, cpf);
        }
    }

    /**
     * Altera o endereco de um funcionario (exige administrador).
     *
     * @param id id do funcionario
     * @param endereco novo endereco
     */
    public void editarEnderecoFuncionario(String id, String endereco) {
        if (auth.exigirAdmin()) {
            funcionarios.editarEndereçoFuncionario(id, endereco);
        }
    }

    /**
     * Altera o telefone de um funcionario (exige administrador).
     *
     * @param id id do funcionario
     * @param telefone novo telefone
     */
    public void editarTelefoneFuncionario(String id, String telefone) {
        if (auth.exigirAdmin()) {
            funcionarios.editarTelefoneFuncionario(id, telefone);
        }
    }

    /**
     * Altera o e-mail de um funcionario (exige administrador).
     *
     * @param id id do funcionario
     * @param email novo e-mail
     */
    public void editarEmailFuncionario(String id, String email) {
        if (auth.exigirAdmin()) {
            funcionarios.editarEmailFuncionario(id, email);
        }
    }

    /**
     * Imprime todos os funcionarios (exige administrador).
     */
    public void printarFuncionarios() {
        if (auth.exigirAdmin()) {
            funcionarios.printarFuncionario();
        }
    }

    /**
     * Caso de uso "Alterar a senha de um administrador" (a Autenticacao ja exige admin).
     *
     * @param idFuncionario id do funcionario
     * @param novaSenha nova senha
     */
    public void alterarSenhaAdministrador(String idFuncionario, String novaSenha) {
        auth.alterarSenha(idFuncionario, novaSenha);
    }

    // =====================================================
    // AGENDAMENTOS (exige login; as regras ficam no proxy existente)
    // =====================================================
    /**
     * Faz um agendamento preliminar (exige login). O proxy confere data e vaga.
     *
     * @param ag agendamento
     */
    public void adicionarAgendamento(Agendamento ag) {
        if (auth.exigirLogin()) {
            agendamentos.adicionaAgendamento(ag);
        }
    }

    /**
     * Lista os agendamentos de um cliente (exige login).
     *
     * @param idCliente id do cliente
     */
    public void listarAgendamentosDoCliente(String idCliente) {
        if (auth.exigirLogin()) {
            agendamentos.listarAgendamento(idCliente);
        }
    }

    /**
     * Cancelamento manual (o proxy decide se ha estorno de 50%).
     *
     * @param idAgendamento id do agendamento
     */
    public void cancelarAgendamento(String idAgendamento) {
        if (auth.exigirLogin()) {
            agendamentos.removerAgendamento(idAgendamento);
        }
    }
    
    /**
     * Cliente confirmou: o proxy confere o prazo e o valor e cobrado.
     *
     * @param idAgendamento id do agendamento
     */
    public void confirmarAgendamento(String idAgendamento) {
        if (auth.exigirLogin()) {
            agendamentos.confirmarAgendamento(idAgendamento);
        }
    }

    /**
     * Imprime todos os agendamentos (exige login).
     */
    public void printarAgendamentos() {
        if (auth.exigirLogin()) {
            agendamentos.printarAgendamento();
        }
    }

    /**
     * Cancelamento automatico dos preliminares vencidos. Acao do sistema,
     * por isso nao exige login.
     */
    public void cancelarAgendamentosVencidos() {
        agendamentos.cancelarAgendamento();
    }

    // =====================================================
    // CATRACA
    // =====================================================
       /**
        * Evento da catraca externa: cliente entrou. Automatico, NAO exige login.
        *
        * @param idCliente id do cliente
        * @return true se a entrada foi liberada
        */
    public boolean catracaEntrada(String idCliente) {
        return Catraca.registrarEntrada(idCliente);
    }

    /**
     * Evento da catraca externa: cliente saiu. Automatico, NAO exige login.
     *
     * @param idCliente id do cliente
     * @return true se a saida foi registrada
     */
    public boolean catracaSaida(String idCliente) {
        return Catraca.registrarSaida(idCliente);
    }

    /**
     * Quantas pessoas estao na academia agora (exige login).
     *
     * @return quantidade de pessoas dentro, ou -1 sem login
     */
    public int pessoasNaAcademia() {
        return auth.exigirLogin() ? Catraca.pessoasDentro() : -1;
    }

    /**
     * Relatorio diario da catraca (exige login).
     *
     * @param ano ano
     * @param mes mes (1 a 12)
     * @param dia dia do mes
     */
    public void relatorioCatracaDiario(int ano, int mes, int dia) {
        if (auth.exigirLogin()) {
            Catraca.relatorioDiario(ano, mes, dia);
        }
    }

    /**
     * Relatorio mensal da catraca (exige login).
     *
     * @param ano ano
     * @param mes mes (1 a 12)
     */
    public void relatorioCatracaMensal(int ano, int mes) {
        if (auth.exigirLogin()) {
            Catraca.relatorioMensal(ano, mes);
        }
    }

    /**
     * Relatorio anual da catraca (exige login).
     *
     * @param ano ano
     */
    public void relatorioCatracaAnual(int ano) {
        if (auth.exigirLogin()) {
            Catraca.relatorioAnual(ano);
        }
    }

    // =====================================================
    // LOJINHA (exige login)
    // =====================================================
    /**
     * O atendente e o usuario logado. Devolve null se nao houver login.
     *
     * @param c cliente
     * @return o pedido criado, ou null sem login
     */
    public PedidoLojinha criarPedido(Cliente c) {
        return auth.exigirLogin() ? lojinha.criarPedido(c, auth.getUsuarioLogado()) : null;
    }

    /**
     * Adiciona itens a um pedido (exige login).
     *
     * @param pedido pedido da lojinha
     * @param idProduto id do produto
     * @param quantidade quantidade a adicionar
     */
    public void adicionarItensNoPedido(PedidoLojinha pedido, int idProduto, int quantidade) {
        if (auth.exigirLogin()) {
            lojinha.adicionarItensNoPedido(pedido, idProduto, quantidade);
        }
    }

    /**
     * Diminui a quantidade de um item do pedido (exige login).
     *
     * @param pedido pedido da lojinha
     * @param idProduto id do produto
     * @param quantidade quantidade a retirar
     */
    public void removerQuantidadeItensPedido(PedidoLojinha pedido, int idProduto, int quantidade) {
        if (auth.exigirLogin()) {
            lojinha.removerQuantidadeItensPedido(pedido, idProduto, quantidade);
        }
    }

    /**
     * Remove um item do pedido (exige login).
     *
     * @param pedido pedido da lojinha
     * @param idProduto id do produto
     */
    public void removerItemPedido(PedidoLojinha pedido, int idProduto) {
        if (auth.exigirLogin()) {
            lojinha.removerItemPedido(pedido, idProduto);
        }
    }

    /**
     * Cancela um pedido da lojinha (exige login).
     *
     * @param pedido pedido da lojinha
     */
    public void cancelarPedido(PedidoLojinha pedido) {
        if (auth.exigirLogin()) {
            lojinha.cancelarPedido(pedido);
        }
    }

    /**
     * Conclui o pedido: baixa no estoque, extrato e recibo (exige login).
     *
     * @param pedido pedido da lojinha
     * @return true se concluiu; false se sem login, pedido vazio ou sem estoque
     */
    public boolean concluirPedido(PedidoLojinha pedido) {
        return auth.exigirLogin() && lojinha.concluirPedido(pedido);
    }

    /**
     * Imprime todos os recibos da lojinha (exige login).
     */
    public void exibirExtratoLojinha() {
        if (auth.exigirLogin()) {
            lojinha.exibirExtrato();
        }
    }

    // =====================================================
    // ESTOQUE E CATALOGO (exige login)
    // =====================================================
    /**
     * Adiciona unidades de um produto ao estoque (exige login).
     *
     * @param quantidade quantidade a adicionar
     * @param idProduto id do produto
     */
    public void adicionarProdutoEstoque(int quantidade, int idProduto) {
        if (auth.exigirLogin()) {
            Estoque.adicionarProdutoEstoque(quantidade, idProduto);
        }
    }

    /**
     * Retira unidades de um produto do estoque (exige login).
     *
     * @param quantidade quantidade a retirar
     * @param idProduto id do produto
     */
    public void removerProdutoEstoque(int quantidade, int idProduto) {
        if (auth.exigirLogin()) {
            Estoque.removerProdutoEstoque(quantidade, idProduto);
        }
    }

    /**
     * Imprime o estoque inteiro (exige login).
     */
    public void exibirEstoque() {
        if (auth.exigirLogin()) {
            Estoque.exibirEstoque();
        }
    }

    /**
     * Caso de uso "Verificar produto no estoque da lojinha".
     *
     * @param idProduto id do produto
     */
    public void exibirEstoque(int idProduto) {
        if (auth.exigirLogin()) {
            Estoque.exibirEstoque(idProduto);
        }
    }

    /**
     * Imprime o catalogo de produtos (exige login).
     */
    public void mostrarCatalogo() {
        if (auth.exigirLogin()) {
            ItemEstoque.mostrarCatalogo();
        }
    }

    /**
     * Cadastra um produto novo no catalogo (exige login).
     *
     * @param nome nome
     * @param descricao descricao
     * @param preco preco
     * @param categoria categoria
     * @return true se o produto foi cadastrado
     */
    public boolean adicionarProdutoCatalogo(String nome, String descricao, double preco, String categoria) {
        return auth.exigirLogin() && ItemEstoque.adicionarProdutoCatalogo(nome, descricao, preco, categoria);
    }

    // =====================================================
    // CAIXA (consultas exigem login)
    // =====================================================
    /**
     * Imprime os valores pendentes do caixa (exige login).
     */
    public void exibirPendentes() {
        if (auth.exigirLogin()) {
            Caixa.exibirPendentes();
        }
    }

    /**
     * Relatorio de vendas de um dia (exige login).
     *
     * @param ano ano
     * @param mes mes (1 a 12)
     * @param dia dia do mes
     */
    public void relatorioVendasDia(int ano, int mes, int dia) {
        if (auth.exigirLogin()) {
            Caixa.relatorioVendasDia(ano, mes, dia);
        }
    }

    /**
     * Relatorio de vendas de um mes (exige login).
     *
     * @param ano ano
     * @param mes mes (1 a 12)
     */
    public void relatorioVendasMes(int ano, int mes) {
        if (auth.exigirLogin()) {
            Caixa.relatorioVendasMes(ano, mes);
        }
    }
    
        /** Extratos de todas as diarias e mensalidades vendidas (exige login). */
    public void exibirExtratoPlanos() {
        if (auth.exigirLogin()) {
            ExtratoPlanos.exibirExtrato();
        }
    }

    /**
     * Extratos de diarias e mensalidades de um cliente (exige login).
     *
     * @param idCliente id do cliente
     */
    public void exibirExtratoCliente(String idCliente) {
        if (auth.exigirLogin()) {
            ExtratoPlanos.exibirExtratoCliente(idCliente);
        }
    }
    
    /**
     * Emite a "conta" do cliente: planos, lojinha e estornos (exige login).
     *
     * @param c cliente
     */
    public void emitirNotaFiscal(Cliente c) {
        if (auth.exigirLogin()) {
            NotaFiscal.emitir(c);
        }
    }
    
    
    // =====================================================
    // FINANCEIRO (exige ADMINISTRADOR: o proxy existente ja confere)
    // =====================================================
    /**
     * Lanca uma despesa da academia (exige administrador).
     *
     * @param descricao descricao
     * @param valor valor (deve ser positivo)
     */
    public void lancarDespesa(String descricao, double valor) {
        financeiro.lancarDespesa(descricao, valor);
    }

    /**
     * Mostra as despesas da academia (exige administrador).
     */
    public void exibirDespesas() {
        financeiro.exibirDespesas();
    }

    /**
     * Gera o balanco mensal com estatisticas basicas (exige administrador).
     *
     * @param ano ano
     * @param mes mes (1 a 12)
     */
    public void gerarBalancoMensal(int ano, int mes) {
        financeiro.gerarBalancoMensal(ano, mes);
    }

    // =====================================================
    // CONTADORES DE INSTANCIAS (Q2.12: metodos de classe; nao exigem login)
    // =====================================================
    /**
     * Metodo de classe que imprime e devolve quantos clientes foram criados (questao 2.12).
     *
     * @return quantidade de instancias de Cliente
     */
    public static int returnCountClientes() {
        System.out.println(Cliente.getCountClient());
        return Cliente.getCountClient();
    }

    /**
     * Metodo de classe que imprime e devolve quantos produtos foram criados (questao 2.12).
     *
     * @return quantidade de instancias de Produto
     */
    public static int returnCountProduto() {
        System.out.println(Produto.getCountProdutos());
        return Produto.getCountProdutos();
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "Sistema{logado=" + auth.estaLogado() + ", admin=" + auth.isAdmin() + '}';
    }
}