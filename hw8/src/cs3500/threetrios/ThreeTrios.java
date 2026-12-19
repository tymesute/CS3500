package cs3500.threetrios;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import cs3500.threetrios.controller.ControllerAdapter;
import cs3500.threetrios.controller.ThreeTrioGraphicsController;
import cs3500.threetrios.controller.configurationreader.CardConfigReader;
import cs3500.threetrios.controller.configurationreader.GridConfigurationReader;
import cs3500.threetrios.model.Card;
import cs3500.threetrios.model.HumanPlayer;
import cs3500.threetrios.model.MachinePlayer;
import cs3500.threetrios.model.Player;
import cs3500.threetrios.model.ReadonlyThreeTriosModel;
import cs3500.threetrios.model.ThreeTriosGameAdapter;
import cs3500.threetrios.model.ThreeTriosGameModel;
import cs3500.threetrios.model.ThreeTriosModel;
import cs3500.threetrios.model.Tile;
import cs3500.threetrios.provider.model.ThreeTriosGame;
import cs3500.threetrios.provider.player.PlayerColor;
import cs3500.threetrios.provider.view.WholeGameView;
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

    /*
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
    }*/

    File gridFile = new File("configs" + File.separator + "4x4grid");
    File cardFile = new File("configs" + File.separator + "10cardconfig");

    GridConfigurationReader gridReader = new GridConfigurationReader(gridFile);
    CardConfigReader cardReader = new CardConfigReader(cardFile);

    ThreeTriosGameModel model = new ThreeTriosGameModel();

    /*
    Player player1 = players[0];
    Player player2 = players[1];*/


    Player player1 = new HumanPlayer(new ArrayList<>());
    Player player2 = new HumanPlayer(new ArrayList<>());


    Tile[][] grid = gridReader.readConfig();
    List<Card> cards = cardReader.readConfig();

    model.startGame(grid, cards, false, player1, player2);

    ThreeTriosGameAdapter modelADT = new ThreeTriosGameAdapter(model);

    ReadonlyThreeTriosModel readonlyModel = model;
    ThreeTriosGraphicView viewPlayer1 = new ThreeTriosGraphicView(readonlyModel);
    ThreeTrioGraphicsController controller1 =
            new ThreeTrioGraphicsController(model, player1, viewPlayer1);
    viewPlayer1.refreshView();

    ThreeTrioGraphicsController controller2 =
            new ThreeTrioGraphicsController(model, player1, viewPlayer1);
    WholeGameView providerView = new WholeGameView(modelADT, PlayerColor.BLUE);
    ControllerAdapter newController2 = new ControllerAdapter(controller2, providerView, player2,
            modelADT);
    providerView.makeVisible();


    /*
    ReadonlyThreeTriosModel readonlyModel = model;
    ThreeTriosGraphicView viewPlayer1 = new ThreeTriosGraphicView(readonlyModel);
    ThreeTriosGraphicView viewPlayer2 = new ThreeTriosGraphicView(readonlyModel);
    ThreeTrioGraphicsController controller1 =
            new ThreeTrioGraphicsController(model, player1, viewPlayer1);
    ThreeTrioGraphicsController controller2 =
            new ThreeTrioGraphicsController(model, player2, viewPlayer2);

    viewPlayer1.refreshView();
    viewPlayer2.refreshView();*/
  }
}