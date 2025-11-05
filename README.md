# 🍔 Sistema FastFood - Padrão Facade

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://www.oracle.com/java/)
[![Build](https://img.shields.io/badge/Build-Passing-brightgreen.svg)]()

Sistema de pedidos simplificado para lanchonete de fast-food, demonstrando a implementação do padrão de design **Facade** (Fachada).

## 📋 Sobre o Projeto

Este projeto foi desenvolvido como atividade prática da disciplina de **Engenharia de Software III** sobre os **Padrões de Design** e implementa o padrão estrutural **Facade**, que fornece uma interface simplificada para um subsistema complexo de criação de combos de fast-food.

### 🎯 Objetivo

Demonstrar como o padrão Facade pode simplificar a interação com múltiplos subsistemas, escondendo a complexidade de criação de objetos e oferecendo uma API limpa e intuitiva para o cliente.

## 🏗️ Arquitetura

### Padrão Facade Implementado

```
           ┌────────┐
           │  Main  │  ← Cliente (não conhece subsistemas)
           └───┬────┘
               │ usa
               ▼
       ┌───────────────┐
       │  ComboFacade  │  ← Facade (interface simplificada)
       └───────┬───────┘
               │ coordena
               ▼
┌─────────────────────────────┐
│         Subsistemas         │
│  ┌────────┐  ┌────────┐     │
│  │ Burger │  │ Bebida │     │
│  └────────┘  └────────┘     │
│  ┌────────────┐  ┌───────┐  │
│  │ Sobremesa  │  │ Combo │  │
│  └────────────┘  └───────┘  │
└─────────────────────────────┘
```

### Estrutura de Pacotes

```
br.fastfood/
├── app/
│   └── Main.java              # Cliente - Interface console
├── facade/
│   └── ComboFacade.java       # Facade - Simplifica criação de combos
└── model/
    ├── ItemCombo.java         # Interface comum
    ├── Burger.java            # Hambúrgueres
    ├── Bebida.java            # Bebidas
    ├── Sobremesa.java         # Sobremesas
    └── Combo.java             # Agregador de itens
```

## ✨ Funcionalidades

- ✅ Criação simplificada de combos pré-definidos
- ✅ Cálculo automático de preços
- ✅ Exibição formatada de itens
- ✅ Menu interativo no console
- ✅ Validação de entradas inválidas
- ✅ Documentação JavaDoc completa
- ✅ Testes unitários com JUnit 5

## 🍽️ Combos Disponíveis

| Código | Nome | Itens | Preço Total |
|--------|------|-------|-------------|
| 1 | **Combo Master** | Big Cheddar + Coca-Cola + Sundae | R$ 35,90 |
| 2 | **Super Combo** | Mega Bacon + Guaraná + Torta de Maçã | R$ 32,50 |
| 3 | **Combo Kids** | Mini Burger + Suco Laranja + Sorvete | R$ 22,90 |
| 4 | **Chicken Deluxe** | Chicken Deluxe + Fanta Laranja + Brownie | R$ 35,00 |

## 🚀 Como Executar

### Pré-requisitos

- Java 21 ou superior
- Maven 3.6+ (opcional, para testes)

### Compilação e Execução

#### Opção 1: Usando Java diretamente

```bash
# Navegar até o diretório do projeto
cd FastFood

# Compilar
javac -d target/classes -sourcepath src/main/java src/main/java/br/fastfood/app/Main.java

# Executar
java -cp target/classes br.fastfood.app.Main
```

#### Opção 2: Usando Maven

```bash
# Compilar o projeto
mvn clean compile

# Executar a aplicação
mvn exec:java -Dexec.mainClass="br.fastfood.app.Main"
```

#### Opção 3: Usando IDE

1. Importe o projeto na sua IDE (IntelliJ IDEA, Eclipse, VS Code)
2. Localize a classe `Main.java`
3. Execute com `Run` ou `Ctrl+Shift+F10` (IntelliJ) / `F11` (Eclipse)

## 📸 Demonstração

```
==============================
╔════════════════════════════╗
║    LANCHONETE FAST-FOOD    ║
╚════════════════════════════╝

======= MENU DE COMBOS =======
1 - Combo Master    (R$ 35,90)
2 - Super Combo     (R$ 32,50)
3 - Combo Kids      (R$ 22,90)
0 - Sair

Sua escolha: 1

======= Detalhes do Pedido =======
Burger      : Big Cheddar (R$ 18,00)
Bebida      : Coca-Cola (R$ 8,00)
Sobremesa   : Sundae (R$ 9,90)
==================================

($) Total a pagar: R$ 35,90
```

## 🧪 Testes

O projeto inclui **41 testes unitários** cobrindo todas as classes do sistema.

### Executar Testes

```bash
# Executar todos os testes
mvn test

# Executar teste específico
mvn test -Dtest=BurgerTest
mvn test -Dtest=ComboFacadeTest

# Gerar relatório de cobertura
mvn test jacoco:report
```

### Classes de Teste

- `BurgerTest` - 7 testes
- `BebidaTest` - 7 testes
- `SobremesaTest` - 7 testes
- `ComboTest` - 8 testes
- `ComboFacadeTest` - 12 testes

Para mais detalhes, consulte [README_TESTES.md](README_TESTES.md).

## 📚 Conceitos Aplicados

### Padrões de Design

- **Facade**: Simplifica interface de subsistemas complexos
- **Interface Segregation**: Interface `ItemCombo` define contrato comum
- **Dependency Inversion**: `Combo` depende de abstrações, não implementações

### Princípios SOLID

- **Single Responsibility**: Cada classe tem uma única responsabilidade
- **Open/Closed**: Fácil adicionar novos combos sem modificar código existente
- **Liskov Substitution**: Qualquer `ItemCombo` pode substituir outro
- **Interface Segregation**: Interface mínima e focada
- **Dependency Inversion**: Alto nível não depende de baixo nível

### Boas Práticas Java

- ✅ Imutabilidade com `final`
- ✅ Documentação JavaDoc
- ✅ Convenções de nomenclatura
- ✅ Organização em pacotes lógicos
- ✅ Tratamento de erros
- ✅ Formatação consistente

## 🔧 Tecnologias Utilizadas

- **Java 21** - Linguagem de programação
- **JUnit 5** - Framework de testes
- **Maven** - Gerenciamento de dependências e build
- **Git** - Controle de versão

## 📖 Documentação

### Gerar JavaDoc

```bash
mvn javadoc:javadoc
```

A documentação será gerada em `target/site/apidocs/index.html`.

### Arquivos de Documentação

- [README.md](README.md) - Este arquivo
- [README_TESTES.md](README_TESTES.md) - Guia completo de testes

## 🎓 Aprendizados

### Vantagens do Padrão Facade

✅ **Simplicidade**: Interface mais fácil de usar e entender  
✅ **Desacoplamento**: Cliente isolado da complexidade interna  
✅ **Manutenibilidade**: Mudanças internas não afetam clientes  
✅ **Testabilidade**: Facilita testes mockando o facade  
✅ **Organização**: Promove divisão em camadas  

### Quando Usar Facade

- Sistema complexo com muitas dependências
- Necessidade de ponto de entrada unificado
- Redução de acoplamento entre camadas
- Simplificação de casos de uso comuns

## 🔄 Extensibilidade

### Como Adicionar um Novo Combo

1. Edite `ComboFacade.java`:
```java
case 5 -> combo = new Combo(
    new Burger("Novo Burger", 20.00),
    new Bebida("Nova Bebida", 8.00),
    new Sobremesa("Nova Sobremesa", 10.00));
```

2. Atualize o menu em `Main.java`

**Apenas 2 arquivos precisam ser modificados!** ✨

### Como Adicionar um Novo Tipo de Item

Implemente a interface `ItemCombo`:

```java
public class Acompanhamento implements ItemCombo {
    private final String nome;
    private final double preco;
    
    // Implementar getNome() e getPreco()
}
```

## 📊 Diagrama UML

```mermaid
classDiagram
    class ItemCombo {
        <<interface>>
        +getNome() String
        +getPreco() double
    }
    
    class Burger {
        -nome: String
        -preco: double
        +getNome() String
        +getPreco() double
    }
    
    class Bebida {
        -nome: String
        -preco: double
        +getNome() String
        +getPreco() double
    }
    
    class Sobremesa {
        -nome: String
        -preco: double
        +getNome() String
        +getPreco() double
    }
    
    class Combo {
        -burger: ItemCombo
        -bebida: ItemCombo
        -sobremesa: ItemCombo
        +getPrecoTotal() double
    }
    
    class ComboFacade {
        -combo: Combo
        +criarCombo(int)
        +exibirItens()
        +getPrecoTotal() double
    }
    
    class Main {
        +main(String[])
    }
    
    ItemCombo <|.. Burger
    ItemCombo <|.. Bebida
    ItemCombo <|.. Sobremesa
    Combo o-- ItemCombo
    ComboFacade *-- Combo
    Main ..> ComboFacade
```

## 🤝 Contribuindo

Este é um projeto acadêmico, mas sugestões são bem-vindas!

1. Fork o projeto
2. Crie uma branch para sua feature (`git checkout -b feature/NovaFuncionalidade`)
3. Commit suas mudanças (`git commit -m 'Adiciona nova funcionalidade'`)
4. Push para a branch (`git push origin feature/NovaFuncionalidade`)
5. Abra um Pull Request

## 👤 Autor

**Caio**

- GitHub: [@CaioGS06](https://github.com/caiogs06)
- Email: caiogreiffo@gmail.com

## 🙏 Agradecimentos

- Prof. Ms. Claudio Souza Nunes - Instruções e orientação do projeto
- Gang of Four (GoF) - Padrões de Design fundamentais
- Comunidade Java - Recursos e documentação

## 📚 Referências

- **Gamma, E., et al.** (1994). *Design Patterns: Elements of Reusable Object-Oriented Software*
- **Freeman, E., Robson, E.** (2004). *Head First Design Patterns*
- [Refactoring.Guru - Facade Pattern](https://refactoring.guru/design-patterns/facade)
- [Java Design Patterns](https://java-design-patterns.com/patterns/facade/)

---

**⭐ Se este projeto te ajudou, considere dar uma estrela!**

**📖 Para mais informações sobre os testes, consulte [README_TESTES.md](README_TESTES.md)**
