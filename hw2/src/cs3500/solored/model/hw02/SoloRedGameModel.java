package cs3500.solored.model.hw02;

import java.util.Random;
import cs3500.solored.model.hw04.AbstractSoloRed;
import static cs3500.solored.model.hw02.GameCard.getTopCardOfDeck;

/**
 * The model of the Red Solo 7 game which manages and stores the of logic/components
 * of the game such as a deck, palettes, a hand, and a canvas.
 */
public class SoloRedGameModel extends AbstractSoloRed {
  /**
   * Constructor for the Red Solo 7 game model.
   */
  public SoloRedGameModel() {
    super();
  }

  /**
   * Overloaded constructor for the game which takes in a Random object.
   * @param random random object
   */
  public SoloRedGameModel(Random random) {
    super();
    this.random = random;
  }


  @Override
  public void drawForHand() {
    if (!gameHasStarted && gameIsOver) {
      throw new IllegalStateException("Game is not currently playing");
    }
    while (hand.size() < handSize && !deck.isEmpty()) {
      hand.add(getTopCardOfDeck(deck));
    }
    cardPlayedThisTurn = false;
  }



}
