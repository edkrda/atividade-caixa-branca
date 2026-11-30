# Processamento de Pedidos — Teste de Caixa Branca

> Projeto acadêmico desenvolvido com foco em Qualidade de Software, Análise Estática, Testes de Caixa Branca, Complexidade Ciclomática e Refatoração.

---

## 1. Identificação do Projeto

**Projeto:** Processamento de Pedidos  
**Cenário:** Cenário 3 — Processamento de Pedidos  
**Aluna:** Eduarda de Almeida Miranda  
**RA:** 249607  
**Curso:** Análise e Desenvolvimento de Sistemas  
**Instituição:** Centro Universitário Facens  
**Disciplina:** UX/UI e Testes de Software
**Professor:** Daniel Ohata  
**Semestre:** 2026.2

---

# 2. Visão Geral

O projeto consiste na análise de um código Java legado responsável pelo processamento de pedidos, cálculo de valores, aplicação de descontos e acréscimos conforme a forma de pagamento.

O sistema possui funcionalidades relacionadas a:

- cálculo do subtotal dos pedidos;
- aplicação de descontos para clientes VIP;
- cálculo de acréscimos conforme a forma de pagamento;
- processamento de pagamentos via PIX e crédito;
- aprovação de pedidos;
- armazenamento do último valor processado.

Além da análise do funcionamento do código, o projeto aplica práticas de qualidade de software relacionadas a:

- análise estática;
- testes de caixa branca;
- grafos de fluxo de controle;
- complexidade ciclomática;
- caminhos básicos independentes;
- tratamento de exceções;
- refatoração;
- documentação técnica;
- versionamento.

---

# 3. Problema

O código original apresenta problemas que podem comprometer a confiabilidade do processamento de pedidos.

Durante a análise, foram identificadas falhas relacionadas à validação de entradas, ao tratamento de exceções, à atualização dos atributos e à organização do código.

Entre os principais problemas encontrados estão:

- aceitação de formas de pagamento inválidas;
- ausência de validação da quantidade de parcelas;
- ausência de validação de parâmetros nulos;
- tratamento inadequado de preços negativos;
- aprovação de pedidos vazios;
- tratamento inadequado de exceções;
- preservação indevida do estado anterior;
- possíveis imprecisões nos cálculos monetários;
- ausência de documentação dos métodos;
- atribuições redundantes.

Esses problemas podem resultar em valores incorretos e na aprovação indevida de pedidos.

O desafio consiste em identificar essas falhas, analisar os fluxos de execução, elaborar testes e desenvolver uma versão revisada do código.

---

# 4. Objetivo

## 4.1 Objetivo Geral

Analisar um código Java legado de processamento de pedidos, identificar problemas em sua implementação e desenvolver melhorias por meio de técnicas de teste de caixa branca e boas práticas de qualidade de software.

## 4.2 Objetivos Técnicos

- preservar o código original;
- realizar a análise estática do código;
- identificar problemas de qualidade e segurança;
- classificar as ocorrências conforme sua severidade;
- construir grafos de fluxo de controle;
- calcular a complexidade ciclomática;
- identificar caminhos básicos independentes;
- elaborar uma matriz de casos de teste;
- reproduzir as falhas identificadas;
- desenvolver uma versão revisada do código;
- executar testes reproduzíveis;
- comparar o comportamento das versões original e revisada;
- registrar evidências das execuções;
- documentar e versionar o projeto.

---

# 5. Escopo Funcional

As funcionalidades abaixo representam as regras de negócio identificadas no código original.

| ID | Funcionalidade | Descrição |
|---|---|---|
| RF01 | Subtotal | Somar os preços maiores ou iguais a zero |
| RF02 | Desconto VIP | Aplicar desconto de 10% para clientes VIP quando o subtotal for superior a R$ 100,00 |
| RF03 | Pagamento PIX | Calcular o valor sem acréscimo |
| RF04 | Crédito | Aplicar acréscimo de 3% quando a quantidade de parcelas for menor ou igual a 1 |
| RF05 | Crédito parcelado | Aplicar acréscimo de 8% quando a quantidade de parcelas for superior a 1 |
| RF06 | Aprovação | Retornar o estado de aprovação do pedido |
| RF07 | Consulta | Retornar o último total registrado |

A versão revisada deverá preservar as regras de negócio válidas e corrigir os comportamentos inadequados identificados durante a análise.

---

# 6. Requisitos Não Funcionais

Os requisitos abaixo representam os critérios de qualidade esperados para a versão revisada do sistema.

| ID | Categoria | Requisito |
|---|---|---|
| RNF01 | Qualidade | O código deve apresentar organização e legibilidade |
| RNF02 | Testabilidade | Os métodos devem possuir testes reproduzíveis |
| RNF03 | Confiabilidade | Pedidos inválidos não devem ser aprovados |
| RNF04 | Integridade | Os cálculos monetários devem apresentar precisão adequada |
| RNF05 | Manutenção | O código deve facilitar futuras alterações |
| RNF06 | Documentação | Os métodos e as regras de negócio devem ser documentados |
| RNF07 | Segurança | As entradas devem ser validadas antes do processamento |
| RNF08 | Versionamento | O projeto deve utilizar Git e GitHub |
| RNF09 | Rastreabilidade | Os resultados dos testes devem possuir evidências |
| RNF10 | Tratamento de erros | As exceções não devem ser ignoradas silenciosamente |

---

# 7. Tecnologias Utilizadas

