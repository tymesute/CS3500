package cs3500.threetrios.controller;

import cs3500.threetrios.controller.configurationreader.CardConfigReader;
import cs3500.threetrios.controller.configurationreader.GridConfigurationReader;
import cs3500.threetrios.model.Card;
import cs3500.threetrios.model.Color;
import cs3500.threetrios.model.MachinePlayer;
import cs3500.threetrios.model.Player;
import cs3500.threetrios.model.ThreeTriosGameModel;
import cs3500.threetrios.model.ThreeTriosModel;
import cs3500.threetrios.model.Tile;
import cs3500.threetrios.model.TileType;
import cs3500.threetrios.strategies.CornerStrategy;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertTrue;

/**
 * Controller test class using mocks.
 */
public class ThreeTrioGraphicsControllerTest {
  private MockModel model;
  private MockView viewPlayer1;
  private Player player1;
  private Player player2;
  private ThreeTrioGraphicsController controller1;
  private Player AIPlayer;
  private Tile[][] grid;
  private List<Card> cards;
  private ThreeTriosModel newModel;
  private Tile[][] newGrid;
  private List<Card> newCards;
  private File gridConfigFile;
  private File cardConfigFile;

  @Before
  public void setUp() throws IOException {
    player1 = new MockHumanPlayer(Color.RED);
    Player player2 = new MockHumanPlayer(Color.BLUE);

    model = new MockModel(player1);
    Tile[][] grid = new Tile[4][4];
    for (int i = 0; i < 4; i++) {
      for (int j = 0; j < 4; j++) {
        grid[i][j] = new Tile(null, TileType.CELL);
      }
    }

    List<Card> cards = new ArrayList<>();
    for (int i = 0; i < 9; i++) {
      cards.add(new Card("Card" + i, (i < 5) ? Color.RED : Color.BLUE, 1,
              1, 1, 1));
    }

    player1.setHand(new ArrayList<>(cards.subList(0, 5)));
    player2.setHand(new ArrayList<>(cards.subList(5, 9)));
    model.startGame(grid, cards, false, player1, player2);
    viewPlayer1 = new MockView(model);

    controller1 = new ThreeTrioGraphicsController(model, player1, viewPlayer1);
    AIPlayer = new MachinePlayer(new ArrayList<>(), new CornerStrategy());
    newModel = new ThreeTriosGameModel();
    gridConfigFile = new File(
            "configs" + File.separator + "noholesconfig");
    GridConfigurationReader gridReader = new GridConfigurationReader(gridConfigFile);
    newGrid = gridReader.readConfig();
    cardConfigFile = new File(
            "configs" + File.separator + "10cardconfig");
    CardConfigReader cardReader = new CardConfigReader(cardConfigFile);
    newCards = cardReader.readConfig();
  }

  @Test(expected = IllegalStateException.class)
  public void testSelectCardFromOpponentDeck() {
    newModel.startGame(newGrid, newCards, false, player1, AIPlayer);
    MockController Controller = new MockController(newModel);
    Controller.selectCard(Color.BLUE, 0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testTileClickedWithoutSelectingCard() {
    newModel.startGame(newGrid, newCards, false, player1, AIPlayer);
    MockController Controller = new MockController(newModel);
    Controller.tileClicked(2, 3);
  }

  @Test(expected = IllegalStateException.class)
  public void testSelectCardNotYourTurn() {
    newModel.startGame(newGrid, newCards, false, AIPlayer, player1);
    MockController Controller = new MockController(newModel);
    Controller.selectCard(Color.BLUE, 3);
  }


  @Test
  public void testSelectCardForPlayer1() {
    controller1.selectCard(Color.RED, 0);
    Assert.assertTrue(model.getLog().contains("getCurrentPlayer called"));
    Assert.assertTrue(viewPlayer1.getLog().contains("highlightCard called with: RED, 0"));
    Assert.assertTrue(viewPlayer1.getLog().contains("refreshView called"));
  }

  @Test
  public void testTileClickedForPlayer1() {
    controller1.selectCard(Color.RED, 0);
    controller1.tileClicked(2, 3);
    Assert.assertTrue(model.getLog().contains("getCurrentPlayer called"));
    Assert.assertTrue(model.getLog().contains("canPlayToGrid called with row = 2, col = 3"));
    Assert.assertTrue(model.getLog().contains(
            "playToGrid called with card = Card0, row = 2, column = 3"));
    Assert.assertTrue(viewPlayer1.getLog().contains("refreshView called"));
    Assert.assertEquals(player1, model.getCurrentPlayer());
  }

  @Test
  public void testMachineMovesAfterHuman() throws IOException {
    newModel.startGame(newGrid, newCards, false, player1, AIPlayer);
    MockController AIController = new MockController(newModel);
    newModel.playToGrid(player1.getCardFromHand(0), 1, 1);
    assertTrue(AIController.getLog().contains("onModelStateChanged called"));
    assertTrue(AIController.getLog().contains("makeAIMove called"));
  }



  @Test
  public void testCantClickOnAIWindow() {
    ThreeTrioGraphicsController AIController =
            new ThreeTrioGraphicsController(model, AIPlayer, viewPlayer1);

  }
}
