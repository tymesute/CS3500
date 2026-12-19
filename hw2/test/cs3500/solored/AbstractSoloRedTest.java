package cs3500.solored;

import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import cs3500.solored.model.hw02.CardColor;
import cs3500.solored.model.hw02.GameCard;
import cs3500.solored.model.hw02.RedGameModel;
import cs3500.solored.model.hw04.AbstractSoloRed;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Abstract test class for tests shared among different solo red model implementations.
 */
public abstract class AbstractSoloRedTest {
  protected RedGameModel<GameCard> model;
  protected List<GameCard> regularDeck;
  protected List<GameCard> deck;

  protected abstract AbstractSoloRed createModel();

  @Before
  public void setUp() {
    model = createModel();

    regularDeck = Arrays.asList(
            new GameCard(CardColor.RED, 1), new GameCard(CardColor.ORANGE, 2),
            new GameCard(CardColor.BLUE, 3), new GameCard(CardColor.INDIGO, 4),
            new GameCard(CardColor.VIOLET, 5), new GameCard(CardColor.RED, 2),
            new GameCard(CardColor.ORANGE, 3)
    );

    deck = model.getAllCards();
  }

  @Test(expected = IllegalStateException.class)
  public void testPlayToPaletteGameNotStarted() {
    model.playToPalette(0, 0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testPlayToPaletteNegativePaletteIdx() {
    model.startGame(regularDeck, false, 3, 2);
    model.playToPalette(-2, 2);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testPlayToPaletteNegativeCardIdx() {
    model.startGame(regularDeck, false, 3, 2);
    model.playToPalette(0, -1);
  }


  @Test
  public void testPlayToPalette() {
    model.startGame(regularDeck, false, 3, 2);
    model.playToPalette(0, 0);
    assertEquals(1, model.getHand().size());
  }

  @Test
  public void testNumOfCardsInDeck() {
    model.startGame(regularDeck, false, 2, 2);
    assertEquals(3, model.numOfCardsInDeck());
  }

  @Test(expected = IllegalStateException.class)
  public void testNumOfCardsInDeckException() {
    model.numOfCardsInDeck();
  }

  @Test
  public void testNumPalettes() {
    model.startGame(regularDeck, false, 3, 2);
    assertEquals(3, model.numPalettes());
  }

  @Test(expected = IllegalStateException.class)
  public void testNumPalettesException() {
    model.numPalettes();
  }

  @Test
  public void testStartGame() {
    model.startGame(regularDeck, false, 2, 3);
    assertEquals(3, model.getHand().size());
    assertEquals(2, model.numPalettes());
    assertEquals(2, model.numOfCardsInDeck());
  }

  @Test(expected = IllegalArgumentException.class)
  public void testStartGameInvalidHandSize() {
    List<GameCard> deck = Arrays.asList(
            new GameCard(CardColor.RED, 1), new GameCard(CardColor.ORANGE, 2)
    );
    model.startGame(deck, false, 2, -1);
  }

  @Test(expected = IllegalStateException.class)
  public void testPlayToCanvasBeforeGameStarted() {
    model.playToCanvas(0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testPlayToCanvasNegativeCardIndex() {
    model.startGame(regularDeck, false, 2, 2);
    model.playToCanvas(-1);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testPlayToCanvasCardOutOfBound() {
    model.startGame(regularDeck, false, 2, 2);
    model.playToCanvas(5);
  }

  @Test(expected = IllegalStateException.class)
  public void testPlayToCanvasCalledTwice() {
    model.startGame(regularDeck, false, 2, 2);
    model.playToCanvas(0);
    model.playToCanvas(1);
  }

  @Test(expected = IllegalStateException.class)
  public void testPlayToCanvas() {
    model.startGame(regularDeck, false, 2, 1);
    model.playToCanvas(0);
  }


  @Test
  public void testDrawForHand() {
    model.startGame(regularDeck, false, 2, 3);
    model.playToPalette(0, 0);
    model.drawForHand();

    assertEquals(3, model.getHand().size());
  }


  @Test(expected = IllegalStateException.class)
  public void testIsGameOverWithoutStartingGame() {
    model.isGameOver();
  }

  @Test
  public void testIsGameWonHandAndDeckEmpty() {
    List<GameCard> simpleDeck = Arrays.asList(new GameCard(CardColor.RED, 1),
            new GameCard(CardColor.ORANGE, 2),
            new GameCard(CardColor.ORANGE, 3));
    model.startGame(simpleDeck, false, 2, 1);
    model.playToPalette(0, 0);
    assertTrue(model.isGameWon());
  }

  @Test
  public void testIsGameNotWon() {
    model.startGame(regularDeck, false, 2, 1);
    assertFalse(model.isGameWon());
  }

  @Test
  public void testGetPalette() {
    model.startGame(regularDeck, false, 2, 2);
    List<GameCard> palette = model.getPalette(0);
    assertEquals(1, palette.size());
    assertEquals(new GameCard(CardColor.RED, 1), palette.get(0));
  }

  @Test(expected = IllegalStateException.class)
  public void testGetPaletteGameNotStart() {
    model.getPalette(0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testGetPaletteInvalidNum() {
    model.startGame(regularDeck, false, 2, 2);
    model.getPalette(5);
  }


  @Test(expected = IllegalStateException.class)
  public void testGetHandBeforeGameStarts() {
    model.getHand();
  }

  @Test
  public void testGetHand() {
    model.startGame(regularDeck, false, 2, 2);
    List<GameCard> hand = model.getHand();
    assertEquals(new GameCard(CardColor.BLUE, 3), hand.get(0));
    assertEquals(new GameCard(CardColor.INDIGO, 4), hand.get(1));
  }

  //Taken out because HW03 doesn't need to gameStarted to be checked
  /*
  @Test(expected = IllegalStateException.class)
  public void testGetCanvasGameNotStarted() {
    model.getCanvas();
  }*/



  @Test
  public void testGetCanvas() {
    model.startGame(regularDeck, false, 2, 3);
    assertEquals(new GameCard(CardColor.RED), model.getCanvas());
  }


  @Test
  public void testGetAllCardsImmutable() {
    List<GameCard> allCards = model.getAllCards();
    allCards.remove(0);
    assertEquals(35, model.getAllCards().size());
  }

  @Test
  public void testGetAllCardsSameOrder() {
    List<GameCard> call1 = model.getAllCards();
    List<GameCard> call2 = model.getAllCards();
    assertEquals(call1, call2);
  }

  @Test
  public void testGetAllCardsEditDoesNotAffectGame() {
    List<GameCard> allCards = model.getAllCards();
    allCards.remove(0);
    assertEquals(35, model.getAllCards().size());

    List<GameCard> sameCards = model.getAllCards();
    assertEquals(new GameCard(CardColor.RED, 1), sameCards.get(0));
  }

  @Test(expected = IllegalStateException.class)
  public void testPlayToPaletteWinningPalette() {
    model.startGame(regularDeck, false, 2, 2);
    model.playToPalette(model.winningPaletteIndex(), 0);
  }

  @Test(expected = IllegalStateException.class)
  public void testWinningPaletteIndexBeforeGameStart() {
    model.winningPaletteIndex();
  }

  @Test
  public void testRedRule() {
    model.startGame(regularDeck, false, 3, 2);
    assertEquals(CardColor.RED, model.getCanvas().getCardColor());
    assertEquals(2, model.winningPaletteIndex());
  }
}
