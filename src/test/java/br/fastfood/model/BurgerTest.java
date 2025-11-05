package br.fastfood.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para a classe Burger.
 */
public class BurgerTest {

  @Test
  public void testCriacaoBurger() {
    Burger burger = new Burger("Big Cheddar", 18.00);
    assertNotNull(burger);
  }

  @Test
  public void testGetNome() {
    Burger burger = new Burger("Big Cheddar", 18.00);
    assertEquals("Big Cheddar", burger.getNome());
  }

  @Test
  public void testGetPreco() {
    Burger burger = new Burger("Big Cheddar", 18.00);
    assertEquals(18.00, burger.getPreco(), 0.001);
  }

  @Test
  public void testToString() {
    Burger burger = new Burger("Big Cheddar", 18.00);
    assertEquals("Big Cheddar (R$ 18,00)", burger.toString());
  }

  @Test
  public void testBurgerComPrecoZero() {
    Burger burger = new Burger("Burger Grátis", 0.00);
    assertEquals(0.00, burger.getPreco(), 0.001);
  }

  @Test
  public void testBurgerComNomeVazio() {
    Burger burger = new Burger("", 10.00);
    assertEquals("", burger.getNome());
  }

  @Test
  public void testImplementaItemCombo() {
    Burger burger = new Burger("Big Cheddar", 18.00);
    assertTrue(burger instanceof ItemCombo);
  }
}
