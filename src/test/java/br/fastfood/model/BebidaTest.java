package br.fastfood.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para a classe Bebida.
 */
public class BebidaTest {

  @Test
  public void testCriacaoBebida() {
    Bebida bebida = new Bebida("Coca-Cola", 8.00);
    assertNotNull(bebida);
  }

  @Test
  public void testGetNome() {
    Bebida bebida = new Bebida("Coca-Cola", 8.00);
    assertEquals("Coca-Cola", bebida.getNome());
  }

  @Test
  public void testGetPreco() {
    Bebida bebida = new Bebida("Coca-Cola", 8.00);
    assertEquals(8.00, bebida.getPreco(), 0.001);
  }

  @Test
  public void testToString() {
    Bebida bebida = new Bebida("Coca-Cola", 8.00);
    assertEquals("Coca-Cola (R$ 8,00)", bebida.toString());
  }

  @Test
  public void testBebidaComPrecoZero() {
    Bebida bebida = new Bebida("Água", 0.00);
    assertEquals(0.00, bebida.getPreco(), 0.001);
  }

  @Test
  public void testBebidaComNomeVazio() {
    Bebida bebida = new Bebida("", 5.00);
    assertEquals("", bebida.getNome());
  }

  @Test
  public void testImplementaItemCombo() {
    Bebida bebida = new Bebida("Guaraná", 7.50);
    assertTrue(bebida instanceof ItemCombo);
  }
}