| Tecnologia | Utilização |
|---|---|
| Java 21 | Desenvolvimento do código |
| JDK 21 | Compilação e execução |
| JUnit 5 | Testes automatizados |
| Maven | Gerenciamento de dependências e execução de testes |
| Git | Controle de versão |
| GitHub | Hospedagem do repositório |
| IntelliJ IDEA | Ambiente de desenvolvimento |
| Draw.io | Construção dos grafos de fluxo de controle |
| Microsoft Excel | Elaboração da planilha de análise estática |
| Markdown | Documentação técnica |

---
# 8. Estrutura do Projeto

```text
atividade-caixa-branca/
│
├── original/
│   └── ProcessadorPedidos.java
│
├── revisado/
│   └── ProcessadorPedidosRevisado.java
│
├── testes/
│   ├── DemonstracaoOriginal.java
│   ├── ProcessadorPedidosOriginalTest.java
│   └── ProcessadorPedidosRevisadoTest.java
│
├── diagramas/
│   ├── grafo_calcularAcrescimo.drawio
│   ├── grafo_calcularAcrescimo.png
│   ├── grafo_processar.drawio
│   └── grafo_processar.png
│
├── evidencias/
│   ├── 01_execucao_original.png
│   ├── 02_resultados_original.txt
│   ├── 03_casos_normais.png
│   ├── 04_entradas_invalidas.png
│   ├── 05_excecoes.png
│   ├── 06_estado_anterior.png
│   ├── testes_junit_original.png
│   ├── testes_junit_revisado.png
│   └── testes_maven_completo.png
│
├── PLANO_DE_TESTE.xlsx
├── pom.xml
├── .gitignore
└── README.md
```



## 8.1 Organização dos Diretórios

| Diretório ou arquivo | Finalidade |
|---|---|
| original/ | Armazenar o código original sem alterações |
| revisado/ | Armazenar a versão corrigida do código |
| testes/ | Armazenar os códigos utilizados nos testes |
| diagramas/ | Armazenar os grafos e seus arquivos editáveis |
| evidencias/ | Armazenar os registros das execuções |
| PLANO_DE_TESTE.xlsx | Registrar as ocorrências da análise estática |
| pom.xml | Configurar o projeto Maven |
| .gitignore | Definir arquivos ignorados pelo Git |
| README.md | Apresentar a documentação técnica do projeto |

---

# 9. Análise Estática

A análise estática foi realizada sobre o código original da classe ProcessadorPedidos, sem modificar sua implementação.

O objetivo dessa etapa foi identificar problemas por meio da inspeção do código-fonte, considerando aspectos relacionados à qualidade, segurança, confiabilidade e manutenção.

## 9.1 Critérios de Análise

Durante a inspeção, foram considerados os seguintes aspectos:

- documentação;
- nomenclatura;
- organização e legibilidade;
- responsabilidades dos métodos;
- validação de entradas;
- condições de borda;
- controle de estado;
- tratamento de exceções;
- valores de retorno;
- segurança;
- redundâncias;
- boas práticas de programação.

O código original não utiliza diretamente arquivos, conexões com bancos de dados ou outros recursos externos que necessitem de fechamento.

## 9.2 Principais Problemas Identificados

| Problema | Possível consequência |
|---|---|
| Ausência de validação de parâmetros nulos | Ocorrência de exceções durante o processamento |
| Pagamento inválido | Aprovação de pedidos com formas de pagamento não reconhecidas |
| Parcelas inválidas | Aplicação de acréscimos em condições inadequadas |
| Preços negativos ignorados | Processamento de pedidos com informações inconsistentes |
| Pedidos vazios | Aprovação de pedidos sem produtos |
| Exceções ignoradas | Dificuldade de identificar e corrigir falhas |
| Preservação do estado anterior | Retorno de informações de pedidos anteriores |
| Uso de double para valores monetários | Possíveis imprecisões nos cálculos |
| Ausência de documentação | Dificuldade de compreensão e manutenção |
| Atribuições redundantes | Redução da clareza do código |

## 9.3 Registro das Ocorrências

As ocorrências identificadas foram registradas exclusivamente na aba CAIXA BRANCA (ESTÁTICO) da planilha de análise estática.

Para cada ocorrência, foram considerados:

- localização no código;
- descrição do problema;
- categoria;
- severidade;
- justificativa da severidade;
- risco ou consequência;
- recomendação de correção.

A classificação individual das ocorrências encontra-se disponível no arquivo abaixo.

[Consultar Plano de Teste](PLANO_DE_TESTE.xlsx)

---

# 10. Grafos de Fluxo de Controle

Os grafos de fluxo de controle foram construídos utilizando a ferramenta Draw.io, com base na implementação original da classe ProcessadorPedidos.

Os diagramas representam os possíveis fluxos de execução dos métodos calcularAcrescimo() e processar(), incluindo comandos sequenciais, decisões, desvios, repetições, retornos e fluxos excepcionais relevantes.

## 10.1 Convenções Utilizadas

| Elemento | Representação |
|---|---|
| Entrada | Início do fluxo de execução |
| Saída | Encerramento do fluxo de execução |
| Retângulo | Comando ou bloco de comandos sequenciais |
| Losango | Decisão ou condição |
| Seta contínua | Fluxo normal de execução |
| Seta tracejada | Fluxo excepcional |
| Nós | Elementos identificados numericamente |
| Arestas | Conexões entre os nós |

As condições relacionadas ao operador lógico && foram representadas separadamente, respeitando a avaliação de curto-circuito da linguagem Java.

## 10.2 Método calcularAcrescimo()

O método calcularAcrescimo() recebe a forma de pagamento, o subtotal e a quantidade de parcelas, retornando o valor do acréscimo.

O fluxo de execução considera:

