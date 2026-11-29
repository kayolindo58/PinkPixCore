# PinkPixCore

**Núcleo bancário desenvolvido em Java**, com foco em Programação Orientada a Objetos, encapsulamento, operações financeiras e registro de movimentações.

<p align="center">
  <strong>Em desenvolvimento</strong>
</p>

## Visão geral

O projeto modela contas bancárias e implementa operações de depósito, saque e transferência entre contas. As movimentações são registradas em um histórico associado à conta, utilizando uma entidade própria para representar cada transação.

## Recursos implementados

- Criação de conta com titular, número e saldo inicial zerado.
- Consulta dos dados da conta por métodos de acesso.
- Alteração do nome do titular.
- Depósito com validação de valor positivo.
- Saque com validação de valor e saldo disponível.
- Transferência entre contas com validações básicas.
- Registro de depósitos, saques e transferências no histórico da conta.
- Registro de tipo, origem, destino, valor e data/hora em cada objeto `Transacao`.

## Tecnologias e conceitos

- **Java** — linguagem de desenvolvimento.
- **`BigDecimal`** — representação de valores monetários.
- **Encapsulamento** — atributos privados e métodos públicos de acesso e operação.
- **`ArrayList` / `List`** — armazenamento do histórico de movimentações.
- **`LocalDateTime`** — registro da data e hora da transação.

## Estrutura do projeto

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

| Classe | Responsabilidade |
|---|---|
| `Main` | Ponto de entrada; demonstra a criação de uma conta e a alteração do titular. |
| `ContaBancaria` | Mantém os dados da conta, o saldo, o histórico e as operações financeiras. |
| `Transacao` | Representa uma movimentação com tipo, origem, destino, valor e data/hora. |

## Como executar

**Pré-requisito:** JDK instalado e comandos `java` e `javac` disponíveis no terminal.

Na raiz do repositório, acesse a pasta do projeto:

```bash
cd PixBankCore
```

Compile as classes:

```bash
mkdir -p out
javac -d out src/Main.java src/model/*.java
```

Execute a aplicação:

```bash
java -cp out Main
```

O fluxo atual de `Main` demonstra a criação da conta, a consulta de titular, número e saldo e a alteração do nome. Depósito, saque e transferência estão implementados em `ContaBancaria`, mas ainda não são exercitados pelo programa principal.

## Próximas evoluções

- [ ] Integrar as operações financeiras ao fluxo principal.
- [ ] Apresentar o histórico de movimentações ao usuário.
- [ ] Fortalecer as validações de transferência e o tratamento de destinatários inválidos.
- [ ] Restringir a exposição direta da lista de histórico.
- [ ] Criar testes para operações válidas e cenários de falha.
- [ ] Desenvolver as funcionalidades Pix.

## Limitações conhecidas

- O projeto ainda não possui persistência de dados; as informações existem apenas durante a execução.
- A validação de transferência não trata de forma segura um destinatário nulo.
- A identificação de contas não possui validação de unicidade do número.
- O método `getHistorico()` disponibiliza a própria lista interna, permitindo alterações externas.
- O fluxo principal ainda não demonstra as operações de depósito, saque, transferência ou consulta do histórico.

---

<sub>Projeto educacional independente · Java</sub>