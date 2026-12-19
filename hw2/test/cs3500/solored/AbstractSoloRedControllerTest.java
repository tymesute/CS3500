package cs3500.solored;

import cs3500.solored.model.hw04.AbstractSoloRed;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.Arrays;
import java.util.List;

import cs3500.solored.controller.RedGameController;
import cs3500.solored.controller.SoloRedTextController;
import cs3500.solored.model.hw02.CardColor;
import cs3500.solored.model.hw02.GameCard;
import cs3500.solored.model.hw02.RedGameModel;
import cs3500.solored.model.hw02.SoloRedGameModel;

/**
 * Abstract class to test model implementation with different Solo Red Game implementations.
 */
public abstract class AbstractSoloRedControllerTest {
  protected abstract AbstractSoloRed createModel();

  private AbstractSoloRed model;
  private List<GameCard> regularDeck;

  @Before
  public void setUp() {
    model = createModel();

    regularDeck = Arrays.asList(
            new GameCard(CardColor.RED, 1), new GameCard(CardColor.ORANGE, 2),
            new GameCard(CardColor.BLUE, 3), new GameCard(CardColor.INDIGO, 4),
            new GameCard(CardColor.VIOLET, 5), new GameCard(CardColor.RED, 2),
            new GameCard(CardColor.ORANGE, 3)
    );
  }


  @Test(expected = IllegalArgumentException.class)
  public void TestConstructorNullInput() {
    StringBuilder output = new StringBuilder();
    new SoloRedTextController(null, output);
  }

  @Test(expected = IllegalArgumentException.class)
  public void TestConstructorNullOutput() {
    StringReader input = new StringReader("q");
    new SoloRedTextController(input, null);
  }


  @Test(expected = IllegalArgumentException.class)
  public void TestPlayGameModelIsNull() {
    StringReader input = new StringReader("q");
    StringBuilder output = new StringBuilder();
    SoloRedTextController controller = new SoloRedTextController(input, output);
    controller.playGame(null, List.of(), false, 2, 1);
  }


  @Test(expected = IllegalStateException.class)
  public void TestPlayGameUntransmittableOutput() {
    StringReader input = new StringReader("q");
    FailedAppendable failingOutput = new FailedAppendable();
    SoloRedTextController controller = new SoloRedTextController(input, failingOutput);

    controller.playGame(model, regularDeck, false, 2, 1);
  }

  @Test()
  public void TestConfirmInputs() {
    StringBuilder log = new StringBuilder();
    StringReader input = new StringReader("palette 1 2");
    StringBuilder output = new StringBuilder();
    RedGameModel<GameCard> mockModel = new MockStartGame(log);
    SoloRedTextController controller = new SoloRedTextController(input, output);

    List<GameCard> regularDeck = Arrays.asList(
            new GameCard(CardColor.RED, 1), new GameCard(CardColor.ORANGE, 2),
            new GameCard(CardColor.BLUE, 3), new GameCard(CardColor.INDIGO, 4),
            new GameCard(CardColor.VIOLET, 5), new GameCard(CardColor.RED, 2));

    controller.playGame(mockModel, regularDeck, false, 2, 2);

    String expectedLog = "startGame called\n";
    Assert.assertEquals(expectedLog, log.toString());
  }

  @Test(expected = IllegalArgumentException.class)
  public void TestPlayGameGameCannotStart() {
    StringReader input = new StringReader("q");
    StringBuilder output = new StringBuilder();
    SoloRedGameModel model = new SoloRedGameModel();
    SoloRedTextController controller = new SoloRedTextController(input, output);
    //deck too small
    controller.playGame(model, List.of(new GameCard(CardColor.RED, 1)),
            false, 2, 2);
  }

  @Test(expected = IllegalArgumentException.class)
  public void TestPlayGameModelAlreadyStarted() {
    model.startGame(regularDeck, false, 3, 2);

    RedGameController controller = new SoloRedTextController(new InputStreamReader(System.in),
            System.out);
    controller.playGame(model, regularDeck, false, 3, 2);
  }


  @Test()
  public void TestWorkingPaletteCommand() {
    StringReader input = new StringReader("palette 1 2");
    StringBuilder output = new StringBuilder();
    SoloRedTextController controller = new SoloRedTextController(input, output);
    controller.playGame(model, regularDeck, false, 2, 2);

    String expectedOutput = "Canvas: R\n"
            + "P1: R1\n"
            + "> P2: O2\n"
            + "Hand: B3 I4\n"
            + "Number of cards in deck: 3\n"
            + "Canvas: R\n"
            + "> P1: R1 I4\n"
            + "P2: O2\n"
            + "Hand: B3 V5\n"
            + "Number of cards in deck: 2";

    Assert.assertEquals(expectedOutput, output.toString().trim());
  }

