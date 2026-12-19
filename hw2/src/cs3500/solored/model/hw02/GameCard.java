package cs3500.solored.model.hw02;

import java.util.List;
import java.util.Objects;

/**
 * Represents a Card in the Solo Red 7 that can be played to a canvas or a palette.
 * The card is made up of a color and an integer.
 */
public class GameCard implements Card {
  private final CardColor cardColor;
  private final int cardNumber;


  /**
   * Constructor for the card in the game.
   * @param cardColor color associated with card.
   * @param cardNumber number associated with card.
   */
  public GameCard(CardColor cardColor, int cardNumber) {
    this.cardColor = cardColor;
    if (cardNumber < 1 || cardNumber > 7) {
      throw new IllegalArgumentException("Invalid card number");
    }
    this.cardNumber = cardNumber;
  }

  /**
   * Overloaded constructor initializing the first canvas card
   * such that the card number won't interfere with the playable 35 cards.
   * @param cardColor color associated with card.
   */
  public GameCard(CardColor cardColor) {
    this.cardColor = cardColor;
    this.cardNumber = 0;
  }

  /**
   * Static method which returns and removes the top card of the deck.
   * @param deck list of cards to draw from.
   * @return top card of deck.
   */
  public static GameCard getTopCardOfDeck(List<GameCard> deck) {
    return deck.remove(0);
  }
  
  @Override
  public boolean equals(Object other) {
    if (!(other instanceof GameCard)) {
      return false;
    }

    GameCard otherCard = (GameCard) other;
    return cardColor == otherCard.cardColor && cardNumber == otherCard.cardNumber;
  }


  @Override
  public int hashCode() {
    return Objects.hash(cardColor, cardNumber);
  }

  @Override
  public String toString() {
    return this.cardColor.toString() + this.cardNumber;
  }

  public CardColor getCardColor() {
    return cardColor;
  }

  /**
   * Observation method to return number on card.
   * @return number on card.
   */
  public int getCardNumber() {
    return cardNumber;
  }

}
