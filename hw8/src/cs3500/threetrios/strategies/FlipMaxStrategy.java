package cs3500.threetrios.strategies;

import java.util.List;
import java.util.Objects;

import cs3500.threetrios.model.Player;
import cs3500.threetrios.model.ReadonlyThreeTriosModel;
import cs3500.threetrios.model.Card;

/**
 * Three Trios Strategy to flip as many of the opponent's cards as possible in a turn.
 */
public class FlipMaxStrategy implements ThreeTriosStrategy {

  @Override
  public Move chooseMove(ReadonlyThreeTriosModel model, Player player) {
    int rows = model.getRows();
    int cols = model.getColumns();
    List<Card> hand = player.getHand();

    Move bestMove = null;

    for (int row = 0; row < rows; row++) {
      for (int col = 0; col < cols; col++) {
        if (model.canPlayToGrid(row, col)) {
          for (int i = 0; i < hand.size(); i++) {
            Card card = hand.get(i);
            int flipCount = model.flippableCardsNum(card, row, col);

            Move candidateMove = new Move(row, col, i, flipCount);

            if (bestMove == null || candidateMove.compareTo(bestMove) < 0) {
              bestMove = candidateMove;
            }
          }
        }
      }
    }
    // If no cards are flippable, pick upper-leftmost position with the first card
    if (bestMove == null) {
      for (int r = 0; r < rows; r++) {
        for (int c = 0; c < cols; c++) {
          if (model.canPlayToGrid(r, c)) {
            return new Move(r, c, 0, 0);
          }
        }
      }
    }
    return bestMove;
  }

  @Override
  public boolean equals(Object other) {
    return other instanceof FlipMaxStrategy;
  }

  @Override
  public int hashCode() {
    return Objects.hash();
  }
}