  @Test()
  public void TestPaletteInvalidInput() {
    StringReader input = new StringReader("palette 10 10");
    StringBuilder output = new StringBuilder();
    SoloRedTextController controller = new SoloRedTextController(input, output);
    controller.playGame(model, regularDeck, false, 2, 2);

    String expectedOutput = "Canvas: R\n"
            + "P1: R1\n"
            + "> P2: O2\n"
            + "Hand: B3 I4\n"
            + "Number of cards in deck: 3\n"
            + "Invalid move. Try again. Invalid palette index\n"
            + "Canvas: R\n"
            + "P1: R1\n"
            + "> P2: O2\n"
            + "Hand: B3 I4\n"
            + "Number of cards in deck: 3";

    Assert.assertEquals(expectedOutput, output.toString().trim());
  }


  @Test()
  public void TestWorkingCanvasCommand() {
    StringReader input = new StringReader("canvas 1");
    StringBuilder output = new StringBuilder();
    RedGameModel model = new SoloRedGameModel();

    List<GameCard> regularDeck = Arrays.asList(
            new GameCard(CardColor.RED, 1), new GameCard(CardColor.ORANGE, 2),
            new GameCard(CardColor.BLUE, 3), new GameCard(CardColor.INDIGO, 4),
            new GameCard(CardColor.VIOLET, 5), new GameCard(CardColor.RED, 2));

    SoloRedTextController controller = new SoloRedTextController(input, output);
    controller.playGame(model, regularDeck, false, 2, 2);

    String expectedOutput = "Canvas: R\n"
            + "P1: R1\n"
            + "> P2: O2\n"
            + "Hand: B3 I4\n"
            + "Number of cards in deck: 2\n"
            + "Canvas: B\n"
            + "P1: R1\n"
            + "> P2: O2\n"
            + "Hand: I4\n"
            + "Number of cards in deck: 2";

    Assert.assertEquals(expectedOutput, output.toString().trim());
  }

  @Test()
  public void TestCanvasInvalidInput() {
    StringReader input = new StringReader("canvas 100");
    StringBuilder output = new StringBuilder();
    RedGameModel model = new SoloRedGameModel();

    List<GameCard> regularDeck = Arrays.asList(
            new GameCard(CardColor.RED, 1), new GameCard(CardColor.ORANGE, 2),
            new GameCard(CardColor.BLUE, 3), new GameCard(CardColor.INDIGO, 4),
            new GameCard(CardColor.VIOLET, 5), new GameCard(CardColor.RED, 2));

    SoloRedTextController controller = new SoloRedTextController(input, output);
    controller.playGame(model, regularDeck, false, 2, 2);

    String expectedOutput = "Canvas: R\n"
            + "P1: R1\n"
            + "> P2: O2\n"
            + "Hand: B3 I4\n"
            + "Number of cards in deck: 2\n"
            + "Invalid move. Try again. Card index is invalid\n"
            + "Canvas: R\n"
            + "P1: R1\n"
            + "> P2: O2\n"
            + "Hand: B3 I4\n"
            + "Number of cards in deck: 2";

    Assert.assertEquals(expectedOutput, output.toString().trim());
  }

  @Test
  public void TestQuitCommand() {
    StringReader input = new StringReader("q");
    StringBuilder output = new StringBuilder();
    RedGameModel model = new SoloRedGameModel();

    List<GameCard> regularDeck = Arrays.asList(
            new GameCard(CardColor.RED, 1), new GameCard(CardColor.ORANGE, 2),
            new GameCard(CardColor.BLUE, 3), new GameCard(CardColor.INDIGO, 4),
            new GameCard(CardColor.VIOLET, 5), new GameCard(CardColor.RED, 2));

    SoloRedTextController controller = new SoloRedTextController(input, output);
    controller.playGame(model, regularDeck, false, 2, 1);

    String expectedOutput = "Canvas: R\n"
            + "P1: R1\n"
            + "> P2: O2\n"
            + "Hand: B3\n"
            + "Number of cards in deck: 3\n"
            + "Game quit!\n"
            + "State of game when quit:\n"
            + "Canvas: R\n"
            + "P1: R1\n"
            + "> P2: O2\n"
            + "Hand: B3\n"
            + "Number of cards in deck: 3";

    Assert.assertEquals(expectedOutput, output.toString().trim());
  }

  @Test
  public void TestCapitalQuitCommand() {
    StringReader input = new StringReader("Q");
    StringBuilder output = new StringBuilder();
    RedGameModel model = new SoloRedGameModel();

    List<GameCard> regularDeck = Arrays.asList(
            new GameCard(CardColor.RED, 1), new GameCard(CardColor.ORANGE, 2),
            new GameCard(CardColor.BLUE, 3), new GameCard(CardColor.INDIGO, 4),
            new GameCard(CardColor.VIOLET, 5), new GameCard(CardColor.RED, 2));

    SoloRedTextController controller = new SoloRedTextController(input, output);
    controller.playGame(model, regularDeck, false, 2, 1);

    String expectedOutput = "Canvas: R\n"
            + "P1: R1\n"
            + "> P2: O2\n"
            + "Hand: B3\n"
            + "Number of cards in deck: 3\n"
            + "Game quit!\n"
            + "State of game when quit:\n"
            + "Canvas: R\n"
            + "P1: R1\n"
            + "> P2: O2\n"
            + "Hand: B3\n"
            + "Number of cards in deck: 3";

    Assert.assertEquals(expectedOutput, output.toString().trim());
  }
}
