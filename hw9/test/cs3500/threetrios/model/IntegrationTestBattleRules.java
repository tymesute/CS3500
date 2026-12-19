package cs3500.threetrios.model;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import cs3500.threetrios.controller.configurationreader.CardConfigReader;
import cs3500.threetrios.controller.configurationreader.GridConfigurationReader;

/**
 * Integration tests for Three Trios game with different battle rules.
 */
public class IntegrationTestBattleRules {
  private Tile[][] grid;
  private List<Card> cards;
  private ThreeTriosGameModel model;
  private Card card;
  private HumanPlayer player1;
  private HumanPlayer player2;


  @Before
  public void setup() throws IOException {
    File gridConfigFile = new File("configs" + File.separator + "noholesconfig");
    File gridConfigFileWithHole = new File("configs" + File.separator + "4x4grid");
    File cardConfigFile = new File("configs" + File.separator + "10cardconfig");

    GridConfigurationReader gridReader = new GridConfigurationReader(gridConfigFile);
    GridConfigurationReader gridReaderWithHole =
            new GridConfigurationReader(gridConfigFileWithHole);
    CardConfigReader cardReader = new CardConfigReader(cardConfigFile);

    grid = gridReader.readConfig();
    cards = cardReader.readConfig();
    model = new ThreeTriosGameModel(new DefaultRule());

    player1 = new HumanPlayer(new ArrayList<>());
    player2 = new HumanPlayer(new ArrayList<>());
  }

  @Test
  public void testBattlePhaseDefaultRule() {
    model.startGame(grid, cards, false, player1, player2);

    Card attacker = new Card("attacker", Color.BLUE, 4, 4, 4, 4);
    Card defender = new Card("defender", Color.RED, 5, 3, 1, 2);

    model.playToGrid(defender, 0, 0);
    model.playToGrid(attacker, 0, 1);

    Assert.assertTrue(model.getTile(0, 0).getCardOnTile()
            .getCardColor() == Color.BLUE);
    Assert.assertTrue(model.getTile(0, 1).getCardOnTile()
            .getCardColor() == Color.BLUE);
  }

  @Test
  public void testBattlePhaseFallenAceRule() {
    model = new ThreeTriosGameModel(new FallenAceRule(new DefaultRule()));
    model.startGame(grid, cards, false, player1, player2);

    Card attacker = new Card("attacker", Color.BLUE, 1, 1, 1, 1);
    Card defender = new Card("defender", Color.RED, 10, 10, 10,
            10);

    model.playToGrid(defender, 0, 0);
    model.playToGrid(attacker, 0, 1);

    Assert.assertTrue(model.getTile(0, 0).getCardOnTile()
            .getCardColor() == Color.BLUE);
    Assert.assertTrue(model.getTile(0, 1).getCardOnTile()
            .getCardColor() == Color.BLUE);
  }


  @Test
  public void testBattlePhaseReverseRule() {
    model = new ThreeTriosGameModel(new ReverseRule(new DefaultRule()));
    model.startGame(grid, cards, false, player1, player2);

    Card attacker = new Card("attacker", Color.RED, 3, 3, 3, 3);
    Card defender = new Card("defender", Color.BLUE, 4, 4, 4, 4);

    model.playToGrid(defender, 0, 0);
    model.playToGrid(attacker, 0, 1);

    // 4 < 3, but reversed rule
    Assert.assertTrue(model.getTile(0, 0).getCardOnTile()
            .getCardColor() == Color.RED);
    Assert.assertFalse(model.getTile(0, 1).getCardOnTile()
            .getCardColor() == Color.BLUE);
  }


  @Test
  public void testBattlePhaseReverseFallenAceRule() {
    model = new ThreeTriosGameModel(new ReverseRule(new FallenAceRule(new DefaultRule())));
    model.startGame(grid, cards, false, player1, player2);

    Card attacker = new Card("attacker", Color.BLUE, 10, 10, 10,
            10);
    Card defender = new Card("defender", Color.RED, 1, 1, 1, 1);

    model.playToGrid(defender, 0, 0);
    model.playToGrid(attacker, 0, 1);

    Assert.assertTrue(model.getTile(0, 0).getCardOnTile()
            .getCardColor() == Color.BLUE);
    Assert.assertTrue(model.getTile(0, 1).getCardOnTile()
            .getCardColor() == Color.BLUE);
  }
}
