# 📝 Guia de Conventional Commits (PT-BR)

Este projeto segue o padrão de **Conventional Commits** para manter um histórico de commits organizado e semântico.

## 📋 Formato Padrão

```
<tipo>[escopo opcional]: <descrição>

[corpo opcional]

[rodapé(s) opcional(is)]
```

## 🏷️ Tipos de Commit

### Principais

- **feat**: Nova funcionalidade adicionada ao código
  - Exemplo: `feat: adicionar combo kids ao menu`

- **fix**: Correção de bug
  - Exemplo: `fix: corrigir cálculo do preço total do combo`

- **docs**: Alterações apenas na documentação
  - Exemplo: `docs: atualizar README com instruções de execução`

- **style**: Mudanças que não afetam o código (formatação, espaços, etc)
  - Exemplo: `style: formatar código seguindo padrão Java`

- **refactor**: Refatoração de código sem alterar funcionalidade
  - Exemplo: `refactor: extrair lógica de criação de combos para facade`

- **test**: Adição ou correção de testes
  - Exemplo: `test: adicionar testes unitários para classe Burger`

- **chore**: Tarefas de manutenção (build, dependências, etc)
  - Exemplo: `chore: configurar Maven e dependências do projeto`

### Secundários

- **perf**: Melhorias de performance
- **ci**: Mudanças em arquivos de CI/CD
- **build**: Mudanças no sistema de build
- **revert**: Reverter commit anterior

## 📦 Escopos (Opcionais)

Indicam a parte do código afetada:

- `model`: Classes do modelo de dados
- `facade`: Classes da camada facade
- `test`: Arquivos de teste
- `docs`: Documentação

**Exemplos:**
- `feat(model): adicionar classe Sobremesa`
- `test(facade): adicionar testes para ComboFacade`
- `docs(readme): adicionar seção de testes`

## 💡 Exemplos Práticos

### Commits Simples

```bash
git commit -m "feat: adicionar novo combo deluxe"
git commit -m "fix: corrigir formatação de preços"
git commit -m "docs: adicionar javadoc nas classes model"
git commit -m "test: adicionar testes para classe Combo"
```

### Commits com Corpo

```bash
git commit -m "feat: implementar padrão facade

Criada a classe ComboFacade que simplifica a criação
de combos e esconde a complexidade dos subsistemas."
```

### Breaking Changes (Mudanças que quebram compatibilidade)

```bash
git commit -m "feat!: alterar estrutura de preços

BREAKING CHANGE: método getPreco() agora retorna BigDecimal
ao invés de double para maior precisão."
```

## 🚀 Workflow Recomendado

1. **Inicializar repositório**
   ```bash
   git init
   git add .
   git commit -m "chore: configuração inicial do projeto"
   ```

2. **Commits durante desenvolvimento**
   ```bash
   git add src/main/java/br/fastfood/model/Burger.java
   git commit -m "feat(model): adicionar classe Burger"
   
   git add src/test/java/br/fastfood/model/BurgerTest.java
   git commit -m "test(model): adicionar testes para Burger"
   ```

3. **Antes de enviar ao GitHub**
   ```bash
   git log --oneline
   # Revisar histórico de commits
   ```

## 📌 Boas Práticas

✅ **FAZER:**
- Usar verbos no imperativo: "adicionar", "corrigir", "atualizar"
- Descrições curtas e objetivas (máx. 50 caracteres)
- Commits pequenos e focados em uma única mudança
- Escrever em português claro e direto

❌ **EVITAR:**
- Commits genéricos: "ajustes", "alterações", "WIP"
- Misturar múltiplas mudanças em um único commit
- Commits muito grandes
- Usar gerúndio: "adicionando", "corrigindo"

## 🔗 Referências

- [Conventional Commits](https://www.conventionalcommits.org/)
- [Semantic Versioning](https://semver.org/)
