package br.fastfood.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para a classe Combo.
 */
public class ComboTest {

  private Burger burger;
  private Bebida bebida;
  private Sobremesa sobremesa;

  @BeforeEach
  public void setUp() {
    burger = new Burger("Big Cheddar", 18.00);
    bebida = new Bebida("Coca-Cola", 8.00);
    sobremesa = new Sobremesa("Sundae", 9.90);
  }

  @Test
  public void testCriacaoCombo() {
    Combo combo = new Combo(burger, bebida, sobremesa);
    assertNotNull(combo);
  }

  @Test
  public void testGetBurger() {
    Combo combo = new Combo(burger, bebida, sobremesa);
    assertEquals(burger, combo.getBurger());
    assertEquals("Big Cheddar", combo.getBurger().getNome());
  }

  @Test
  public void testGetBebida() {
    Combo combo = new Combo(burger, bebida, sobremesa);
    assertEquals(bebida, combo.getBebida());
    assertEquals("Coca-Cola", combo.getBebida().getNome());
  }

  @Test
  public void testGetSobremesa() {
    Combo combo = new Combo(burger, bebida, sobremesa);
    assertEquals(sobremesa, combo.getSobremesa());
    assertEquals("Sundae", combo.getSobremesa().getNome());
  }

  @Test
  public void testGetPrecoTotal() {
    Combo combo = new Combo(burger, bebida, sobremesa);
    double precoEsperado = 18.00 + 8.00 + 9.90;
    assertEquals(precoEsperado, combo.getPrecoTotal(), 0.001);
  }

  @Test
  public void testComboComItensZerados() {
    Burger burgerGratis = new Burger("Burger Promo", 0.00);
    Bebida bebidaGratis = new Bebida("Água", 0.00);
    Sobremesa sobremesaGratis = new Sobremesa("Brinde", 0.00);

    Combo combo = new Combo(burgerGratis, bebidaGratis, sobremesaGratis);
    assertEquals(0.00, combo.getPrecoTotal(), 0.001);
  }

  @Test
  public void testComboMaster() {
    Burger bigCheddar = new Burger("Big Cheddar", 18.00);
    Bebida cocaCola = new Bebida("Coca-Cola", 8.00);
    Sobremesa sundae = new Sobremesa("Sundae", 9.90);

    Combo comboMaster = new Combo(bigCheddar, cocaCola, sundae);
    assertEquals(35.90, comboMaster.getPrecoTotal(), 0.001);
  }

  @Test
  public void testSuperCombo() {
    Burger megaBacon = new Burger("Mega Bacon", 16.00);
    Bebida guarana = new Bebida("Guaraná", 7.50);
    Sobremesa torta = new Sobremesa("Torta de Maçã", 9.00);

    Combo superCombo = new Combo(megaBacon, guarana, torta);
    assertEquals(32.50, superCombo.getPrecoTotal(), 0.001);
  }

  @Test
  public void testComboKids() {
    Burger miniBurger = new Burger("Mini Burger", 12.00);
    Bebida suco = new Bebida("Suco Laranja", 6.00);
    Sobremesa sorvete = new Sobremesa("Sorvete", 4.90);

    Combo comboKids = new Combo(miniBurger, suco, sorvete);
    assertEquals(22.90, comboKids.getPrecoTotal(), 0.001);
  }
}
