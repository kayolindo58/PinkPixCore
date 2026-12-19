# PinkPixCore — Núcleo Bancário em Java

O **PinkPixCore** é um projeto educacional desenvolvido em Java para simular operações básicas de um sistema bancário. A aplicação trabalha com contas, movimentações financeiras, histórico de transações e métricas gerais, aplicando conceitos de **Programação Orientada a Objetos (POO)**.

O projeto está sendo construído de forma incremental: cada funcionalidade é implementada e aprimorada à medida que novos conceitos de Java são estudados.

> **Status:** em desenvolvimento. O modelo de contas já permite depósitos, saques e transferências, mantém um histórico de movimentações e contabiliza contas e transferências criadas durante a execução. O fluxo principal já demonstra operações entre diferentes contas.

---

## Sumário

- [Objetivo](#objetivo)
- [Funcionalidades implementadas](#funcionalidades-implementadas)
- [Demonstração do fluxo atual](#demonstração-do-fluxo-atual)
- [Arquitetura e organização](#arquitetura-e-organização)
- [Modelo de domínio](#modelo-de-domínio)
- [Regras de negócio](#regras-de-negócio)
- [Histórico e auditoria](#histórico-e-auditoria)
- [Tecnologias e conceitos](#tecnologias-e-conceitos)
- [Como executar](#como-executar)
- [Limitações conhecidas](#limitações-conhecidas)
- [Próximas etapas](#próximas-etapas)

## Objetivo

O objetivo do PinkPixCore é praticar a construção de um núcleo bancário, representando no código entidades e regras comuns a operações financeiras.

A proposta é manter as responsabilidades organizadas:

- **ContaBancaria:** controla os dados da conta, o saldo e as operações financeiras.
- **Transacao:** representa uma movimentação e mantém os dados necessários para consultá-la posteriormente.
- **Main:** instancia contas e executa um cenário de operações para demonstrar o funcionamento do modelo.

O foco está na lógica de negócio e nos fundamentos de Java, não em oferecer um serviço bancário real.

## Funcionalidades implementadas

| Funcionalidade | Descrição | Estado |
|---|---|---|
| Criação de contas | Inicializa titular, número, saldo zerado e histórico vazio. | Implementada |
| Encapsulamento | Mantém os atributos da conta privados e disponibiliza métodos de acesso. | Implementado |
| Atualização de titular | Permite alterar o titular por meio de `setTitular()`, ignorando valores nulos. | Implementada |
| Depósito | Adiciona valores positivos ao saldo e registra a movimentação. | Implementado |
| Saque | Permite retirar valores positivos quando há saldo suficiente. | Implementado |
| Transferência | Transfere valores entre contas distintas, com validação de saldo e destinatário. | Implementada |
| Histórico | Armazena e apresenta as transações de cada conta. | Implementado |
| Proteção da coleção | Retorna uma visão não modificável do histórico por meio de `Collections.unmodifiableList()`. | Implementada |
| Métricas estáticas | Contabiliza o total de contas criadas e transferências realizadas. | Implementadas |
| Persistência | Salvar contas e movimentações após o encerramento do programa. | Não implementada |
| Operação Pix real | Integração com infraestrutura ou instituição de pagamento. | Fora do escopo atual |

## Demonstração do fluxo atual

O `Main.java` cria três contas e executa uma sequência de operações:

1. Cria as contas de João, Maria e Pedro.
2. Realiza um depósito de R$ 2.000,00 na conta de Pedro.
3. Transfere R$ 1.020,00 de Pedro para Maria.
4. Transfere R$ 100,00 de Maria para João.
5. Exibe a quantidade total de contas criadas.
6. Exibe a quantidade total de transferências realizadas.

Ao final desse cenário, o saldo esperado é:

| Titular | Saldo final |
|---|---:|
| Pedro | R$ 980,00 |
| Maria | R$ 920,00 |
| João | R$ 100,00 |

O programa também apresenta os contadores estáticos: **3 contas** e **2 transferências**.

## Arquitetura e organização

A estrutura do repositório está organizada da seguinte maneira:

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

### Responsabilidade dos arquivos

**Main.java**

Ponto de entrada do programa. Cria as instâncias de conta, executa as operações de demonstração e apresenta as métricas gerais.

**ContaBancaria.java**

Concentra os dados e comportamentos de uma conta bancária. É responsável por controlar o saldo, validar movimentações, manter o histórico e disponibilizar os contadores estáticos.

**Transacao.java**

Representa uma movimentação financeira. Guarda o tipo, a conta de origem, a conta de destino, o valor e a data/hora em que o registro foi criado.

## Modelo de domínio

### ContaBancaria

A classe utiliza os seguintes atributos:

| Atributo | Tipo | Responsabilidade |
|---|---|---|
| `titular` | `String` | Nome do titular da conta. |
| `numeroConta` | `String` | Identificação da conta. |
| `saldo` | `BigDecimal` | Saldo atual. |
| `historico` | `List<Transacao>` | Movimentações associadas à conta. |
| `totalContas` | `static int` | Quantidade de instâncias de conta criadas. |
| `totalTransferencias` | `static int` | Quantidade de transferências concluídas. |

Os atributos de instância são privados. O saldo não possui um setter público: ele é alterado por meio das operações da própria conta, preservando as regras básicas de movimentação.

Os contadores são estáticos porque representam informações compartilhadas pela classe, e não pertencentes a uma conta individual.

### Transacao

A classe `Transacao` contém:

| Atributo | Tipo | Responsabilidade |
|---|---|---|
| `tipo` | `String` | Tipo da operação, como depósito, saque ou transferência. |
| `origem` | `String` | Número da conta de origem. |
| `destino` | `String` | Número da conta de destino. |
| `valor` | `BigDecimal` | Valor movimentado. |
| `dataHora` | `LocalDateTime` | Momento de criação da transação. |

Os atributos são declarados como `private final`, evitando que sejam substituídos depois da construção do objeto. A data e hora são registradas com `LocalDateTime.now()`.

## Regras de negócio

### Depósito — `depositar(BigDecimal valor)`

- O valor não pode ser nulo.
- O valor deve ser maior que zero.
- Quando válido, é somado ao saldo.
- Uma transação do tipo `DEPOSITO` é adicionada ao histórico.

### Saque — `sacar(BigDecimal valor)`

- O valor não pode ser nulo ou menor/igual a zero.
- A conta precisa possuir saldo suficiente.
- Quando válido, o valor é subtraído do saldo.
- Uma transação do tipo `SACAR` é registrada.

### Transferência — `transferir(BigDecimal valor, ContaBancaria destinatario)`

A operação verifica se:

- O destinatário não é nulo.
- A conta de destino não é a própria conta de origem.
- O valor é positivo.
- Existe saldo suficiente para concluir a transferência.

Quando todas as condições são atendidas:

1. O valor é debitado da conta de origem.
2. O valor é creditado diretamente no saldo da conta de destino.
3. Um objeto `Transacao` do tipo `TRANSFERENCIA` é criado.
4. A mesma referência de transação é adicionada aos históricos das duas contas.
5. O contador estático de transferências é incrementado.

A transferência atualiza diretamente o saldo do destinatário, sem chamar `depositar()`. Isso evita registrar a mesma movimentação como um depósito separado na conta de destino.

## Histórico e auditoria

Cada conta possui uma lista de objetos `Transacao`, inicializada como um `ArrayList`.

O método `consultarHistorico()` percorre a coleção e apresenta:

- Data e hora.
- Tipo da movimentação.
- Conta de origem.
- Conta de destino.
- Valor movimentado.

O método `getHistorico()` retorna `Collections.unmodifiableList(this.historico)`. Assim, outras partes do programa podem consultar os registros, mas não podem adicionar ou remover elementos diretamente pela lista retornada.

Em uma transferência, o mesmo objeto de transação é compartilhado entre o histórico da conta de origem e o da conta de destino. Isso mantém a identificação da movimentação consistente nas duas contas.

## Tecnologias e conceitos

- **Java:** linguagem utilizada para implementar o sistema.
- **Programação Orientada a Objetos:** separação do modelo em classes com responsabilidades específicas.
- **Encapsulamento:** proteção dos atributos e controle do acesso ao estado das contas.
- **`BigDecimal`:** representação e operações com valores monetários.
- **`List` e `ArrayList`:** armazenamento das movimentações.
- **`Collections.unmodifiableList()`:** proteção contra alterações externas na coleção retornada.
- **`LocalDateTime`:** registro temporal das transações.
- **Membros estáticos:** métricas compartilhadas entre todas as instâncias de `ContaBancaria`.

## Como executar

### Pré-requisitos

- JDK instalado.
- Comandos `java` e `javac` disponíveis no terminal.

### 1. Clonar o repositório

```bash
git clone https://github.com/kayolindo58/PinkPixCore.git
```

### 2. Acessar a pasta do projeto

```bash
cd PinkPixCore/PixBankCore
```

### 3. Compilar

No terminal, dentro de `PixBankCore`, execute:

```bash
mkdir -p out
javac -d out src/Main.java src/model/*.java
```

### 4. Executar

```bash
java -cp out Main
```

O programa executará automaticamente o cenário demonstrativo definido em `Main.java`.

## Limitações conhecidas

O PinkPixCore é um projeto de estudo e ainda não deve ser interpretado como um sistema bancário pronto para uso real. Entre as limitações atuais estão:

- **Sem persistência:** os dados existem somente durante a execução. Ao fechar o programa, contas, saldos e históricos são perdidos.
- **Sem interface interativa:** o cenário é executado diretamente no método `main`; ainda não há menu para o usuário escolher operações.
- **Validação de cadastro incompleta:** o construtor ainda não valida titular vazio, número de conta vazio ou números duplicados.
- **Validação do titular básica:** `setTitular()` impede apenas valores nulos; ainda permite texto vazio ou composto somente por espaços.
- **Sem concorrência controlada:** não há mecanismos para proteger operações simultâneas em um ambiente multiusuário.
- **Sem testes automatizados:** ainda é necessário criar testes para cenários válidos, inválidos e limites de saldo.
- **Sem integração Pix:** apesar do nome do projeto, não há conexão com o arranjo Pix, bancos ou APIs de pagamento.

## Próximas etapas

- [ ] Criar um menu interativo para executar operações pelo terminal.
- [ ] Permitir consulta de saldo e histórico pelo fluxo principal.
- [ ] Fortalecer a validação de titular e número de conta.
- [ ] Impedir a criação de contas com identificadores duplicados.
- [ ] Criar testes automatizados para depósito, saque e transferência.
- [ ] Melhorar a formatação dos valores monetários e das mensagens.
- [ ] Implementar persistência para contas e transações.
- [ ] Avaliar regras de concorrência e consistência das operações.
- [ ] Estudar uma arquitetura de integração Pix em um projeto futuro.

---

**PinkPixCore** é um projeto educacional independente, desenvolvido para praticar Java, POO, encapsulamento, modelagem de entidades e regras de negócio.
