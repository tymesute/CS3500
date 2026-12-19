package cs3500.solored.model.hw04;

import java.util.Random;
import static cs3500.solored.model.hw02.GameCard.getTopCardOfDeck;

/**
 * Represents an advanced version of Red Solo where more implementation rules are added
 * to playing to a palette and playing to a canvas.
 */
public class AdvancedSoloRedGameModel extends AbstractSoloRed {
  private int drawCount = 1;
  private boolean justPlayedToCanvas = false;


  /**
   * Constructor for the Advanced Red Solo 7 game model.
   */
  public AdvancedSoloRedGameModel() {
    super();
    this.drawCount = 1;
  }

  /**
   * Overloaded constructor for the advanced version of the
   * game which takes in a Random object.
   * @param random random object
   */
  public AdvancedSoloRedGameModel(Random random) {
    super();
    this.drawCount = 1;
  }

  /**
   * Method to draw one card from the top of the deck to the hand.
   */
  @Override
  public void drawForHand() {
    if (!gameHasStarted && gameIsOver) {
      throw new IllegalStateException("Game is not currently playing");
    }

    if (justPlayedToCanvas) {
      this.drawCount = 1;
    }

    while (this.drawCount > 0 && !deck.isEmpty()) {
      hand.add(getTopCardOfDeck(deck));
      this.drawCount -= 1;
    }

    this.drawCount = 1;
    this.justPlayedToCanvas = false;
    this.cardPlayedThisTurn = false;
  }

  @Override
  public void playToPalette(int paletteIdx, int cardIdxInHand) {
    super.playToPalette(paletteIdx, cardIdxInHand);
    this.justPlayedToCanvas = false;

  }

  /**
   * Override playToCanvas which sets the number of drawable card to 2.
   * @param cardIdxInHand a 0-index number representing the card to play from the hand
   */
  @Override
  public void playToCanvas(int cardIdxInHand) {
    super.playToCanvas(cardIdxInHand);
    this.justPlayedToCanvas = true;

    if (this.canvas.getCardNumber() > this.palettes.get(winningPaletteIndex()).size()) {
      this.drawCount = 2;
    } else {
      this.drawCount = 1;
    }
  }


}
