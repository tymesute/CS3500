package cs3500.solored;

import java.io.InputStreamReader;
import java.util.List;

import cs3500.solored.controller.RedGameController;
import cs3500.solored.controller.SoloRedTextController;
import cs3500.solored.model.hw02.GameCard;
import cs3500.solored.model.hw02.RedGameModel;
import cs3500.solored.model.hw04.RedGameCreator;

/**
 * The entry point of the game which holds the main method.
 */
public final class SoloRed {
  /**
   * The main method of the game which contains the command line arguments,
   * allowing the player to select which game type to play.
   * @param args string .command line arguments
   */
  public static void main(String[] args) {
    if (args.length < 1) {
      throw new IllegalArgumentException("Please specify the game type (basic or advanced).");
    }

    int numPalettes = 4;
    int handSize = 7;
    String gameType = args[0];

    RedGameModel<GameCard> model;
    switch (gameType) {
      case "basic":
        model = RedGameCreator.createGame(RedGameCreator.GameType.BASIC);
        break;
      case "advanced":
        model = RedGameCreator.createGame(RedGameCreator.GameType.ADVANCED);
        break;
      default:
        throw new IllegalArgumentException();
    }


    //palette
    if (args.length >= 2) {
      try {
        numPalettes = Integer.parseInt(args[1]);
        if (numPalettes < 2 || numPalettes > 35) {
          numPalettes = 4;
        }
      } catch (IllegalArgumentException ignored) {
      }
    }

    //hand size
    if (args.length >= 3) {
      try {
        handSize = Integer.parseInt(args[2]);
        if (handSize < 1 || handSize + numPalettes > 35) {
          handSize = 7;
        }
      } catch (IllegalArgumentException ignored) {
      }
    }


    List<GameCard> fullDeck = model.getAllCards();
    RedGameController gameController = new SoloRedTextController(new InputStreamReader(System.in),
            System.out);
    gameController.playGame(model, fullDeck, true, numPalettes, handSize);
  }
}