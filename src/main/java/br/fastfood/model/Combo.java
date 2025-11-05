package br.fastfood.model;

/**
 * Representa um combo completo de fast-food contendo um hambúrguer,
 * uma bebida e uma sobremesa.
 */
public class Combo {
  private final ItemCombo burger;
  private final ItemCombo bebida;
  private final ItemCombo sobremesa;

  /**
   * Cria um novo combo com os itens especificados.
   * 
   * @param burger    o hambúrguer do combo
   * @param bebida    a bebida do combo
   * @param sobremesa a sobremesa do combo
   */
  public Combo(ItemCombo burger, ItemCombo bebida, ItemCombo sobremesa) {
    this.burger = burger;
    this.bebida = bebida;
    this.sobremesa = sobremesa;
  }

  /**
   * Retorna o hambúrguer do combo.
   * 
   * @return o hambúrguer do combo
   */
  public ItemCombo getBurger() {
    return burger;
  }

  /**
   * Retorna a bebida do combo.
   * 
   * @return a bebida do combo
   */
  public ItemCombo getBebida() {
    return bebida;
  }

  /**
   * Retorna a sobremesa do combo.
   * 
   * @return a sobremesa do combo
   */
  public ItemCombo getSobremesa() {
    return sobremesa;
  }

  /**
   * Calcula e retorna o preço total do combo (soma de todos os itens).
   * 
   * @return o preço total do combo
   */
  public double getPrecoTotal() {
    return burger.getPreco() + bebida.getPreco() + sobremesa.getPreco();
  }
}