- inicialização da variável acrescimo;
- seleção da forma de pagamento por meio do switch;
- pagamento via PIX;
- pagamento via crédito;
- verificação da quantidade de parcelas;
- aplicação dos percentuais de acréscimo;
- execução dos comandos break;
- execução do caso default;
- retorno do valor calculado;
- fluxo excepcional causado por pagamento nulo.

### Grafo de Fluxo de Controle

![Grafo calcularAcrescimo](diagramas/grafo_calcularAcrescimo.png)

[Consultar arquivo editável](diagramas/grafo_calcularAcrescimo.drawio)

### Fluxo Excepcional

Quando o parâmetro pagamento possui valor nulo, o comando switch provoca uma NullPointerException.

Como o método calcularAcrescimo() não possui tratamento interno de exceções, a exceção é propagada ao método chamador.

O grafo utiliza uma saída comum para representar o encerramento normal ou excepcional do método.

## 10.3 Método processar()

O método processar() recebe um vetor de preços, a forma de pagamento, a identificação de cliente VIP e a quantidade de parcelas.

Sua responsabilidade é calcular o subtotal, aplicar o desconto quando necessário, calcular o acréscimo e retornar o estado de aprovação do pedido.

O fluxo de execução considera:

- inicialização do subtotal;
- entrada no bloco try;
- execução do laço for;
- verificação dos preços;
- atualização do subtotal;
- verificação de cliente VIP;
- verificação do limite para aplicação do desconto;
- aplicação do desconto;
- chamada do método calcularAcrescimo();
- cálculo do valor total;
- verificação do valor total;
- atualização dos atributos;
- tratamento de exceções;
- retorno do estado de aprovação.

### Grafo de Fluxo de Controle

![Grafo processar](diagramas/grafo_processar.png.png)

[Consultar arquivo editável](diagramas/grafo_processar.drawio)

### Fluxos Excepcionais

Foram considerados dois fluxos excepcionais relevantes:

1. Acesso ao comprimento de um vetor de preços nulo.
2. Exceção durante a chamada do método calcularAcrescimo(), provocada por uma forma de pagamento nula.

Nos dois casos, o fluxo é direcionado ao bloco catch, responsável por capturar exceções do tipo RuntimeException.

Entretanto, o código original ignora a exceção e preserva os valores anteriores dos atributos ultimoTotal e aprovado.

Esse comportamento pode provocar a aprovação indevida de um pedido quando uma execução anterior foi concluída com sucesso.

## 10.4 Critérios de Modelagem

Os grafos foram elaborados agrupando comandos sequenciais em blocos quando não existia uma decisão intermediária.

Foram representados os fluxos excepcionais relevantes para os problemas identificados na análise estática.

A modelagem não pretende representar todas as possíveis exceções da plataforma Java, mas os desvios relevantes para o comportamento analisado.

---

# 11. Complexidade Ciclomática

A complexidade ciclomática é uma métrica utilizada para analisar a estrutura do fluxo de controle de um programa.

Essa métrica permite determinar a quantidade de caminhos linearmente independentes de um grafo e auxilia no planejamento dos testes de caixa branca.

A fórmula utilizada é:

**V(G) = E - N + 2P**

Onde:

| Símbolo | Significado |
|---|---|
| V(G) | Complexidade ciclomática |
| E | Quantidade de arestas |
| N | Quantidade de nós |
| P | Quantidade de componentes conectados |

Como cada método foi representado por um grafo conectado, considera-se P = 1.

---

## 11.1 Método calcularAcrescimo()

### Quantidade de Elementos

| Elemento | Quantidade |
|---|---:|
| Nós (N) | 13 |
| Arestas (E) | 16 |
| Componentes conectados (P) | 1 |

### Cálculo

```text
V(G) = E - N + 2P

V(G) = 16 - 13 + 2(1)

V(G) = 16 - 13 + 2

V(G) = 5
```

### Verificação Alternativa

O comando switch apresenta quatro possíveis saídas no grafo:

- pagamento via PIX;
- pagamento via crédito;
- caso default;
- fluxo excepcional causado por pagamento nulo.

Essas quatro saídas acrescentam três unidades à complexidade.

A condição referente à quantidade de parcelas acrescenta mais uma unidade.

```text
V(G) = 1 + (4 - 1) + 1

V(G) = 1 + 3 + 1

V(G) = 5
```

### Resultado

A complexidade ciclomática do método calcularAcrescimo() é igual a 5, considerando o fluxo excepcional representado no grafo.

Sem considerar o fluxo excepcional, a complexidade seria igual a 4.

---

## 11.2 Método processar()

### Quantidade de Elementos

| Elemento | Quantidade |
|---|---:|
| Nós (N) | 15 |
| Arestas (E) | 21 |
| Componentes conectados (P) | 1 |

### Cálculo

```text
V(G) = E - N + 2P

V(G) = 21 - 15 + 2(1)

V(G) = 21 - 15 + 2

V(G) = 8
```

### Verificação Alternativa

O grafo apresenta cinco decisões binárias:

| Decisão | Condição |
|---|---|
| D01 | Continuidade do laço for |
| D02 | Preço maior ou igual a zero |
| D03 | Cliente VIP |
| D04 | Subtotal superior a 100 |
| D05 | Total maior ou igual a zero |

Também foram considerados dois desvios excepcionais:

| Desvio | Descrição |
|---|---|
| EX01 | Acesso ao comprimento de um vetor de preços nulo |
| EX02 | Exceção durante a chamada do método calcularAcrescimo() |

Portanto:

```text
V(G) = 1 + 5 + 2

V(G) = 8
```

### Resultado

A complexidade ciclomática do método processar() é igual a 8, considerando os dois fluxos excepcionais representados no grafo.

Sem considerar os fluxos excepcionais, a complexidade seria igual a 6.

