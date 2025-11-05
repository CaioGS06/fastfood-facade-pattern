package br.fastfood.model;

/**
 * Representa uma sobremesa no sistema de fast-food.
 * Implementa a interface ItemCombo para ser parte de um combo.
 */
public class Sobremesa implements ItemCombo {
  private final String nome;
  private final double preco;

  /**
   * Cria uma nova sobremesa.
   * 
   * @param nome  o nome da sobremesa
   * @param preco o preço da sobremesa
   */
  public Sobremesa(String nome, double preco) {
    this.nome = nome;
    this.preco = preco;
  }

  /**
   * Retorna o nome da sobremesa.
   * 
   * @return o nome da sobremesa
   */
  @Override
  public String getNome() {
    return nome;
  }

  /**
   * Retorna o preço da sobremesa.
   * 
   * @return o preço da sobremesa
   */
  @Override
  public double getPreco() {
    return preco;
  }

  /**
   * Retorna uma representação em string da sobremesa.
   * 
   * @return string formatada com nome e preço
   */
  @Override
  public String toString() {
    return String.format("%s (R$ %.2f)", nome, preco);
  }
}