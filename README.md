# 🏋️ Projeto Academia POO

Sistema de gerenciamento de academia em **Java**, desenvolvido para a disciplina de **Programação Orientada a Objetos (POO)**. Ele simula a rotina de uma academia em **Milho Verde**: cadastro de clientes e funcionários, agendamento de aulas por sala, controle de acesso pela catraca, caixa com balanço mensal e uma lojinha com lanchonete.

---

## 📑 Sumário

- [Funcionalidades](#-funcionalidades)
- [Regras de negócio](#-regras-de-negócio)
- [Salas e planos](#-salas-e-planos)
- [Lojinha e lanchonete](#-lojinha-e-lanchonete)
- [Conceitos de POO aplicados](#-conceitos-de-poo-aplicados)
- [Estrutura do projeto](#-estrutura-do-projeto)
- [Persistência em JSON](#-persistência-em-json)
- [Tecnologias](#-tecnologias)
- [Como executar](#-como-executar)
- [Documentação (Javadoc)](#-documentação-javadoc)
- [Autor](#-autor)

---

## ✨ Funcionalidades

- **Login e permissões:** colaboradores acessam clientes, agendamentos, catraca e lojinha; despesas e balanço mensal são exclusivos do **administrador**
- **Clientes e funcionários:** cadastro, edição (nome, CPF, endereço, telefone, e-mail) e exclusão
- **Agendamentos:** reserva de aulas por sala em plano **diária** ou **mensal**, com confirmação, cancelamento e verificação de vagas
- **Catraca:** registro de entrada e saída, quantidade de pessoas na academia e relatórios **diário, mensal e anual**
- **Caixa:** entradas, estornos, pendências, relatórios de vendas por dia e por mês, despesas e balanço mensal
- **Extratos e nota fiscal:** extrato de planos, extrato da lojinha e nota fiscal por cliente reunindo planos, compras e estornos
- **Lojinha e lanchonete:** catálogo, controle de estoque e pedidos com itens

## 📏 Regras de negócio

| Regra | Valor |
|---|---|
| Confirmação do agendamento | até **5 dias** antes do início |
| Cancelamento com estorno de **50%** | com **3 dias ou mais** de antecedência |
| Agendamento preliminar (não confirmado) | nunca foi cobrado, cancela sem estorno |
| Início do período | não pode ser no passado |
| Vagas | verificadas para cada dia do período, na mesma sala e horário |
| Plano mensal | vai do dia de início até o dia anterior do mês seguinte (ex.: 10/12 a 09/01) |

## 🏢 Salas e planos

O sistema tem 4 salas, guardadas de forma estática, cada uma com seus instrutores:

| Sala | Diária | Mensal |
|---|---|---|
| Pilates | R$ 20 | R$ 60 |
| Musculação | R$ 14 | R$ 50 |
| Spinning | R$ 30 | R$ 70 |
| Fit Dance | R$ 28 | R$ 40 |

## 🛍 Lojinha e lanchonete

O catálogo inicial (`Catalogo.json`) tem **20 produtos**: 10 da **lojinha** (coqueteleira, luva, strap, garrafa térmica, toalha, corda de pular, mini bands, munhequeira, mochila e cadeado) e 10 da **lanchonete** (shake de whey, açaí proteico, sanduíche natural, omelete fit, barra de proteína, isotônico etc.). O estoque fica em `Estoque.json`, ligado ao catálogo pelo `idProduto`.

## 🧠 Conceitos de POO aplicados

| Conceito | Onde aparece |
|---|---|
| **Herança** | `Cliente` e `Funcionario` herdam de `Pessoa`; `PlanoDiaria` e `PlanoMensal` herdam de `Plano`; `VendaPlano` e `PedidoLojinha` herdam de `Venda` |
| **Classes abstratas** | `Pessoa`, `Plano`, `Venda` |
| **Polimorfismo** | cada plano calcula o próprio `valor(Sala)` e o `fim(LocalDate)` |
| **Interfaces** | `InterfaceGerenciarAgendamentos`, `InterfaceGerenciarFinanceiro` |
| **Padrão Proxy** | `GerenciarAgendamentoProxy` confere as regras antes de chamar `GerenciarAgendamentoReal`; `GerenciarFinanceiroProxy` libera as operações financeiras só para o administrador |
| **Fachada** | `Sistema` é a porta de entrada: confere o login e repassa para cada módulo |
| **Comparator** | `ComparadorClienteNome`, `ComparadorClienteEmail`, `ComparadorAgendamentoData`, `ComparadorAgendamentoValor` |
| **Iterator** | `IteratorLista<T>` implementa `Iterator<T>` |
| **Membros estáticos** | salas, `Caixa`, `Catraca` e contadores de instâncias de `Cliente` e `Produto` |
| **Encapsulamento e `toString()`** | atributos privados com getters e setters; `toString()` sobrescrito nas classes |
| **Generics** | `GerenciarJson` salva e lê listas de qualquer tipo |

## 📁 Estrutura do projeto

```
Projeto_AcademiaPOO/
├── src/main/java/
│   ├── app/          Main (testes das questões 2.2 a 2.21)
│   ├── Academia/     Sistema, Pessoa, Cliente, Funcionario, Agendamento, Sala,
│   │                 Plano (Diaria/Mensal), Venda, Caixa, NotaFiscal, Autenticacao,
│   │                 RegrasAgendamento, Proxies, GerenciarJson, IteratorLista...
│   ├── Comparators/  comparadores de Cliente e Agendamento
│   ├── catraca/      Catraca, MarcacaoCatraca
│   └── lojinha/      Produto, Estoque, ItemEstoque, ItemVenda, PedidoLojinha,
│                     GerenciarPedidoLojinha
├── docs/javadoc/     documentação gerada
├── Catalogo.json, Estoque.json, ...   dados persistidos
├── nbactions.xml
├── pom.xml
└── README.md
```

## 💾 Persistência em JSON

Os dados são salvos e lidos com **Gson** (classe `GerenciarJson`), em arquivos na raiz do projeto:

`Catalogo.json` · `Estoque.json` · `GerenciarClientes.json` · `GerenciarFuncionarios.json` · `GerenciarAgendamento.json` · `Catraca.json` · `Caixa.json` · `ExtratoLojinha.json` · `ExtratoPlanos.json`

## 🛠 Tecnologias

- **Java 26**
- **Maven**
- **Gson 2.14.0**
- **NetBeans** (IDE usada no desenvolvimento)

## ▶️ Como executar

**Pré-requisitos:** JDK 26 e Maven (ou o Maven integrado da IDE).

```bash
git clone https://github.com/Mathsz-zc/Projeto_AcademiaPOO.git
cd Projeto_AcademiaPOO
mvn compile exec:java
```

A classe principal é `app.Main`, que executa em sequência os testes de cada questão (2.2 a 2.21) e imprime os resultados no console. Rode sempre a partir da **raiz do projeto**, porque os arquivos `.json` ficam nela.

**Login inicial do administrador:** usuário `admin` e senha `admin123`.

No NetBeans: abra o projeto, clique com o botão direito e escolha **Run**.

## 📚 Documentação (Javadoc)

O Javadoc completo está em [`docs/javadoc`](docs/javadoc/index.html). Para ver pelo navegador, baixe o repositório e abra `docs/javadoc/index.html`.

## 👤 Autor

**Mathsz-zc**
GitHub: [@Mathsz-zc](https://github.com/Mathsz-zc)
GitHub: [@Gquaranta-fq](https://github.com/Gquaranta-fq)
---

📌 Projeto acadêmico desenvolvido para a disciplina de Programação Orientada a Objetos.
