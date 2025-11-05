# Guia de Testes - FastFood

## 📋 Visão Geral

Este projeto agora contém testes unitários completos para todas as classes do sistema FastFood, utilizando JUnit 5.

## 🧪 Classes de Teste Criadas

### Testes de Modelo (`src/test/java/br/fastfood/model/`)

1. **BurgerTest.java**
   - Testa criação de hambúrgueres
   - Valida getNome() e getPreco()
   - Verifica toString()
   - Testa casos extremos (preço zero, nome vazio)
   - Valida implementação da interface ItemCombo

2. **BebidaTest.java**
   - Testa criação de bebidas
   - Valida getNome() e getPreco()
   - Verifica toString()
   - Testa casos extremos (preço zero, nome vazio)
   - Valida implementação da interface ItemCombo

3. **SobremesaTest.java**
   - Testa criação de sobremesas
   - Valida getNome() e getPreco()
   - Verifica toString()
   - Testa casos extremos (preço zero, nome vazio)
   - Valida implementação da interface ItemCombo

4. **ComboTest.java**
   - Testa criação de combos completos
   - Valida getters (getBurger, getBebida, getSobremesa)
   - Verifica cálculo de preço total
   - Testa os 3 combos do menu (Master, Super, Kids)
   - Testa casos extremos (itens com preço zero)

### Testes de Facade (`src/test/java/br/fastfood/facade/`)

5. **ComboFacadeTest.java**
   - Testa criação de combos pelos códigos (1, 2, 3)
   - Valida tratamento de códigos inválidos
   - Testa exibição de itens
   - Verifica preços totais dos combos
   - Testa troca de combos
   - Valida comportamento quando não há combo criado

## 🚀 Como Executar os Testes

### Opção 1: Usando Maven (Linha de Comando)

```bash
# Executar todos os testes
mvn test

# Executar testes com relatório detalhado
mvn test -Dtest=*

# Executar apenas uma classe de teste específica
mvn test -Dtest=BurgerTest
mvn test -Dtest=ComboFacadeTest

# Limpar e executar testes
mvn clean test
```

### Opção 2: Usando VS Code

1. Certifique-se de ter a extensão **Test Runner for Java** instalada
2. Abra qualquer arquivo de teste (ex: `BurgerTest.java`)
3. Clique no ícone ▶️ ao lado de cada método de teste ou da classe
4. Ou use o painel "Testing" na barra lateral do VS Code

### Opção 3: Usando IntelliJ IDEA / Eclipse

1. Clique com o botão direito no arquivo de teste
2. Selecione "Run 'NomeDoTeste'"
3. Ou use o atalho: `Ctrl+Shift+F10` (IntelliJ) / `Alt+Shift+X, T` (Eclipse)

## 📦 Dependências Adicionadas ao pom.xml

```xml
<dependencies>
    <dependency>
        <groupId>org.junit.jupiter</groupId>
        <artifactId>junit-jupiter-api</artifactId>
        <version>5.10.0</version>
        <scope>test</scope>
    </dependency>
    <dependency>
        <groupId>org.junit.jupiter</groupId>
        <artifactId>junit-jupiter-engine</artifactId>
        <version>5.10.0</version>
        <scope>test</scope>
    </dependency>
</dependencies>
```

## 📊 Cobertura de Testes

Cada classe de teste cobre:
- ✅ Construção de objetos
- ✅ Métodos getters
- ✅ Métodos de cálculo
- ✅ Formatação (toString)
- ✅ Casos extremos e validações
- ✅ Integração entre componentes

## 📝 JavaDoc Adicionado

Todos os métodos públicos agora possuem documentação JavaDoc incluindo:
- Descrição do método
- Parâmetros (`@param`)
- Retornos (`@return`)

### Gerar Documentação JavaDoc

```bash
mvn javadoc:javadoc
```

A documentação será gerada em: `target/site/apidocs/index.html`

## 🎯 Estrutura de Testes

```
src/test/java/
└── br/
    └── fastfood/
        ├── model/
        │   ├── BurgerTest.java        (7 testes)
        │   ├── BebidaTest.java        (7 testes)
        │   ├── SobremesaTest.java     (7 testes)
        │   └── ComboTest.java         (8 testes)
        └── facade/
            └── ComboFacadeTest.java   (12 testes)
```

**Total: 41 testes unitários** 🎉

## 💡 Dicas

- Execute os testes antes de fazer commits para garantir que nada quebrou
- Os testes de facade capturam a saída do console para validar mensagens
- Cada teste é independente e pode ser executado isoladamente
- Use os testes como documentação viva do comportamento esperado do sistema

## ⚠️ Observações

- Os testes usam `assertEquals` com delta de 0.001 para comparações de valores double
- O `ComboFacadeTest` redireciona System.out para capturar e validar mensagens de console
- Todos os testes estão anotados com `@Test` do JUnit 5
