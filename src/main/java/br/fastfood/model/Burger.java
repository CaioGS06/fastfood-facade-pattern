package br.fastfood.model;

/**
 * Representa um hambúrguer no sistema de fast-food.
 * Implementa a interface ItemCombo para ser parte de um combo.
 */
public class Burger implements ItemCombo {
  private final String nome;
  private final double preco;

  /**
   * Cria um novo hambúrguer.
   * 
   * @param nome  o nome do hambúrguer
   * @param preco o preço do hambúrguer
   */
  public Burger(String nome, double preco) {
    this.nome = nome;
    this.preco = preco;
  }

  /**
   * Retorna o nome do hambúrguer.
   * 
   * @return o nome do hambúrguer
   */
  @Override
  public String getNome() {
    return nome;
  }

  /**
   * Retorna o preço do hambúrguer.
   * 
   * @return o preço do hambúrguer
   */
  @Override
  public double getPreco() {
    return preco;
  }

  /**
   * Retorna uma representação em string do hambúrguer.
   * 
   * @return string formatada com nome e preço
   */
  @Override
  public String toString() {
    return String.format("%s (R$ %.2f)", nome, preco);
  }
}