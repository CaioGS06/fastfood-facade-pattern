package br.fastfood.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para a classe Sobremesa.
 */
public class SobremesaTest {

  @Test
  public void testCriacaoSobremesa() {
    Sobremesa sobremesa = new Sobremesa("Sundae", 9.90);
    assertNotNull(sobremesa);
  }

  @Test
  public void testGetNome() {
    Sobremesa sobremesa = new Sobremesa("Sundae", 9.90);
    assertEquals("Sundae", sobremesa.getNome());
  }

  @Test
  public void testGetPreco() {
    Sobremesa sobremesa = new Sobremesa("Sundae", 9.90);
    assertEquals(9.90, sobremesa.getPreco(), 0.001);
  }

  @Test
  public void testToString() {
    Sobremesa sobremesa = new Sobremesa("Sundae", 9.90);
    assertEquals("Sundae (R$ 9,90)", sobremesa.toString());
  }

  @Test
  public void testSobremesaComPrecoZero() {
    Sobremesa sobremesa = new Sobremesa("Brinde", 0.00);
    assertEquals(0.00, sobremesa.getPreco(), 0.001);
  }

  @Test
  public void testSobremesaComNomeVazio() {
    Sobremesa sobremesa = new Sobremesa("", 5.00);
    assertEquals("", sobremesa.getNome());
  }

  @Test
  public void testImplementaItemCombo() {
    Sobremesa sobremesa = new Sobremesa("Torta de Maçã", 9.00);
    assertTrue(sobremesa instanceof ItemCombo);
  }
}
