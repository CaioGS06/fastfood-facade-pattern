package br.fastfood.facade;

import br.fastfood.model.Combo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 * Classe de teste para a classe ComboFacade.
 */
public class ComboFacadeTest {

  private ComboFacade facade;
  private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
  private final PrintStream originalOut = System.out;

  @BeforeEach
  public void setUp() {
    facade = new ComboFacade();
    System.setOut(new PrintStream(outContent));
  }

  @Test
  public void testCriarComboMaster() {
    facade.criarCombo(1);
    Combo combo = facade.getCombo();

    assertNotNull(combo);
    assertEquals("Big Cheddar", combo.getBurger().getNome());
    assertEquals("Coca-Cola", combo.getBebida().getNome());
    assertEquals("Sundae", combo.getSobremesa().getNome());
    assertEquals(35.90, facade.getPrecoTotal(), 0.001);
  }

  @Test
  public void testCriarSuperCombo() {
    facade.criarCombo(2);
    Combo combo = facade.getCombo();

    assertNotNull(combo);
    assertEquals("Mega Bacon", combo.getBurger().getNome());
    assertEquals("Guaraná", combo.getBebida().getNome());
    assertEquals("Torta de Maçã", combo.getSobremesa().getNome());
    assertEquals(32.50, facade.getPrecoTotal(), 0.001);
  }

  @Test
  public void testCriarComboKids() {
    facade.criarCombo(3);
    Combo combo = facade.getCombo();

    assertNotNull(combo);
    assertEquals("Mini Burger", combo.getBurger().getNome());
    assertEquals("Suco Laranja", combo.getBebida().getNome());
    assertEquals("Sorvete", combo.getSobremesa().getNome());
    assertEquals(22.90, facade.getPrecoTotal(), 0.001);
  }

  @Test
  public void testCriarComboInvalido() {
    facade.criarCombo(5);
    String output = outContent.toString();
    assertTrue(output.contains("[X] Código inválido! Use 1, 2 ou 3."));
  }

  @Test
  public void testCriarComboCodigoZero() {
    facade.criarCombo(0);
    String output = outContent.toString();
    assertTrue(output.contains("[X] Código inválido! Use 1, 2 ou 3."));
  }

  @Test
  public void testCriarComboCodigoNegativo() {
    facade.criarCombo(-1);
    String output = outContent.toString();
    assertTrue(output.contains("[X] Código inválido! Use 1, 2 ou 3."));
  }

  @Test
  public void testExibirItensSemCombo() {
    facade.exibirItens();
    String output = outContent.toString();
    assertTrue(output.contains("Nenhum combo criado ainda!"));
  }

  @Test
  public void testExibirItensComCombo() {
    facade.criarCombo(1);
    outContent.reset();
    facade.exibirItens();

    String output = outContent.toString();
    assertTrue(output.contains("Detalhes do Pedido"));
    assertTrue(output.contains("Big Cheddar"));
    assertTrue(output.contains("Coca-Cola"));
    assertTrue(output.contains("Sundae"));
  }

  @Test
  public void testExibirItem() {
    facade.criarCombo(1);
    outContent.reset();

    facade.exibirItem("Burger", facade.getCombo().getBurger());
    String output = outContent.toString();
    assertTrue(output.contains("Burger"));
    assertTrue(output.contains("Big Cheddar"));
    assertTrue(output.contains("18,00"));
  }

  @Test
  public void testGetPrecoTotal() {
    facade.criarCombo(1);
    assertEquals(35.90, facade.getPrecoTotal(), 0.001);

    facade.criarCombo(2);
    assertEquals(32.50, facade.getPrecoTotal(), 0.001);

    facade.criarCombo(3);
    assertEquals(22.90, facade.getPrecoTotal(), 0.001);
  }

  @Test
  public void testGetCombo() {
    assertNull(facade.getCombo());

    facade.criarCombo(1);
    assertNotNull(facade.getCombo());
    assertTrue(facade.getCombo() instanceof Combo);
  }

  @Test
  public void testTrocarCombo() {
    facade.criarCombo(1);
    assertEquals(35.90, facade.getPrecoTotal(), 0.001);

    facade.criarCombo(3);
    assertEquals(22.90, facade.getPrecoTotal(), 0.001);
  }

  // Restaura a saída padrão após cada teste
  @org.junit.jupiter.api.AfterEach
  public void restoreStreams() {
    System.setOut(originalOut);
  }
}
