package br.fastfood.model;

/**
 * Interface que define o contrato para itens que podem fazer parte de um combo.
 * Todos os itens devem ter nome e preço.
 */
public interface ItemCombo {
  /**
   * Retorna o nome do item.
   * 
   * @return o nome do item
   */
  String getNome();

  /**
   * Retorna o preço do item.
   * 
   * @return o preço do item
   */
  double getPreco();
}