---

## 11.3 Comparação da Complexidade

| Método | Nós | Arestas | Componentes | V(G) |
|---|---:|---:|---:|---:|
| calcularAcrescimo() | 13 | 16 | 1 | 5 |
| processar() | 15 | 21 | 1 | 8 |

O método processar() apresenta maior complexidade ciclomática devido à presença de um laço de repetição, condições compostas, decisões e fluxos excepcionais.

A quantidade de caminhos estruturalmente independentes será utilizada como referência para a elaboração dos casos de teste.

Entretanto, a complexidade ciclomática não garante que todos os caminhos sejam executáveis utilizando apenas entradas comuns. A viabilidade de cada caminho deverá ser analisada durante o planejamento dos testes.


---

# 12. Caminhos Básicos Independentes

Os caminhos básicos independentes foram definidos a partir dos grafos de fluxo de controle e dos resultados da complexidade ciclomática.

Cada novo caminho apresenta pelo menos uma aresta que não foi percorrida pelos caminhos anteriores.

## 12.1 Método calcularAcrescimo()

A complexidade ciclomática do método é igual a 5.

| ID | Caminho | Descrição |
|---|---|---|
| CA01 | N1 → N2 → N3 → N4 → N5 → N11 → N12 | Pagamento via PIX |
| CA02 | N1 → N2 → N3 → N6 → N7 → N9 → N11 → N12 | Crédito com mais de uma parcela |
| CA03 | N1 → N2 → N3 → N6 → N8 → N9 → N11 → N12 | Crédito com uma parcela ou menos |
| CA04 | N1 → N2 → N3 → N10 → N11 → N12 | Forma de pagamento não reconhecida |
| CA05 | N1 → N2 → N3 → N13 → N12 | Pagamento nulo e propagação de exceção |

Os cinco caminhos permitem analisar as ramificações do switch, a condição referente à quantidade de parcelas e o fluxo excepcional.

Todos os caminhos podem ser executados por meio de entradas específicas.

## 12.2 Método processar()

A complexidade ciclomática do método é igual a 8.

| ID | Caminho | Descrição |
|---|---|---|
| PR01 | N1 → N2 → N3 → N7 → N10 → N11 → N12 → N14 → N15 | Vetor vazio e cliente não VIP |
| PR02 | N1 → N2 → N3 → N4 → N5 → N6 → N3 → N7 → N10 → N11 → N12 → N14 → N15 | Processamento de preço válido |
| PR03 | N1 → N2 → N3 → N4 → N6 → N3 → N7 → N10 → N11 → N12 → N14 → N15 | Processamento de preço negativo |
| PR04 | N1 → N2 → N3 → N7 → N8 → N10 → N11 → N12 → N14 → N15 | Cliente VIP sem desconto |
| PR05 | N1 → N2 → N3 → N4 → N5 → N6 → N3 → N7 → N8 → N9 → N10 → N11 → N12 → N14 → N15 | Cliente VIP com desconto |
| PR06 | N1 → N2 → N3 → N7 → N10 → N11 → N14 → N15 | Valor total que não atende à condição de aprovação |
| PR07 | N1 → N2 → N3 → N13 → N14 → N15 | Exceção causada por vetor de preços nulo |
| PR08 | N1 → N2 → N3 → N7 → N10 → N13 → N14 → N15 | Exceção causada por pagamento nulo |

## 12.3 Viabilidade dos Caminhos

Os caminhos foram definidos considerando a estrutura dos grafos e as decisões existentes no código original.

O caminho PR06 é estruturalmente válido, porém inviável com a implementação original do método calcularAcrescimo(), pois os preços negativos são ignorados, o desconto aplicado não torna o subtotal negativo e os acréscimos são não negativos.

Para exercitar esse caminho, será utilizado um objeto de teste que sobrescreve o método calcularAcrescimo(), retornando um valor negativo suficiente para tornar o total inferior a zero.

Essa estratégia permite testar isoladamente a condição de aprovação sem alterar o código-fonte original. Entretanto, não representa um comportamento alcançável pela implementação original em condições normais.

Os demais caminhos são viáveis mediante combinações específicas dos parâmetros.


## 12.4 Resumo dos Caminhos

| Método | Complexidade | Caminhos identificados |
|---|---:|---:|
| calcularAcrescimo() | 5 | 5 |
| processar() | 8 | 8 |
| Total | 13 | 13 |

Os caminhos identificados serão utilizados como referência para a elaboração da matriz de casos de teste.

---

# 13. Matriz de Casos de Teste

A matriz de casos de teste foi elaborada com base nos caminhos básicos independentes identificados nos grafos de fluxo de controle.

O objetivo é verificar o comportamento do código original, identificar falhas e fornecer uma referência para a comparação com a versão revisada.

## 13.1 Método calcularAcrescimo()

| ID | Caminho | Pagamento | Subtotal | Parcelas | Resultado esperado no original |
|---|---|---|---:|---:|---|
| CT01 | CA01 | PIX | 100,00 | 1 | 0,00 |
| CT02 | CA02 | CREDITO | 100,00 | 2 | 8,00 |
| CT03 | CA03 | CREDITO | 100,00 | 1 | 3,00 |
| CT04 | CA04 | DEBITO | 100,00 | 1 | 0,00 |
| CT05 | CA05 | null | 100,00 | 1 | NullPointerException |

## 13.2 Método processar()

