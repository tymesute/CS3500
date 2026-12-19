package cs3500.solored.model.hw04;

import cs3500.solored.model.hw02.GameCard;
import cs3500.solored.model.hw02.RedGameModel;
import cs3500.solored.model.hw02.SoloRedGameModel;

/**
 * Responsible for creating the game and representing the game types.
 */
public class RedGameCreator {
  /**
   * An enumeration class to create different game types.
   */
  public enum GameType {
    BASIC,
    ADVANCED;
  }

  /**
   * Creates a game based on the given type using the factory method pattern.
   * @param gameType type of game selected by the player.
   * @return type of the game.
   */
  public static RedGameModel<GameCard> createGame(GameType gameType) {
    switch (gameType) {
      case BASIC:
        return new SoloRedGameModel();
      case ADVANCED:
        return new AdvancedSoloRedGameModel();
      default:
        throw new IllegalArgumentException("Invalid game type.");
    }
  }

}
