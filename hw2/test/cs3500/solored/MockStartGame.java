package cs3500.solored;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import cs3500.solored.model.hw02.CardColor;
import cs3500.solored.model.hw02.GameCard;
import cs3500.solored.model.hw02.RedGameModel;

/**
 * Mock class for testing the controller function with start game and that
 * the inputs are passed into the controller.
 */
public class MockStartGame implements RedGameModel<GameCard> {
  private Appendable log;
  private List<GameCard> hand;
  private List<List<GameCard>> palettes;
  private GameCard canvas;

  /**
   * Constructor for the start game model mock.
   * @param log output to the player
   */
  public MockStartGame(Appendable log) {
    this.log = log;
    this.hand = new ArrayList<>();
    this.palettes = new ArrayList<>();
    this.canvas = new GameCard(CardColor.RED);
  }

  @Override
  public void startGame(List<GameCard> deck, boolean shuffle, int numPalettes, int handSize) {
    try {
      log.append("startGame called\n");
    } catch (IOException e) {
      throw new IllegalStateException("Append failed", e);
    }

    for (int i = 0; i < handSize; i++) {
      this.hand.add(new GameCard(CardColor.BLUE, i + 1));
    }

    for (int i = 0; i < numPalettes; i++) {
      List<GameCard> palette = new ArrayList<>();
      palette.add(new GameCard(CardColor.RED, i + 1));
      this.palettes.add(palette);
    }
  }

  @Override
  public void playToPalette(int paletteIdx, int cardIdxInHand) {
    /*stub for later implementation*/
  }

  @Override
  public void playToCanvas(int cardIdxInHand) {
    /*stub for later implementation*/
  }

  @Override
  public void drawForHand() {
    /*stub for later implementation*/
  }

  @Override
  public int numOfCardsInDeck() {
    return 5;
  }

  @Override
  public int numPalettes() {
    return palettes.size();
  }

  @Override
  public int winningPaletteIndex() {
    return 0;
  }

  @Override
  public boolean isGameOver() {
    return false;
  }

  @Override
  public boolean isGameWon() {
    return false;
  }

  @Override
  public List<GameCard> getHand() {
    return hand;
  }

  @Override
  public List<GameCard> getPalette(int paletteNum) {
    return palettes.get(paletteNum);
  }

  @Override
  public GameCard getCanvas() {
    return canvas;
  }

  @Override
  public List<GameCard> getAllCards() {
    return List.of();
  }

}