| ID | Caminho | Preços | Pagamento | VIP | Parcelas | Retorno esperado no original | Total esperado |
|---|---|---|---|---|---:|---|---:|
| CT06 | PR01 | [] | PIX | Não | 1 | true | 0,00 |
| CT07 | PR02 | [150] | PIX | Não | 1 | true | 150,00 |
| CT08 | PR03 | [-50] | PIX | Não | 1 | true | 0,00 |
| CT09 | PR04 | [] | PIX | Sim | 1 | true | 0,00 |
| CT10 | PR05 | [150] | PIX | Sim | 1 | true | 135,00 |
| CT11 | PR06 | [] | PIX | Não | 1 | false | 0,00 |
| CT12 | PR07 | null | PIX | Não | 1 | false | 0,00 |
| CT13 | PR08 | [] | null | Não | 1 | false | 0,00 |

## 13.3 Pré-condições

Para garantir a independência dos testes, cada caso deverá utilizar uma nova instância da classe ProcessadorPedidos, com os seguintes valores iniciais:

- ultimoTotal = 0;
- aprovado = false.

O caso CT11 deverá utilizar um objeto de teste que sobrescreva o método calcularAcrescimo(), retornando -1,00.

Essa estratégia permite executar o caminho PR06 sem modificar o código original.

## 13.4 Casos de Teste Complementares

Além dos caminhos básicos independentes, foram definidos casos complementares para verificar condições de borda, entradas inválidas e problemas relacionados ao estado interno do objeto.

| ID | Cenário | Entrada | Comportamento esperado no original |
|---|---|---|---|
| CT14 | Limite do desconto VIP | Preços [100], PIX, VIP, 1 parcela | Aprovação e total de 100,00 |
| CT15 | Pagamento inválido | Preços [100], DEBITO, não VIP, 1 parcela | Aprovação e total de 100,00 |
| CT16 | Parcelas inválidas | Preços [100], CREDITO, não VIP, 0 parcelas | Aprovação e total de 103,00 |
| CT17 | Preços positivos e negativos | Preços [100, -50], PIX, não VIP, 1 parcela | Aprovação e total de 100,00 |
| CT18 | Preservação indevida do estado | Pedido válido de 200,00 seguido de pedido com vetor nulo | Segunda execução retorna true e mantém 200,00 |
| CT19 | Preservação indevida do estado | Pedido válido de 200,00 seguido de pedido com pagamento nulo | Segunda execução retorna true e mantém 200,00 |

Nos casos CT18 e CT19, as duas chamadas deverão utilizar a mesma instância da classe, permitindo verificar a preservação indevida do estado anterior.

## 13.5 Registro dos Resultados

Os testes automatizados foram executados utilizando JUnit 5 no IntelliJ IDEA.

| ID | Resultado observado | Status |
|---|---|---|
| CT01 | Acréscimo de 0,00 | Aprovado |
| CT02 | Acréscimo de 8,00 | Aprovado |
| CT03 | Acréscimo de 3,00 | Aprovado |
| CT04 | Acréscimo de 0,00 | Aprovado |
| CT05 | NullPointerException | Aprovado |
| CT06 | true e total de 0,00 | Aprovado |
| CT07 | true e total de 150,00 | Aprovado |
| CT08 | true e total de 0,00 | Aprovado |
| CT09 | true e total de 0,00 | Aprovado |
| CT10 | true e total de 135,00 | Aprovado |
| CT11 | false e total de 0,00 | Aprovado |
| CT12 | false e total de 0,00 | Aprovado |
| CT13 | false e total de 0,00 | Aprovado |
| CT14 | true e total de 100,00 | Aprovado |
| CT15 | true e total de 100,00 | Aprovado |
| CT16 | true e total de 103,00 | Aprovado |
| CT17 | true e total de 100,00 | Aprovado |
| CT18 | Segunda execução retorna true e mantém 200,00 | Aprovado |
| CT19 | Segunda execução retorna true e mantém 200,00 | Aprovado |

### Resumo da Execução

| Indicador | Resultado |
|---|---:|
| Total de testes | 19 |
| Testes aprovados | 19 |
| Testes reprovados | 0 |
| Taxa de sucesso | 100% |
| Tempo de execução | 1,478 segundos |
| Código de saída | 0 |

### Evidência da Execução

![Testes automatizados do código original](evidencias/testes_junit_original.png)

A imagem acima constitui a evidência de execução dos casos CT01 a CT19.

Todos os testes apresentaram resultados compatíveis com o comportamento esperado do código original.

A aprovação dos testes não significa que o sistema esteja livre de falhas, pois parte dos testes foi elaborada especificamente para reproduzir os problemas identificados durante a análise estática.

O caso CT11 foi executado com um objeto de teste que sobrescreve o método calcularAcrescimo(), permitindo exercitar um caminho estruturalmente inviável na implementação original.

---

# 14. Reprodução das Falhas

Os testes realizados na versão original permitiram reproduzir os problemas identificados durante a análise estática.

| Caso de teste | Problema reproduzido | Resultado observado |
|---|---|---|
| CT04 | Pagamento não reconhecido | Retorno de acréscimo igual a zero |
| CT05 | Pagamento nulo | Ocorrência de NullPointerException |
| CT06 | Pedido vazio | Aprovação indevida |
| CT08 | Preço negativo | Preço ignorado e pedido aprovado |
| CT09 | Pedido vazio de cliente VIP | Aprovação indevida |
| CT15 | Forma de pagamento inválida | Pedido aprovado |
| CT16 | Quantidade de parcelas inválida | Pedido aprovado com acréscimo |
| CT17 | Pedido com preço negativo | Processamento parcial e aprovação |
| CT18 | Preservação do estado anterior | Aprovação indevida após exceção |
| CT19 | Preservação do estado anterior | Aprovação indevida após exceção |

Os resultados demonstram que o código original apresenta problemas de validação, tratamento de exceções e controle de estado.

Essas ocorrências foram utilizadas como referência para o desenvolvimento da versão revisada.

