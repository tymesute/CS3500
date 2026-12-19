package cs3500.threetrios;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import cs3500.threetrios.controller.ThreeTrioGraphicsController;
import cs3500.threetrios.controller.configurationreader.CardConfigReader;
import cs3500.threetrios.controller.configurationreader.GridConfigurationReader;
import cs3500.threetrios.model.BattleRule;
import cs3500.threetrios.model.Card;
import cs3500.threetrios.model.DefaultRule;
import cs3500.threetrios.model.FallenAceRule;
import cs3500.threetrios.model.HumanPlayer;
import cs3500.threetrios.model.MachinePlayer;
import cs3500.threetrios.model.Player;
import cs3500.threetrios.model.ReadonlyThreeTriosModel;
import cs3500.threetrios.model.ReverseRule;
import cs3500.threetrios.model.ThreeTriosGameModel;
import cs3500.threetrios.model.ThreeTriosModel;
import cs3500.threetrios.model.Tile;
import cs3500.threetrios.strategies.CornerStrategy;
import cs3500.threetrios.strategies.FlipMaxStrategy;
import cs3500.threetrios.view.HintMode;
import cs3500.threetrios.view.ThreeTriosGraphicView;
import cs3500.threetrios.view.ThreeTriosView;

/**
 * The entry point of the game that contains the main method.
 */
public class ThreeTrios {

  /**
   * The main class that calls the config file readers, initializes the MVC code
   * and runs the game to be interacted with.
   */
  public static void main(String[] args) throws IOException {

    if (args.length < 2 || args.length > 3) {
      throw new IllegalArgumentException("Enter only 2 players.");
    }

    Player[] players = new Player[2];

    for (int i = 0; i < 2; i++) { //only process the first 2 input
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

    BattleRule battleRule;
    if (args.length == 3) {
      switch (args[2].toLowerCase()) {
        case "reverse":
          battleRule = new ReverseRule(new DefaultRule());
          break;
        case "fallenace":
          battleRule = new FallenAceRule(new DefaultRule());
          break;
        case "reverse-fallenace":
          battleRule = new ReverseRule(new FallenAceRule(new DefaultRule()));
          break;
        default:
          throw new IllegalArgumentException("Enter a valid rule");
      }
    } else {
      battleRule = new DefaultRule();
    }

    File gridFile = new File("configs" + File.separator + "4x4grid");
    File cardFile = new File("configs" + File.separator + "10cardconfig");

    GridConfigurationReader gridReader = new GridConfigurationReader(gridFile);
    CardConfigReader cardReader = new CardConfigReader(cardFile);

    ThreeTriosModel model = new ThreeTriosGameModel(battleRule);

    Player player1 = players[0];
    Player player2 = players[1];


    Tile[][] grid = gridReader.readConfig();
    List<Card> cards = cardReader.readConfig();

    model.startGame(grid, cards, false, player1, player2);

    ReadonlyThreeTriosModel readonlyModel = model;


    ThreeTriosGraphicView viewPlayer1 = new ThreeTriosGraphicView(readonlyModel);
    ThreeTriosGraphicView viewPlayer2 = new ThreeTriosGraphicView(readonlyModel);

    ThreeTriosView hintView1 = new HintMode(viewPlayer1, readonlyModel);
    ThreeTriosView hintView2 = new HintMode(viewPlayer2, readonlyModel);

    ThreeTrioGraphicsController controller1 =
            new ThreeTrioGraphicsController(model, player1, hintView1);
    ThreeTrioGraphicsController controller2 =
            new ThreeTrioGraphicsController(model, player2, hintView2);

    hintView1.refreshView();
    hintView2.refreshView();
  }
}