package cs3500.threetrios.view;

import cs3500.threetrios.model.Card;
import cs3500.threetrios.model.ThreeTriosModel;

import java.io.IOException;
import java.util.List;

/**
 * Text view to render a game of Three Trios to users.
 * ex.
 * Player: BLUE
 *
 * <p> Grid:
 * _ R _
 * _ R R
 * _ _ R </p>
 *
 * <p> Hand:
 * CARD_1 A 9 8 7
 * CARD_2 1 5 3 8
 * CARD_3 9 6 A 2
 * CARD_4 4 2 5 1
 * CARD_5 3 9 2 6 </p>
 */
public class GameTextView {
  private final ThreeTriosModel model;
  private final Appendable out;

  /**
   * Instantiates view of the Three Trios game.
   * @param model model to be rendered
   * @param out Appendable object to output to the user
   */
  public GameTextView(ThreeTriosModel model, Appendable out) {
    if (model == null || out == null) {
      throw new IllegalArgumentException("Model or Appendable cannot be null");
    }
    this.model = model;
    this.out = out;
  }

  /**
   * Renders a textual view of the Three Trios game.
   * @throws IOException iff an error occurs with input/output
   */
  public void render() throws IOException {
    this.out.append(this.toString());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();

    // Display current player
    sb.append("Player: ").append(
            model.getCurrentPlayer().getPlayerColor().toString()).append("\n\n");

    // Display the grid
    sb.append("Grid:\n");
    for (int row = 0; row < model.getRows(); row++) {
      for (int col = 0; col < model.getColumns(); col++) {
        switch (model.getTile(row, col).getTileType()) {
          case HOLE:
            sb.append(" ");
            break;
          case CELL:
            if (model.getTile(row, col).getCardOnTile() == null) {
              sb.append("_");
            } else {
              sb.append(model.getTile(row, col)
                      .getCardOnTile().getCardColor().toString().charAt(0));
            }
            break;
          default:
            throw new IllegalStateException(
                    "Tile at (" + row + col + ") is neither a hole nor a cell.");
        }
        sb.append(" ");
      }
      sb.append("\n");
    }

    // Display player's hand
    sb.append("\nHand:\n");
    List<Card> hand = model.getCurrentPlayer().getHand();
    for (Card card : hand) {
      sb.append(card.getCardName()).append(" ")
              .append(formatAttackValue(card.getAttackValue("north"))).append(" ")
              .append(formatAttackValue(card.getAttackValue("south"))).append(" ")
              .append(formatAttackValue(card.getAttackValue("east"))).append(" ")
              .append(formatAttackValue(card.getAttackValue("west"))).append("\n");
    }

    return sb.toString();

  }

  // Renders an attack value of 10 as "A" to the user
  private String formatAttackValue(int value) {
    return value == 10 ? "A" : Integer.toString(value);
  }
}
