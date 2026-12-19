package cs3500.threetrios;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import cs3500.threetrios.controller.ThreeTrioGraphicsController;
import cs3500.threetrios.controller.configurationreader.CardConfigReader;
import cs3500.threetrios.controller.configurationreader.GridConfigurationReader;
import cs3500.threetrios.model.Card;
import cs3500.threetrios.model.HumanPlayer;
import cs3500.threetrios.model.MachinePlayer;
import cs3500.threetrios.model.Player;
import cs3500.threetrios.model.ReadonlyThreeTriosModel;
import cs3500.threetrios.model.ThreeTriosGameModel;
import cs3500.threetrios.model.ThreeTriosModel;
import cs3500.threetrios.model.Tile;
import cs3500.threetrios.strategies.CornerStrategy;
import cs3500.threetrios.strategies.FlipMaxStrategy;
import cs3500.threetrios.view.ThreeTriosGraphicView;

/**
 * The entry point of the game that contains the main method.
 */
public class ThreeTrios {

  /**
   * The main class that calls the config file readers, initializes the MVC code
   * and runs the game to be interacted with.
   */
  public static void main(String[] args) throws IOException {

    if (args.length != 2) {
      throw new IllegalArgumentException("Enter only 2 players.");
    }

    Player[] players = new Player[args.length];

    for (int i = 0; i < players.length; i++) {
      switch (args[i].toLowerCase()) {
        case "human":
          players[i] = new HumanPlayer(new ArrayList<>());
          break;
        case "cornerbot":
          players[i] = new MachinePlayer(new ArrayList<>(), new CornerStrategy());
          break;
        case "flipmaxbot":
          players[i] = new MachinePlayer(new ArrayList<>(), new FlipMaxStrategy());
          break;
        default:
          throw new IllegalArgumentException("Enter a valid player/strategy type.");
      }
    }

    File gridFile = new File("configs" + File.separator + "4x4grid");
    File cardFile = new File("configs" + File.separator + "10cardconfig");

    GridConfigurationReader gridReader = new GridConfigurationReader(gridFile);
    CardConfigReader cardReader = new CardConfigReader(cardFile);

    ThreeTriosModel model = new ThreeTriosGameModel();

    Player player1 = players[0];
    Player player2 = players[1];

    Tile[][] grid = gridReader.readConfig();
    List<Card> cards = cardReader.readConfig();

    model.startGame(grid, cards, false, player1, player2);

    // play red
    /*Card player1Card = player1.getHand().get(0);
    model.playToGrid(player1Card, 1, 1);
    player1.removeFromHand(player1Card);*/

    // play blue
    /*Card player2Card = player2.getHand().get(0);
    model.playToGrid(player2Card, 1, 3);
    player2.removeFromHand(player2Card);*/


    ReadonlyThreeTriosModel readonlyModel = model;
    ThreeTriosGraphicView viewPlayer1 = new ThreeTriosGraphicView(readonlyModel);
    ThreeTriosGraphicView viewPlayer2 = new ThreeTriosGraphicView(readonlyModel);
    ThreeTrioGraphicsController controller1 =
            new ThreeTrioGraphicsController(model, player1, viewPlayer1);
    ThreeTrioGraphicsController controller2 =
            new ThreeTrioGraphicsController(model, player2, viewPlayer2);

    viewPlayer1.refreshView();
    viewPlayer2.refreshView();
  }
}