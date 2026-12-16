# Projeto Academia POO

Sistema de gerenciamento de academia desenvolvido em **Java** para a disciplina de **Programação Orientada a Objetos (POO)**. A aplicação simula a operação completa de uma academia em Milho Verde, abrangendo controle de acesso, agendamentos, gestão financeira e vendas.

## Funcionalidades

* **Controle de Acesso:** Autenticação por perfil. Colaboradores gerenciam clientes, agendamentos, catraca e loja; despesas e balanço mensal são exclusivos do **administrador**.
* **Cadastros:** Gestão completa (CRUD) de clientes e funcionários.
* **Agendamentos:** Reserva de aulas por sala (planos diário ou mensal) com validação de vagas, confirmação e regras de cancelamento.
* **Catraca:** Registro de entradas e saídas, monitoramento de lotação em tempo real e relatórios (diário, mensal e anual).
* **Financeiro e Caixa:** Controle de entradas, estornos, pendências, despesas, balanço mensal e emissão de extratos e notas fiscais consolidadas por cliente.
* **Lojinha e Lanchonete:** Catálogo de produtos, controle de estoque e gestão de pedidos.

---

## Regras de Negócio e Planos

### Regras Gerais
* **Confirmação:** Até 5 dias antes do início do período.
* **Cancelamento com estorno (50%):** Solicitações com 3 ou mais dias de antecedência.
* **Agendamento preliminar:** Cancelado sem estorno (não houve cobrança).
* **Vigência e Vagas:** Datas de início não podem ser retroativas. A disponibilidade é validada dia a dia para a mesma sala e horário.
* **Ciclo Mensal:** Contado do dia de início até o dia anterior do mês seguinte (ex.: `10/12` a `09/01`).

### Salas e Valores

| Sala | Plano Diário | Plano Mensal |
| :--- | :---: | :---: |
| **Pilates** | R$ 20,00 | R$ 60,00 |
| **Musculação** | R$ 14,00 | R$ 50,00 |
| **Spinning** | R$ 30,00 | R$ 70,00 |
| **Fit Dance** | R$ 28,00 | R$ 40,00 |

### Lojinha e Lanchonete
O catálogo inicial (`Catalogo.json`) conta com **20 itens** divididos entre acessórios de treino (coqueteleira, luva, strap, garrafa térmica, etc.) e alimentação (whey, açaí proteico, sanduíche natural, isotônico, etc.), vinculados ao controle de quantidade em `Estoque.json` via `idProduto`.

---

## Arquitetura e Conceitos de POO

| Conceito | Aplicação no Projeto |
| :--- | :--- |
| **Abstração e Herança** | `Cliente` e `Funcionario` estendem `Pessoa`; `PlanoDiaria` e `PlanoMensal` estendem `Plano`; `VendaPlano` e `PedidoLojinha` estendem `Venda`. |
| **Polimorfismo** | Cálculo dinâmico de `valor(Sala)` e `fim(LocalDate)` conforme o tipo de plano. |
| **Interfaces e Proxy** | `GerenciarAgendamentoProxy` valida regras de negócio antes da execução; `GerenciarFinanceiroProxy` restringe operações sensíveis ao administrador. |
| **Fachada (Facade)** | A classe `Sistema` centraliza a autenticação e roteia as chamadas para os módulos internos. |
| **Comparators e Iterator** | Ordenação customizada (`ComparadorClienteNome`, `ComparadorAgendamentoData`, etc.) e implementação própria de `Iterator<T>` em `IteratorLista<T>`. |
| **Generics e Persistência** | `GerenciarJson` serializa e desserializa listas tipadas com **Gson**, salvando os dados na raiz do projeto (`Caixa.json`, `Catraca.json`, `Estoque.json`, etc.). |
| **Membros Estáticos** | Salas pré-configuradas, instâncias únicas de `Caixa` e `Catraca`, e contadores de registros. |

---

## Estrutura do Projeto

```text
Projeto_AcademiaPOO/
├── src/main/java/
│   ├── app/          # Classe Main (execução dos cenários de teste 2.2 a 2.21)
│   ├── Academia/     # Núcleo do sistema, modelos, regras, proxies e persistência JSON
│   ├── Comparators/  # Classes de ordenação para clientes e agendamentos
│   ├── catraca/      # Controle de fluxo e marcações de acesso
│   └── lojinha/      # Gestão de produtos, estoque e pedidos
├── docs/javadoc/     # Documentação técnica gerada
├── *.json            # Arquivos de persistência de dados
└── pom.xml           # Configurações e dependências Maven
```

---

## Como Executar

### Pré-requisitos
* **JDK 26**
* **Maven** (ou suporte integrado via IDE, como NetBeans)

### Passo a passo

1. Clone o repositório e acesse a pasta raiz:
   ```bash
   git clone https://github.com/Mathsz-zc/Projeto_AcademiaPOO.git
   cd Projeto_AcademiaPOO
   ```

2. Compile e execute a aplicação via Maven:
   ```bash
   mvn compile exec:java
   ```
   > **Nota:** Execute a partir da **raiz do projeto** para garantir a leitura e gravação correta dos arquivos `.json`.

* **Credenciais padrão (Admin):** Usuário `admin` | Senha `admin123`
* **Documentação:** Abra o arquivo [`docs/javadoc/index.html`](docs/javadoc/index.html) em um navegador para consultar o Javadoc completo.

---

## Autores

* **Mathsz-zc** — [@Mathsz-zc](https://github.com/Mathsz-zc)
* **Gquaranta-fq** — [@Gquaranta-fq](https://github.com/Gquaranta-fq)
