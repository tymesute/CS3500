package cs3500.threetrios.view;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import cs3500.threetrios.model.Card;
import cs3500.threetrios.model.DefaultRule;
import cs3500.threetrios.model.HumanPlayer;
import cs3500.threetrios.model.ThreeTriosGameModel;
import cs3500.threetrios.model.Player;
import cs3500.threetrios.model.Tile;
import cs3500.threetrios.controller.configurationreader.CardConfigReader;
import cs3500.threetrios.controller.configurationreader.GridConfigurationReader;

/**
 * Class to test view for Three Trios game.
 */
public class TestView {

  private ThreeTriosGameModel model;
  private Player player1;
  private Player player2;
  private StringBuilder output;
  private GameTextView view;

  @Before
  public void setUp() {
    player1 = new HumanPlayer(new ArrayList<>());
    player2 = new HumanPlayer(new ArrayList<>());
    model = new ThreeTriosGameModel(new DefaultRule());
    output = new StringBuilder();
  }

  @Test(expected = IllegalArgumentException.class)
  public void testNullModel() {
    GameTextView view  = new GameTextView(null, System.out);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testNullAppendable() {
    GameTextView view  = new GameTextView(new ThreeTriosGameModel(new DefaultRule()), null);
  }

  @Test
  public void testEmptyGridAllCellRenders() throws IOException {
    File gridFile = new File("configs" + File.separator + "noholesconfig");
    File cardFile = new File("configs" + File.separator + "10cardconfig");

    GridConfigurationReader gridReader = new GridConfigurationReader(gridFile);
    CardConfigReader cardReader = new CardConfigReader(cardFile);

    Tile[][] grid = gridReader.readConfig();
    List<Card> cards = cardReader.readConfig();

    model.startGame(grid, cards, false, player1, player2);

    view = new GameTextView(model, output);
    view.render();

    String expectedOutput = "Player: RED\n" +
            "\n" +
            "Grid:\n" +
            "_ _ _ \n" +
            "_ _ _ \n" +
            "_ _ _ \n" +
            "\n" +
            "Hand:\n" +
            "CARD_1 A 9 8 7\n" +
            "CARD_2 1 5 3 8\n" +
            "CARD_3 9 6 A 2\n" +
            "CARD_4 4 2 5 1\n" +
            "CARD_5 3 9 2 6\n";
    Assert.assertEquals(expectedOutput, output.toString());
  }


  @Test
  public void testGridWithCardsOnBoardRenders() throws IOException {
    File gridFile = new File("configs" + File.separator + "4x4grid");
    File cardFile = new File("configs" + File.separator + "10cardconfig");

    GridConfigurationReader gridReader = new GridConfigurationReader(gridFile);
    CardConfigReader cardReader = new CardConfigReader(cardFile);

    Tile[][] grid = gridReader.readConfig();
    List<Card> cards = cardReader.readConfig();

    model.startGame(grid, cards, false, player1, player2);

    Card player1Card = player1.getHand().get(0);
    Card player2Card = player2.getHand().get(0);

    model.playToGrid(player1Card, 1, 0); // Place player1's card at (1, 1)
    model.getCurrentPlayer().removeFromHand(player1Card);

    model.playToGrid(player2Card, 1, 3); // Place player2's card at (2, 2)
    model.getCurrentPlayer().removeFromHand(player2Card);

    view = new GameTextView(model, output);
    view.render();

    String expectedOutput = "Player: RED\n" +
            "\n" +
            "Grid:\n" +
            "        \n" +
            "R _ _ B \n" +
            "  _   _ \n" +
            "_ _ _   \n" +
            "\n" +
            "Hand:\n" +
            "CARD_1 A 9 8 7\n" +
            "CARD_2 1 5 3 8\n" +
            "CARD_3 9 6 A 2\n" +
            "CARD_4 4 2 5 1\n" +
            "CARD_5 3 9 2 6\n";

    Assert.assertEquals(expectedOutput, output.toString());
  }



  @Test
  public void testRenderFlipEffect() throws IOException {
    File gridFile = new File("configs" + File.separator + "4x4grid");
    File cardFile = new File("configs" + File.separator + "10cardconfig");

    GridConfigurationReader gridReader = new GridConfigurationReader(gridFile);
    CardConfigReader cardReader = new CardConfigReader(cardFile);

    Tile[][] grid = gridReader.readConfig();
    List<Card> cards = cardReader.readConfig();

    model.startGame(grid, cards, false, player1, player2);

    Card player1Card = player1.getHand().get(0);
    Card player2Card = player2.getHand().get(3);

    model.playToGrid(player1Card, 1, 1);
    model.getCurrentPlayer().removeFromHand(player1Card);

    model.playToGrid(player2Card, 1, 2);
    model.getCurrentPlayer().removeFromHand(player2Card);

    view = new GameTextView(model, output);
    view.render();

    String expectedOutput = "Player: BLUE\n" +
            "\n" +
            "Grid:\n" +
            "        \n" +
            "_ B B _ \n" +
            "  _   _ \n" +
            "_ _ _   \n" +
            "\n" +
            "Hand:\n" +
            "CARD_1 A 9 8 7\n" +
            "CARD_2 1 5 3 8\n" +
            "CARD_3 9 6 A 2\n" +
            "CARD_4 4 2 5 1\n" +
            "CARD_5 3 9 2 6\n";

    Assert.assertEquals(expectedOutput, output.toString());
  }

  @Test
  public void testRenderComboEffect() throws IOException {
    File gridFile = new File("configs" + File.separator + "4x4grid");
    File cardFile = new File("configs" + File.separator + "10cardconfig");

    GridConfigurationReader gridReader = new GridConfigurationReader(gridFile);
    CardConfigReader cardReader = new CardConfigReader(cardFile);

    Tile[][] grid = gridReader.readConfig();
    List<Card> cards = cardReader.readConfig();

    model.startGame(grid, cards, false, player1, player2);

    Card player1Card = player1.getHand().get(0);
    Card player2Card = player2.getHand().get(3);

    model.playToGrid(player1Card, 1, 1);
    model.getCurrentPlayer().removeFromHand(player1Card);

    model.playToGrid(player1Card, 2, 1);
    model.getCurrentPlayer().removeFromHand(player1Card);

    model.playToGrid(player2Card, 1, 2);
    model.getCurrentPlayer().removeFromHand(player2Card);

    view = new GameTextView(model, output);
    view.render();

    String expectedOutput = "Player: BLUE\n" +
            "\n" +
            "Grid:\n" +
            "        \n" +
            "_ B B _ \n" +
            "  B   _ \n" +
            "_ _ _   \n" +
            "\n" +
            "Hand:\n" +
            "CARD_6 1 3 7 4\n" +
            "CARD_7 7 8 4 3\n" +
            "CARD_8 3 A 9 1\n" +
            "CARD_10 1 3 4 9\n";

    Assert.assertEquals(expectedOutput, output.toString());
  }

}