---

# 15. Revisão e Correção do Código

A versão revisada foi desenvolvida em um arquivo separado, preservando integralmente o código original.

- [Código original](original/ProcessadorPedidos.java)
- [Código revisado](revisado/ProcessadorPedidosRevisado.java)

## 15.1 Melhorias Implementadas

| Problema identificado | Correção implementada |
|---|---|
| Ausência de validação do pagamento | Validação das formas de pagamento permitidas |
| Pagamento nulo | Tratamento por meio de IllegalArgumentException |
| Parcelas inválidas | Validação da quantidade de parcelas |
| Preços negativos | Rejeição integral do pedido |
| Vetor de preços nulo | Validação antes do processamento |
| Vetor de preços vazio | Rejeição do pedido |
| Valores infinitos ou NaN | Validação utilizando Double.isFinite() |
| Exceções ignoradas | Registro de mensagens de erro |
| Preservação do estado anterior | Reinicialização dos atributos |
| Imprecisão monetária | Utilização de BigDecimal nos cálculos |
| Valores fixos no código | Utilização de constantes |
| Ausência de documentação | Inclusão de comentários e JavaDoc |
| Responsabilidades concentradas | Separação dos métodos de validação |
| Atribuições redundantes | Simplificação das operações |

## 15.2 Organização do Código Revisado

A classe ProcessadorPedidosRevisado foi organizada em métodos com responsabilidades específicas.

| Método | Responsabilidade |
|---|---|
| calcularAcrescimo() | Validar os parâmetros e retornar o acréscimo |
| processar() | Coordenar o processamento do pedido |
| calcularAcrescimoMonetario() | Realizar o cálculo decimal do acréscimo |
| validarPagamento() | Validar a forma de pagamento e as parcelas |
| validarPrecos() | Validar o vetor e os preços dos produtos |
| getUltimoTotal() | Retornar o total registrado |

Essa organização melhora a legibilidade e facilita a manutenção do código.

## 15.3 Tratamento de Exceções

Na versão original, as exceções do tipo RuntimeException eram capturadas e ignoradas, permitindo a preservação indevida dos atributos.

Na versão revisada, as entradas inválidas são identificadas antes dos cálculos.

As falhas de validação são tratadas por meio de IllegalArgumentException. Durante o processamento, uma mensagem informa o motivo da rejeição do pedido.

Quando ocorre uma falha de validação:

- o pedido retorna false;
- o atributo aprovado permanece false;
- o atributo ultimoTotal permanece igual a zero;
- uma mensagem informa o motivo da rejeição.

## 15.4 Critérios Adotados na Revisão

Como o código original não apresenta todas as regras de validação de forma explícita, foram adotados os seguintes critérios:

- somente PIX e CREDITO são aceitos;
- a quantidade de parcelas deve ser maior ou igual a um;
- pagamentos via PIX não permitem parcelamento;
- pedidos vazios ou nulos são rejeitados;
- pedidos com qualquer preço inválido são rejeitados;
- valores monetários são arredondados para duas casas decimais;
- pedidos rejeitados não preservam resultados anteriores.

As taxas de acréscimo e as condições de aplicação do desconto VIP foram mantidas.

---

# 16. Testes Automatizados da Versão Revisada

Os testes da versão revisada foram desenvolvidos utilizando JUnit 5.

O objetivo foi verificar as correções implementadas e confirmar a preservação das regras de negócio válidas.

[Consultar código dos testes revisados](testes/ProcessadorPedidosRevisadoTest.java)

## 16.1 Casos de Teste Correspondentes

| ID | Cenário | Resultado esperado | Resultado observado | Status |
|---|---|---|---|---|
| CT01 | Pagamento PIX | Acréscimo de 0,00 | 0,00 | Aprovado |
| CT02 | Crédito parcelado | Acréscimo de 8,00 | 8,00 | Aprovado |
| CT03 | Crédito à vista | Acréscimo de 3,00 | 3,00 | Aprovado |
| CT04 | Pagamento não reconhecido | IllegalArgumentException | IllegalArgumentException | Aprovado |
| CT05 | Pagamento nulo | IllegalArgumentException | IllegalArgumentException | Aprovado |
| CT06 | Vetor vazio | false e total de 0,00 | false e 0,00 | Aprovado |
| CT07 | Preço válido | true e total de 150,00 | true e 150,00 | Aprovado |
| CT08 | Preço negativo | false e total de 0,00 | false e 0,00 | Aprovado |
| CT09 | Cliente VIP com vetor vazio | false e total de 0,00 | false e 0,00 | Aprovado |
| CT10 | Cliente VIP com desconto | true e total de 135,00 | true e 135,00 | Aprovado |
| CT11 | Total negativo com objeto de teste | Não aplicável | Não aplicável | N/A |
| CT12 | Vetor nulo | false e total de 0,00 | false e 0,00 | Aprovado |
| CT13 | Pagamento nulo | false e total de 0,00 | false e 0,00 | Aprovado |
| CT14 | Limite do desconto VIP | true e total de 100,00 | true e 100,00 | Aprovado |
| CT15 | Pagamento inválido | false e total de 0,00 | false e 0,00 | Aprovado |
| CT16 | Parcelas inválidas | false e total de 0,00 | false e 0,00 | Aprovado |
| CT17 | Preços positivos e negativos | false e total de 0,00 | false e 0,00 | Aprovado |
| CT18 | Estado anterior com vetor nulo | false e total de 0,00 na segunda execução | false e 0,00 | Aprovado |
| CT19 | Estado anterior com pagamento nulo | false e total de 0,00 na segunda execução | false e 0,00 | Aprovado |

