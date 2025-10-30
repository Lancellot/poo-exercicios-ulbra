# Atividade de Programação em Java

Este repositório contém 7 programas Java desenvolvidos para praticar conceitos fundamentais de programação, incluindo entrada/saída de dados, estruturas condicionais, loops e manipulação de arrays.

## 📋 Índice

1. [Calculadora de Desconto](#1-calculadora-de-desconto)
2. [Calculadora de ITBI](#2-calculadora-de-itbi)
3. [Sistema de Avaliação](#3-sistema-de-avaliação)
4. [Calculadora de Aposentadoria](#4-calculadora-de-aposentadoria)
5. [Circuito de Resistências](#5-circuito-de-resistências)
6. [Sistema de Login](#6-sistema-de-login)
7. [Gerador de Tabuada](#7-gerador-de-tabuada)

## 🚀 Como Executar

### Pré-requisitos
- Java JDK 8 ou superior instalado
- Variável de ambiente JAVA_HOME configurada

### Compilação e Execução

Para compilar qualquer programa:
```bash
javac NomeDoPrograma.java
```

Para executar:
```bash
java NomeDoPrograma
```

## 📚 Descrição dos Programas

### 1. Calculadora de Desconto
**Arquivo:** `CalculadoraDesconto.java`

Programa que calcula o desconto de um produto com base em sua porcentagem.

**Funcionalidades:**
- Recebe o valor do produto
- Recebe a porcentagem de desconto
- Calcula e exibe o valor do desconto
- Mostra o preço final após o desconto

**Como executar:**
```bash
javac CalculadoraDesconto.java
java CalculadoraDesconto
```

**Exemplo de uso:**
```
Digite o valor do produto: R$ 100.00
Digite a porcentagem de desconto: 15
```

---

### 2. Calculadora de ITBI
**Arquivo:** `CalculadoraITBI.java`

Calcula o Imposto de Transmissão de Bens Imóveis (ITBI) baseado no maior valor entre o valor de transação e o valor venal.

**Funcionalidades:**
- Utiliza interface gráfica (JOptionPane)
- Recebe o valor de transação do imóvel
- Recebe o valor venal do imóvel
- Recebe a porcentagem do ITBI
- Calcula o imposto sobre o maior valor

**Como executar:**
```bash
javac CalculadoraITBI.java
java CalculadoraITBI
```

---

### 3. Sistema de Avaliação
**Arquivo:** `SistemaAvaliacao.java`

Sistema que calcula a média de um aluno e determina se está aprovado ou reprovado.

**Funcionalidades:**
- Interface gráfica com JOptionPane
- Recebe notas de duas provas e um trabalho
- Calcula a média aritmética
- Indica aprovação (média >= 6) ou reprovação

**Como executar:**
```bash
javac SistemaAvaliacao.java
java SistemaAvaliacao
```

**Critério de aprovação:** Média >= 6.0

---

### 4. Calculadora de Aposentadoria
**Arquivo:** `CalculadoraAposentadoria.java`

Verifica se uma pessoa pode se aposentar segundo as regras brasileiras.

**Funcionalidades:**
- Recebe idade, sexo e anos de contribuição
- Verifica aposentadoria por idade
- Verifica aposentadoria por tempo de contribuição
- Informa quantos anos faltam caso não possa aposentar

**Regras implementadas:**
- **Homens:** 65 anos de idade (mínimo 15 de contribuição) OU 35 anos de contribuição
- **Mulheres:** 62 anos de idade (mínimo 15 de contribuição) OU 30 anos de contribuição

**Como executar:**
```bash
javac CalculadoraAposentadoria.java
java CalculadoraAposentadoria
```

---

### 5. Circuito de Resistências
**Arquivo:** `CircuitoResistencias.java`

Calcula a resistência equivalente de um circuito em série e identifica a maior e menor resistência.

**Funcionalidades:**
- Recebe o valor de 4 resistências
- Calcula a resistência equivalente (soma em série)
- Identifica a maior resistência
- Identifica a menor resistência

**Fórmula:** Req = R1 + R2 + R3 + R4 (resistências em série)

**Como executar:**
```bash
javac CircuitoResistencias.java
java CircuitoResistencias
```

---

### 6. Sistema de Login
**Arquivo:** `SistemaLogin.java`

Simula um sistema de autenticação com limite de tentativas.

**Funcionalidades:**
- Solicita login e senha
- Compara com credenciais predefinidas ("java8")
- Permite até 3 tentativas
- Fornece mensagens de erro específicas
- Bloqueia acesso após tentativas esgotadas

**Credenciais do sistema:**
- Login: `java8`
- Senha: `java8`

**Como executar:**
```bash
javac SistemaLogin.java
java SistemaLogin
```

---

### 7. Gerador de Tabuada
**Arquivo:** `GeradorTabuada.java`

Gera e exibe a tabuada de multiplicação de um número.

**Funcionalidades:**
- Recebe um número do usuário
- Gera a tabuada de 1 a 10
- Apresenta os resultados formatados

**Como executar:**
```bash
javac GeradorTabuada.java
java GeradorTabuada
```

**Exemplo de saída:**
```
5 x  1 = 5
5 x  2 = 10
5 x  3 = 15
...
5 x 10 = 50
```

## 🛠️ Tecnologias Utilizadas

- **Java SE 8+**
- **Scanner** - Para entrada de dados via console
- **JOptionPane** - Para interface gráfica de entrada/saída
- **Estruturas de controle** - if/else, for, while
- **Arrays** - Para manipulação de múltiplos valores

## 📦 Estrutura do Projeto

```
projeto-java/
│
├── CalculadoraDesconto.java
├── CalculadoraITBI.java
├── SistemaAvaliacao.java
├── CalculadoraAposentadoria.java
├── CircuitoResistencias.java
├── SistemaLogin.java
├── GeradorTabuada.java
└── README.md
```

## ✅ Checklist de Avaliação

- [x] Corretude do código em relação aos requisitos
- [x] Organização e clareza do código
- [x] Comentários e documentação adequados
- [x] Utilização apropriada de Scanner e JOptionPane
- [x] Implementação de estruturas de controle
- [x] Formatação adequada de saída
- [x] README.md completo com instruções

## 👨‍💻 Autor

Assis Pires Neto
PROGRAMAÇÃO ORIENTADA A OBJETOS

## 📝 Licença

Este projeto foi desenvolvido para fins educacionais como parte da disciplina de Programação em Java.

---