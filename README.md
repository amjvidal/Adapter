# Integração de Pagamento — Padrão Adapter

Solução da questão **Integração de Pagamento** (Lista de Exercícios Avaliativa II — Padrões de Projetos Orientados a Objetos, IFPE Campus Belo Jardim).

## Como executar

```bash
javac -d out *.java
java -cp out Main
```

## Histórico de Prompts (IA) e Ajustes Realizados

### Etapa 1 — Código legado e interfaces do enunciado
- **Ajuste realizado:** Adicionamos as interfaces `MPay` (sistema legado) e `PPay` (fornecedor PayPal) e a classe `MpayImpl` exatamente como fornecidas no enunciado, sem alterações.
- **Commit correspondente:** `adiciona interfaces MPay, PPay e classe legada MpayImpl`

### Etapa 2 — Criação do Adapter (`MPayToPPayAdapter`)
- **Prompt utilizado:**
  > *"Tenho um sistema legado em Java que usa a interface MPay (implementada por MpayImpl) e preciso integrá-lo ao novo fornecedor PayPal, que só aceita objetos do tipo PPay. Não posso alterar MPay, MpayImpl nem PPay. Sem me dar o código pronto, me passe o passo a passo de como criar um Adapter para resolver a incompatibilidade entre as interfaces."*
- **O que a IA sugeriu vs. por que não serviu totalmente:**
  - A IA sugeriu que o adapter tivesse atributos próprios equivalentes aos campos de `PPay` (`custCardNo`, `cardOwnerName`, `cardExpMonthDate`, `cVVNo`, `totalAmount`) e um método `setProp()` que **copiasse** os valores do `MPay` uma única vez, no construtor.
  - **Por que o ajuste melhora a solução:** Com a cópia, o adapter vira um retrato do `MPay` no momento da criação: qualquer alteração feita depois em um dos lados não aparece no outro, e os setters de `PPay` nunca chegam ao sistema legado. Removemos os atributos duplicados e passamos a **delegar diretamente** ao objeto `MPay`: cada getter lê do `MPay` (concatenando mês e ano com `"/"` e convertendo o CVV de `Short` para `Integer`), e cada setter escreve nele (separando a validade em mês e ano e convertendo o CVV de volta para `Short`).
- **Commits correspondentes:**
  - `cria MPayToPPayAdapter implementando PPay com copia inicial de propriedades`
  - `substitui copia de atributos por delegacao direta ao objeto MPay`

### Etapa 3 — Validações
- **Ajuste realizado:** A primeira versão com delegação quebrava com `NullPointerException` em campos vazios e com `ArrayIndexOutOfBoundsException` em datas sem `"/"`. Adicionamos:
  - recusa de `MPay` nulo no construtor (`IllegalArgumentException`);
  - tratamento de mês, ano e CVV nulos nos getters e setters;
  - validação do formato da validade (`MM/AA` ou `MM/AAAA`) em `setCardExpMonthDate`;
  - verificação de que o CVV cabe em um `Short` antes da conversão em `setCVVNo`.
- **Commit correspondente:** `adiciona validacoes de nulidade, formato de data e conversao segura de CVV`

### Etapa 4 — Demonstração
- **Prompt utilizado:**
  > *"Me dê o passo a passo para criar uma classe Main que inclua o método estático testPPay(PPay pp) exigido no enunciado e demonstre o funcionamento do Adapter, incluindo a sincronização entre MPay e PPay."*
- **Ajuste realizado:** Depois de chamar `testPPay(ppay)`, a `Main` altera validade, CVV e valor pelo lado `PPay` e imprime os campos diretamente no objeto `MPay`, comprovando que os dois lados permanecem sincronizados.
- **Commit correspondente:** `adiciona Main com metodo testPPay e validacao de sincronizacao`