O caso CT11 não foi repetido na versão revisada, pois a estrutura original que exigia a utilização de um objeto de teste foi substituída pelas validações anteriores ao cálculo.

## 16.2 Casos de Teste Adicionais

| ID | Cenário | Entrada | Resultado esperado | Resultado observado | Status |
|---|---|---|---|---|---|
| CT20 | Preço NaN | [NaN], PIX | false e 0,00 | false e 0,00 | Aprovado |
| CT21 | Preço infinito | [Infinity], PIX | false e 0,00 | false e 0,00 | Aprovado |
| CT22 | PIX parcelado | [100], PIX, 2 parcelas | false e 0,00 | false e 0,00 | Aprovado |
| CT23 | Precisão monetária | [0.1, 0.2], PIX | true e 0,30 | true e 0,30 | Aprovado |
| CT24 | Arredondamento monetário | [10.555], PIX | true e 10,56 | true e 10,56 | Aprovado |
| CT25 | Subtotal negativo | PIX, subtotal -100 | IllegalArgumentException | IllegalArgumentException | Aprovado |
| CT26 | Crédito parcelado | [100], CREDITO, 2 parcelas | true e 108,00 | true e 108,00 | Aprovado |
| CT27 | Crédito à vista | [100], CREDITO, 1 parcela | true e 103,00 | true e 103,00 | Aprovado |

Nos testes adicionais de processamento, foi utilizado um cliente não VIP. Quando não indicada outra quantidade, foi utilizada uma parcela.

Cada teste utilizou uma nova instância da classe, exceto os casos destinados à verificação do estado anterior, que realizaram duas chamadas na mesma instância.

## 16.3 Resultado da Execução

| Indicador | Resultado |
|---|---:|
| Testes executados | 26 |
| Testes aprovados | 26 |
| Testes reprovados | 0 |
| Taxa de sucesso | 100% |
| Tempo de execução | 1,282 segundos |
| Código de saída | 0 |

### Evidência

![Testes da versão revisada](evidencias/testes_junit_revisado.png)

Os resultados observados foram confirmados pelas asserções dos testes automatizados.

---

# 17. Evidências de Execução

As evidências foram armazenadas na pasta evidencias do projeto.

## 17.1 Testes da Versão Original

![Testes do código original](evidencias/testes_junit_original.png)

Foram executados 19 testes para verificar o comportamento original e reproduzir as falhas identificadas.

## 17.2 Testes da Versão Revisada

![Testes do código revisado](evidencias/testes_junit_revisado.png)

Foram executados 26 testes para verificar as correções e as regras de negócio preservadas.

## 17.3 Execução Completa pelo Maven

As duas classes de teste foram executadas conjuntamente utilizando Maven.

![Execução completa dos testes](evidencias/testes_maven_completo.png)

| Indicador | Resultado |
|---|---:|
| Testes da versão original | 19 |
| Testes da versão revisada | 26 |
| Total de testes executados | 45 |
| Testes aprovados | 45 |
| Falhas | 0 |
| Erros | 0 |
| Testes ignorados | 0 |
| Taxa de sucesso | 100% |
| Tempo total do Maven | 4,065 segundos |
| Resultado da compilação e testes | BUILD SUCCESS |

As mensagens de rejeição apresentadas no console fazem parte do comportamento esperado da versão revisada durante os testes com entradas inválidas.

Alguns caracteres acentuados apresentaram problemas de exibição no console do Maven, sem interferir nos resultados dos testes.

---

# 18. Comparação entre o Código Original e o Revisado

## 18.1 Comparação Funcional

| Cenário | Código original | Código revisado |
|---|---|---|
| Pagamento PIX válido | Sem acréscimo | Sem acréscimo |
| Crédito à vista | Acréscimo de 3% | Acréscimo de 3% |
| Crédito parcelado | Acréscimo de 8% | Acréscimo de 8% |
| Cliente VIP com subtotal superior a 100 | Desconto de 10% | Desconto de 10% |
| Cliente VIP com subtotal igual a 100 | Sem desconto | Sem desconto |
| Pagamento inválido | Pedido aprovado | Pedido rejeitado |
| Parcelas inválidas | Pedido aprovado | Pedido rejeitado |
| Vetor vazio | Pedido aprovado | Pedido rejeitado |
| Preço negativo | Preço ignorado | Pedido rejeitado |
| Pedido inválido após pedido válido | Pode manter aprovação anterior | Pedido rejeitado e estado reiniciado |
| Pagamento nulo no cálculo de acréscimo | NullPointerException | IllegalArgumentException |

## 18.2 Comparação Técnica

| Critério | Código original | Código revisado |
|---|---|---|
| Validação de entradas | Insuficiente | Validações específicas |
| Tratamento de exceções | Exceções ignoradas | Falhas de validação tratadas e registradas |
| Controle de estado | Pode preservar resultados anteriores | Estado reiniciado a cada processamento |
| Precisão monetária | Operações com double | Cálculos intermediários com BigDecimal |
| Documentação | Limitada | Comentários e JavaDoc |
| Organização | Responsabilidades concentradas | Métodos com responsabilidades específicas |
| Constantes | Valores inseridos diretamente | Constantes para taxas e limites |
| Manutenção | Dificultada pela concentração de responsabilidades | Facilitada pela separação dos métodos |

## 18.3 Comparação dos Testes

| Indicador | Original | Revisado |
|---|---:|---:|
| Testes executados | 19 | 26 |
| Testes aprovados | 19 | 26 |
| Testes reprovados | 0 | 0 |
| Taxa de sucesso | 100% | 100% |

Apesar de ambas as versões apresentarem 100% de aprovação nos testes, os objetivos das verificações são diferentes.

