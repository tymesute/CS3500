package cs3500.threetrios.strategies;

import java.util.List;
import java.util.Objects;

import cs3500.threetrios.model.HumanPlayer;
import cs3500.threetrios.model.Player;
import cs3500.threetrios.model.ReadonlyThreeTriosModel;
import cs3500.threetrios.model.Card;

/**
 * Three Trios Strategy to place "strong" cards in the corners of the board such that the exposed
 * attack values are unlikely to be taken over.
 */
public class CornerStrategy implements ThreeTriosStrategy {
  @Override
  public Move chooseMove(ReadonlyThreeTriosModel model, Player player) {
    int rows = model.getRows();
    int cols = model.getColumns();
    List<Card> hand = player.getHand();
    int takenCorner = 0;
    int[][] corners = {{0, 0}, {0, cols - 1}, {rows - 1, 0}, {rows - 1, cols - 1}};
    Move bestMove = null;

    for (int[] corner : corners) {
      int row = corner[0];
      int col = corner[1];

      if (model.canPlayToGrid(row, col)) {
        for (int i = 0; i < hand.size(); i++) {
          Card card = hand.get(i);
          int attackValueSum = card.getAttackValue("NORTH")
                  + card.getAttackValue("SOUTH")
                  + card.getAttackValue("EAST")
                  + card.getAttackValue("WEST");

          Move candidateMove = new Move(row, col, i, attackValueSum);

          if (bestMove == null || candidateMove.compareTo(bestMove) < 0) {
            bestMove = candidateMove;
          }
        }
      }
      else {
        takenCorner++;
      }
    }
    // If corners are taken, pick upper-leftmost position with the first card
    if (takenCorner == 4) {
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
    return other instanceof CornerStrategy;
  }

  @Override
  public int hashCode() {
    return Objects.hash();
  }
}