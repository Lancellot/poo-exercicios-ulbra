# Sistema de Gerenciamento de Veículos

## Descrição
Sistema simples de gerenciamento de veículos desenvolvido em Java utilizando conceitos de orientação a objetos, incluindo classes abstratas, herança e métodos de acesso.

## Estrutura do Projeto

### Arquivos
- `Veiculo.java` - Classe abstrata base
- `Carro.java` - Classe que representa um carro
- `Moto.java` - Classe que representa uma moto
- `Main.java` - Classe principal para executar o programa

## Funcionalidades

### Classe Veiculo (Abstrata)
- Atributos públicos: marca, modelo
- Atributo privado: ano
- Método abstrato: informacoesVeiculo()
- Métodos de acesso: getAno() e setAno()

### Classe Carro
- Herda de Veiculo
- Atributo adicional: numeroPortas
- Implementa o método informacoesVeiculo()

### Classe Moto
- Herda de Veiculo
- Atributo privado: cilindrada
- Métodos de acesso: getCilindrada() e setCilindrada()
- Implementa o método informacoesVeiculo()

## Como Executar

### Pré-requisitos
- Java JDK 8 ou superior instalado
- Terminal ou Prompt de Comando

### Passos para Compilar e Executar

1. Abra o terminal na pasta do projeto

2. Compile todos os arquivos Java:
```bash
javac Veiculo.java Carro.java Moto.java Main.java
```

3. Execute o programa:
```bash
java Main
```

### Saída Esperada
```
Informacoes do Carro:
Marca: Toyota
Modelo: Corolla
Ano: 2023
Numero de Portas: 4

Informacoes da Moto:
Marca: Honda
Modelo: CB 500
Ano: 2022
Cilindrada: 500cc
```

## Conceitos Aplicados
- Classe Abstrata
- Herança
- Encapsulamento
- Métodos de Acesso (Getters e Setters)
- Polimorfismo

## Autor
Desenvolvido como atividade avaliativa de Programação Orientada a Objetos