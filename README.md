# PinkPixCore

**PinkPixCore** é um projeto educacional desenvolvido em Java para construir, de forma incremental, o núcleo de um sistema bancário. O projeto explora conceitos de **Programação Orientada a Objetos (POO)** por meio da modelagem de contas, manipulação de valores monetários, validação de operações financeiras e registro de movimentações.

> **Status:** em desenvolvimento. A estrutura de contas, as operações básicas e a entidade de transação já estão implementadas. A integração dessas operações ao fluxo principal e o aprimoramento das regras de negócio ainda estão em evolução.

---

## Sumário

- [Objetivo](#objetivo)
- [Funcionalidades atuais](#funcionalidades-atuais)
- [Organização do código](#organização-do-código)
- [Como funciona o modelo](#como-funciona-o-modelo)
- [Regras das operações](#regras-das-operações)
- [Histórico de movimentações](#histórico-de-movimentações)
- [Tecnologias e conceitos aplicados](#tecnologias-e-conceitos-aplicados)
- [Como executar](#como-executar)
- [Estado atual e limitações](#estado-atual-e-limitações)
- [Próximas etapas](#próximas-etapas)

## Objetivo

O objetivo do PinkPixCore é desenvolver a lógica central de uma aplicação bancária, começando pela representação de uma conta e avançando para operações que alteram seu saldo.

Mais do que reunir métodos, o projeto busca organizar responsabilidades: a classe de conta mantém os dados e executa as movimentações; a classe de transação representa cada registro financeiro; e a classe principal serve como ponto de entrada para experimentar a aplicação.

O desenvolvimento é feito por etapas, permitindo praticar os fundamentos de Java e compreender como regras de negócio podem ser representadas no código.

## Funcionalidades atuais

| Recurso | Descrição | Situação |
|---|---|---|
| Criação de conta | Inicializa uma conta com titular, número e saldo zerado. | Implementado |
| Consulta de dados | Permite consultar titular, número da conta e saldo por métodos de acesso. | Implementado |
| Alteração de titular | Atualiza o nome associado à conta. | Implementado |
| Depósito | Adiciona um valor positivo ao saldo e registra a movimentação. | Implementado |
| Saque | Retira um valor positivo quando há saldo suficiente e registra a movimentação. | Implementado |
| Transferência | Debita a conta de origem e credita a conta de destino, com validações básicas. | Implementado |
| Registro de transações | Armazena tipo, origem, destino, valor e data/hora. | Implementado |
| Exibição do histórico | Consultar a lista é possível pela classe, mas o histórico ainda não é apresentado no fluxo principal. | Parcial |
| Operações Pix | Fluxo específico de envio e recebimento via Pix. | Planejado |

## Organização do código

A estrutura atual do repositório está organizada da seguinte forma:

```text
PinkPixCore/
├── README.md
└── PixBankCore/
    └── src/
        ├── Main.java
        └── model/
            ├── ContaBancaria.java
            └── Transacao.java
```

### Main.java

É o ponto de entrada da aplicação. Atualmente, o método `main`:

1. Cria uma instância de `ContaBancaria`.
2. Consulta e apresenta o nome do titular, o número da conta e o saldo.
3. Altera o nome do titular usando `setNome()`.
4. Apresenta o nome atualizado.

O `Main` funciona como uma demonstração inicial das classes. Depósito, saque, transferência e consulta do histórico ainda não são acionados por esse fluxo.

### ContaBancaria.java

É a classe responsável por representar uma conta e controlar seu estado. Ela concentra os dados da conta, o saldo, a lista de movimentações e os métodos que executam as operações financeiras.

Seus atributos são privados:

| Atributo | Tipo | Responsabilidade |
|---|---|---|
| `nome` | `String` | Nome do titular da conta. |
| `numeroConta` | `int` | Número identificador da conta. |
| `saldo` | `BigDecimal` | Valor disponível na conta. |
| `historico` | `List<Transacao>` | Lista de movimentações associadas à conta. |

O construtor recebe o nome e o número da conta. O saldo começa em `BigDecimal.ZERO`, e o histórico é inicializado como uma nova lista vazia.

Os métodos de acesso permitem consultar os dados sem expor diretamente os atributos. O método `setNome()` altera o titular. Já `depositar()`, `sacar()` e `transferir()` concentram as regras básicas para movimentar o saldo.

### Transacao.java

Representa uma movimentação registrada no sistema. Em vez de armazenar os dados de cada operação como textos soltos, a aplicação cria um objeto `Transacao` com informações próprias.

| Atributo | Tipo | Significado |
|---|---|---|
| `tipo` | `String` | Categoria da movimentação, como `DEPOSITO`, `SACAR` ou `TRANSFERENCIA`. |
| `origem` | `String` | Número da conta de origem registrado na operação. |
| `destino` | `String` | Número da conta de destino registrado na operação. |
| `valor` | `BigDecimal` | Valor movimentado. |
| `dataHora` | `LocalDateTime` | Data e hora em que o objeto de transação foi criado. |

Os atributos são declarados como `private final`: depois que uma transação é construída, seus valores não podem ser substituídos diretamente. O construtor define a data e hora usando `LocalDateTime.now()`, e os métodos getters permitem consultar os dados.

## Como funciona o modelo

O relacionamento entre as classes é simples:

- Uma instância de `ContaBancaria` mantém uma lista de objetos `Transacao`.
- Quando uma operação financeira é realizada com sucesso, a conta cria e adiciona um registro ao histórico.
- Uma transferência cria um registro do tipo `TRANSFERENCIA` e adiciona essa referência aos históricos da conta de origem e da conta de destino.

Essa separação permite que a conta seja responsável pelo saldo e que cada movimentação tenha uma representação própria.

## Regras das operações

### Depósito — `depositar(BigDecimal valor)`

O método verifica se o valor recebido não é nulo e se é maior que zero. Quando a condição é atendida, soma o valor ao saldo e registra uma transação do tipo `DEPOSITO`.

Se o valor for nulo, zero ou negativo, o saldo não é alterado e uma mensagem informa que o depósito é inválido.

### Saque — `sacar(BigDecimal valor)`

O saque exige duas condições: o valor deve ser maior que zero e a conta precisa ter saldo igual ou superior ao valor solicitado.

Quando as condições são atendidas, o valor é subtraído do saldo e uma transação do tipo `SACAR` é adicionada ao histórico. Caso contrário, a operação é recusada e o método apresenta uma mensagem de valor inválido ou saldo insuficiente.

### Transferência — `transferir(BigDecimal valor, ContaBancaria destinatario)`

A transferência verifica se a operação não está sendo feita para a própria instância da conta, se o valor é positivo, se existe saldo suficiente e se o destinatário não é nulo.

Quando as condições passam, o método:
1. Subtrai o valor do saldo da conta de origem.
2. Chama o método de depósito da conta destinatária.
3. Cria uma transação do tipo `TRANSFERENCIA`, identificando origem, destino e valor.
4. Adiciona esse registro aos históricos das duas contas.

As validações atuais são básicas e ainda precisam ser fortalecidas. As limitações conhecidas dessa implementação estão descritas na seção correspondente.

## Histórico de movimentações

O histórico é mantido em uma coleção do tipo `List<Transacao>`, inicializada com `ArrayList`. Isso permite adicionar novos registros durante a execução.

Cada registro guarda o tipo da operação, as contas envolvidas, o valor e o momento de criação. Na transferência, o mesmo objeto de transação é adicionado às listas da conta de origem e da conta de destino, permitindo que ambas tenham uma referência à movimentação.

A classe disponibiliza o método `getHistorico()` para acessar a lista. Atualmente, esse método retorna a própria lista interna; portanto, quem recebe essa referência também pode modificá-la. Restringir esse acesso é uma melhoria planejada.

## Tecnologias e conceitos aplicados

- **Java:** linguagem utilizada na implementação das classes e regras de negócio.
- **Programação Orientada a Objetos:** organização do sistema em classes com responsabilidades distintas.
- **Encapsulamento:** atributos privados e métodos públicos para consultar ou modificar o estado da conta.
- **`BigDecimal`:** representação dos valores monetários e operações de soma e subtração, evitando depender de aritmética de ponto flutuante binário.
- **`List` e `ArrayList`:** armazenamento dos registros de movimentação.
- **`LocalDateTime`:** captura da data e hora de criação de cada transação.

## Como executar

### Pré-requisitos

- JDK instalado.
- Comandos `java` e `javac` disponíveis no terminal.

### 1. Clonar o repositório

```bash
git clone https://github.com/kayolindo58/PinkPixCore.git
```

### 2. Acessar a pasta do projeto Java

```bash
cd PinkPixCore/PixBankCore
```

### 3. Compilar os arquivos

No terminal, dentro da pasta `PixBankCore`, execute:

```bash
mkdir -p out
javac -d out src/Main.java src/model/*.java
```

### 4. Executar

```bash
java -cp out Main
```

O fluxo atual apresenta os dados iniciais da conta e demonstra a alteração do nome do titular. As demais operações estão implementadas na classe `ContaBancaria`, mas ainda precisam ser chamadas no `Main` para fazer parte da demonstração executável.

## Estado atual e limitações

O projeto já possui uma base funcional para operações bancárias, mas ainda não representa uma aplicação bancária completa. É importante considerar os seguintes pontos ao avaliar o estágio atual:

- **Sem persistência:** contas e transações permanecem apenas na memória durante a execução. Ao encerrar o programa, os dados não são armazenados.
- **Fluxo principal limitado:** o `Main` ainda não oferece menu nem demonstra depósitos, saques, transferências ou histórico.
- **Validação do destinatário:** a transferência não verifica o destinatário nulo antes de todas as operações de forma suficientemente clara e segura.
- **Identificação de contas:** não há controle que impeça duas instâncias diferentes de utilizarem o mesmo número de conta.
- **Acesso ao histórico:** `getHistorico()` retorna a lista interna, permitindo alterações externas.
- **Registro de transferência:** o método de transferência chama `depositar()` na conta destinatária. Como esse método também cria um registro de depósito, a conta de destino recebe esse registro adicional além do registro de transferência compartilhado. Esse comportamento precisa ser revisto para que o histórico represente a operação de forma consistente.
- **Testes automatizados:** ainda não há uma suíte de testes documentada para validar operações bem-sucedidas e cenários de falha.

Esses pontos não anulam o que já foi implementado; eles delimitam o estágio atual e indicam melhorias técnicas importantes antes de ampliar o sistema.

## Próximas etapas

- [ ] Integrar depósito, saque e transferência ao fluxo principal.
- [ ] Criar um menu de interação no terminal.
- [ ] Exibir o histórico de movimentações de forma organizada.
- [ ] Ajustar o registro da transferência para evitar lançamentos duplicados ou com classificação inadequada.
- [ ] Validar destinatários nulos e números de conta duplicados.
- [ ] Proteger a coleção interna do histórico contra modificações externas.
- [ ] Criar testes para depósitos, saques, transferências e entradas inválidas.
- [ ] Planejar persistência dos dados.
- [ ] Desenvolver um fluxo específico de envio e recebimento via Pix.

---

**Projeto educacional independente**, desenvolvido para praticar Java, POO e modelagem de regras de negócio.
