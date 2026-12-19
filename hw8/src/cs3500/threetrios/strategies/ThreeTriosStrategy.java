package cs3500.threetrios.strategies;

import cs3500.threetrios.model.Player;
import cs3500.threetrios.model.ReadonlyThreeTriosModel;

/**
 * Strategy to play Three Trios.
 */
public interface ThreeTriosStrategy {
  /**
   * Chooses the move to make on the board.
   * @param model model to make the move on
   * @param player player to make the move for
   * @return position to play at and index of the card to be played in the player's hand
   */
  Move chooseMove(ReadonlyThreeTriosModel model, Player player);
}
