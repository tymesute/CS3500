package cs3500.solored;

import cs3500.solored.model.hw02.CardColor;
import cs3500.solored.model.hw02.GameCard;
import cs3500.solored.model.hw02.SoloRedGameModel;
import cs3500.solored.view.hw02.SoloRedGameTextView;
import org.junit.Before;
import org.junit.Test;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.List;
import static org.junit.Assert.assertEquals;

/**
 * Test class for the text implementation of the solo red game view.4
 */
public class TestSoloRedGameTextView {
  private SoloRedGameModel model;
  private List<GameCard> regularDeck;

  @Before
  public void setUp() {
    model = new SoloRedGameModel();
    regularDeck = Arrays.asList(
            new GameCard(CardColor.RED, 1), new GameCard(CardColor.ORANGE, 2),
            new GameCard(CardColor.BLUE, 3), new GameCard(CardColor.INDIGO, 4),
            new GameCard(CardColor.VIOLET, 5), new GameCard(CardColor.RED, 2),
            new GameCard(CardColor.ORANGE, 3)
    );
  }

  @Test
  public void TestValidConstructor() throws IOException {
    StringBuilder output = new StringBuilder();
    model.startGame(regularDeck, false, 2, 2);
    SoloRedGameTextView view = new SoloRedGameTextView(model, output);
    view.render();
    assertEquals("Canvas: R\nP1: R1\n> P2: O2\nHand: B3 I4", output.toString().trim());
  }

  @Test(expected = IllegalArgumentException.class)
  public void TestInvalidConstructorWithNullModel() throws IOException {
    SoloRedGameTextView view = new SoloRedGameTextView(null, new StringWriter());
  }

  @Test(expected = IllegalArgumentException.class)
  public void TestInvalidConstructorWithNullOutput() throws IOException {
    SoloRedGameTextView view = new SoloRedGameTextView(model, null);
  }

  @Test
  public void TestRenderValidOutput() throws IOException {
    StringBuilder output = new StringBuilder();
    model.startGame(regularDeck, false, 2, 2);
    SoloRedGameTextView view = new SoloRedGameTextView(model, output);
    view.render();

    String expectedOutput = "Canvas: R\n"
            + "P1: R1\n"
            + "> P2: O2\n"
            + "Hand: B3 I4";

    assertEquals(expectedOutput, output.toString().trim());
  }
}