Na versão original, os testes foram elaborados para confirmar o comportamento existente, incluindo suas falhas.

Na versão revisada, os testes foram elaborados para verificar as correções e a preservação das funcionalidades válidas.

Os resultados demonstram que os problemas reproduzidos nos testes correspondentes foram tratados na versão revisada.

---

# 19. Instruções de Execução

## 19.1 Pré-requisitos

Para executar o projeto, são necessários:

- Java JDK 21;
- Apache Maven;
- Git, caso o projeto seja obtido pelo GitHub;
- IntelliJ IDEA ou outro ambiente compatível com Java e Maven.

O projeto utiliza JUnit 5.11.4 para a execução dos testes automatizados.

## 19.2 Execução pelo IntelliJ IDEA

1. Abrir o IntelliJ IDEA.
2. Selecionar a opção Open.
3. Abrir a pasta principal do projeto.
4. Aguardar o carregamento do Maven.
5. Verificar se o JDK 21 está configurado.
6. Abrir a janela Maven.
7. Expandir a seção Lifecycle.
8. Executar a opção clean.
9. Executar a opção test.

O Maven realizará a compilação das versões original e revisada e executará os testes automatizados.

## 19.3 Execução pelo Terminal

Com o Maven instalado e configurado, acessar a pasta principal do projeto e executar:

```bash
mvn clean test
```

## 19.4 Execução Individual

Para executar somente os testes da versão original:

```bash
mvn -Dtest=ProcessadorPedidosOriginalTest test
```

Para executar somente os testes da versão revisada:

```bash
mvn -Dtest=ProcessadorPedidosRevisadoTest test
```

Também é possível executar as classes individualmente pelo IntelliJ IDEA.

## 19.5 Resultado Esperado

Ao executar todos os testes, espera-se obter:

```text
Tests run: 45, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
```

## 19.6 Configuração do Maven

O arquivo pom.xml possui as seguintes configurações:

| Configuração | Versão ou diretório |
|---|---|
| Java | 21 |
| JUnit Jupiter | 5.11.4 |
| Maven Compiler Plugin | 3.13.0 |
| Maven Surefire Plugin | 3.5.2 |
| Build Helper Maven Plugin | 3.6.0 |
| Código original | original/ |
| Código revisado | revisado/ |
| Código de testes | testes/ |

O plugin Build Helper permite incluir o diretório revisado como uma pasta adicional de código-fonte.

---

# 20. Limitações

O projeto apresenta algumas limitações relacionadas ao escopo da análise e aos testes realizados.

- Os grafos foram elaborados exclusivamente para os métodos do código original solicitados na atividade.
- Foram modelados os fluxos excepcionais relevantes para os problemas identificados, sem representar todas as possíveis exceções da plataforma Java.
- O caminho PR06 não é alcançável pela implementação original sem a utilização de um objeto de teste.
- A versão revisada utiliza BigDecimal nos cálculos internos, mas mantém double nos parâmetros e retornos para preservar a compatibilidade da interface.
- As mensagens de erro são registradas no console, sem utilização de uma ferramenta especializada de logging.
- Não foram realizados testes de desempenho, concorrência ou integração com sistemas externos.
- Não foi utilizada uma ferramenta automatizada para medir o percentual de cobertura de código.
- A aprovação dos testes não garante a ausência de falhas em cenários não avaliados.

Essas limitações não impedem a realização dos objetivos definidos para a atividade, mas representam possibilidades de melhorias futuras.

---

# 21. Conclusão

A realização deste projeto permitiu aplicar técnicas de análise estática e testes de caixa branca em um código Java legado responsável pelo processamento de pedidos.

Durante a análise, foram identificados problemas relacionados à validação de entradas, ao tratamento de exceções, à precisão dos cálculos monetários e ao controle de estado.

A construção dos grafos de fluxo de controle possibilitou compreender a estrutura dos métodos e calcular suas respectivas complexidades ciclomáticas.

Foram identificados cinco caminhos independentes no método calcularAcrescimo() e oito caminhos independentes no método processar(), considerando os fluxos excepcionais modelados.

A partir desses caminhos, foram elaborados testes automatizados para verificar o comportamento original e reproduzir as falhas identificadas.

Posteriormente, foi desenvolvida uma versão revisada com melhorias na validação, organização, documentação, precisão monetária e tratamento de erros.

Ao final, foram executados 45 testes automatizados, sendo 19 referentes à versão original e 26 referentes à versão revisada. Todos foram aprovados.

Os resultados demonstram que as correções foram eficazes nos cenários avaliados e que as principais regras de negócio válidas foram preservadas.

A atividade contribuiu para compreender a importância dos testes de software na identificação de falhas, na manutenção de sistemas e na melhoria da qualidade do código.

---

# 22. Referências

- MCCABE, Thomas J. A Complexity Measure. IEEE Transactions on Software Engineering, 1976.

- PRESSMAN, Roger S.; MAXIM, Bruce R. Engenharia de Software: Uma Abordagem Profissional.

- ORACLE. Java SE 21 Documentation. Disponível em: https://docs.oracle.com/en/java/javase/21/

- ORACLE. BigDecimal — Java SE 21 API. Disponível em: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/math/BigDecimal.html

- JUNIT. JUnit 5 User Guide. Disponível em: https://junit.org/junit5/docs/5.11.4/user-guide/

- APACHE MAVEN. Maven Documentation. Disponível em: https://maven.apache.org/guides/

- DRAW.IO. Documentação oficial. Disponível em: https://www.drawio.com/doc/

- OHATA, Daniel. Enunciado da atividade de Teste de Caixa Branca. Centro Universitário Facens, 2026.

---
