package br.fastfood.model;

/**
 * Representa uma bebida no sistema de fast-food.
 * Implementa a interface ItemCombo para ser parte de um combo.
 */
public class Bebida implements ItemCombo {
  private final String nome;
  private final double preco;

  /**
   * Cria uma nova bebida.
   * 
   * @param nome  o nome da bebida
   * @param preco o preço da bebida
   */
  public Bebida(String nome, double preco) {
    this.nome = nome;
    this.preco = preco;
  }

  /**
   * Retorna o nome da bebida.
   * 
   * @return o nome da bebida
   */
  @Override
  public String getNome() {
    return nome;
  }

  /**
   * Retorna o preço da bebida.
   * 
   * @return o preço da bebida
   */
  @Override
  public double getPreco() {
    return preco;
  }

  /**
   * Retorna uma representação em string da bebida.
   * 
   * @return string formatada com nome e preço
   */
  @Override
  public String toString() {
    return String.format("%s (R$ %.2f)", nome, preco);
  }
}