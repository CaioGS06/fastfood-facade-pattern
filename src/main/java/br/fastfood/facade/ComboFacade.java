package br.fastfood.facade;

import br.fastfood.model.Bebida;
import br.fastfood.model.Burger;
import br.fastfood.model.Combo;
import br.fastfood.model.ItemCombo;
import br.fastfood.model.Sobremesa;

public class ComboFacade {
  private Combo combo;

  /**
   * Cria um combo baseado no código fornecido
   * 
   * @param codigo número do combo (1, 2, 3 ou 4)
   */
  public void criarCombo(int codigo) {
    switch (codigo) {
      case 1 -> combo = new Combo(
          new Burger("Big Cheddar", 18.00),
          new Bebida("Coca-Cola", 8.00),
          new Sobremesa("Sundae", 9.90));
      case 2 -> combo = new Combo(
          new Burger("Mega Bacon", 16.00),
          new Bebida("Guaraná", 7.50),
          new Sobremesa("Torta de Maçã", 9.00));
      case 3 -> combo = new Combo(
          new Burger("Mini Burger", 12.00),
          new Bebida("Suco Laranja", 6.00),
          new Sobremesa("Sorvete", 4.90));
      case 4 -> combo = new Combo(
          new Burger("Chicken Deluxe", 19.50),
          new Bebida("Fanta Laranja", 7.00),
          new Sobremesa("Brownie", 8.50));
      default -> System.out.println("[X] Código inválido! Use 1, 2, 3 ou 4.");
    }
  }

  /**
   * Exibe todos os itens do combo
   */
  public void exibirItens() {
    if (combo == null) {
      System.out.println("Nenhum combo criado ainda!");
      return;
    }

    System.out.println("\n======= Detalhes do Pedido =======");
    exibirItem("Burger", combo.getBurger());
    exibirItem("Bebida", combo.getBebida());
    exibirItem("Sobremesa", combo.getSobremesa());
    System.out.println("==================================");
  }

  /**
   * Exibe um item individual do combo
   * 
   * @param tipo o tipo do item (Burger, Bebida, Sobremesa)
   * @param item o item a ser exibido
   */
  public void exibirItem(String tipo, ItemCombo item) {
    System.out.printf("%-12s: %s (R$ %.2f)%n", tipo, item.getNome(), item.getPreco());
  }

  /**
   * Retorna o preço total do combo
   * 
   * @return preço total
   */
  public double getPrecoTotal() {
    return combo.getPrecoTotal();
  }

  /**
   * Retorna o combo atual
   * 
   * @return o combo criado
   */
  public Combo getCombo() {
    return combo;
  }
}