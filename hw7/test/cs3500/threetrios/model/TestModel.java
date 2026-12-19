package cs3500.threetrios.model;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import cs3500.threetrios.controller.MockController;
import cs3500.threetrios.controller.ThreeTrioGraphicsController;
import cs3500.threetrios.controller.configurationreader.CardConfigReader;
import cs3500.threetrios.controller.configurationreader.GridConfigurationReader;
import cs3500.threetrios.strategies.CornerStrategy;

import static org.junit.Assert.assertTrue;

/**
 * Test class for Three Trios Model behavior.
 */
public class TestModel {
  private Tile[][] grid;
  private Tile[][] gridWithHole;
  private List<Card> cards;
  private ThreeTriosModel model;
  private Card card;

  @Before
  public void setup() throws IOException {
    File gridConfigFile = new File(
            "configs" + File.separator + "noholesconfig");
    File gridConfigFileWithHole = new File(
            "configs" + File.separator + "4x4grid");
    File cardConfigFile = new File(
            "configs" + File.separator + "10cardconfig");
    GridConfigurationReader gridReader = new GridConfigurationReader(gridConfigFile);
    GridConfigurationReader gridReaderWithHole =
            new GridConfigurationReader(gridConfigFileWithHole);
    CardConfigReader cardReader = new CardConfigReader(cardConfigFile);

    gridWithHole = gridReaderWithHole.readConfig();
    grid = gridReader.readConfig();

    cards = cardReader.readConfig();

    model = new ThreeTriosGameModel();

    card = new Card("card", Color.BLUE, 1, 2, 3, 4);
  }

  //----------------------------Assignment 6 Tests-----------------------------------
  @Test
  public void testGetGridDimensions() {
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));

    int[] dimensions = model.getGridDimensions();
    Assert.assertEquals(dimensions[0], grid.length);
    Assert.assertEquals(dimensions[1], grid[0].length);
  }

  @Test(expected = IllegalStateException.class)
  public void testGetGridDimensionsBeforeGameStart() {
    model.getGridDimensions();
  }

  @Test
  public void testContentOfCellValid() {
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));

    Card card = new Card("card1", Color.RED, 1, 2, 3, 4);
    model.playToGrid(card, 0, 0);
    Assert.assertEquals(model.contentOfCell(0, 0), card);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testContentOfCellHoleTile() {
    model.startGame(gridWithHole, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));

    model.contentOfCell(0, 0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testContentOfCellOutOfBounds() {
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));

    model.contentOfCell(-1, -1);
  }

  @Test
  public void testGetCardOwnerValid() {
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));

    Card card = new Card("card1", Color.RED, 1, 2, 3, 4);
    model.playToGrid(card, 0, 0);
    Assert.assertEquals(model.getCardOwner(0, 0), model.getPlayer1());
  }

  @Test(expected = IllegalArgumentException.class)
  public void testGetCardOwnerOnHoleTile() {
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));

    model.getCardOwner(0, 0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testGetCardOwnerNoCardOnTile() {
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));

    model.getCardOwner(0, 1);
  }

  @Test
  public void testCanPlayToGridValid() {
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));

    Assert.assertTrue(model.canPlayToGrid(0, 1));
  }

  @Test
  public void testCanPlayToGridOccupiedTile() {
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));

    Card card = new Card("card1", Color.RED, 1, 2, 3, 4);
    model.playToGrid(card, 0, 1);
    Assert.assertFalse(model.canPlayToGrid(0, 1));
  }

  @Test
  public void testCanPlayToGridHoleTile() {
    model.startGame(gridWithHole, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));

    Assert.assertFalse(model.canPlayToGrid(0, 0));
  }

  @Test
  public void testPlayerScoreValid() {
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));

    Player player = model.getPlayer1();
    Assert.assertEquals(model.playerScore(player), 5);
  }

  @Test
  public void testFlippableCardsNumValid() {
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));

    Card card1 = new Card("card1", Color.RED, 3, 3, 3, 3);
    Card card2 = new Card("card2", Color.BLUE, 1, 1, 1, 1);

    model.playToGrid(card2, 0, 0);
    Assert.assertEquals(model.flippableCardsNum(card1, 0, 1), 1);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testFlippableCardsNumInvalidTile() {
    model.startGame(gridWithHole, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));

    Card card1 = new Card("card1", Color.RED, 3, 3, 3, 3);
    model.flippableCardsNum(card1, 0, 0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testFlippableCardsNumOccupiedTile() {
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));

    Card card1 = new Card("card1", Color.RED, 3, 3, 3, 3);
    model.playToGrid(card1, 0, 0);
    model.flippableCardsNum(card1, 0, 0);
  }

  @Test
  public void testPlayerCannotFlipOwnCards() {
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));

    Card redCard = new Card("RedCard", Color.RED, 5, 5, 5, 5);
    model.playToGrid(redCard, 1, 1);

    Card anotherRedCard = new Card("AnotherRedCard", Color.RED, 6, 6, 6, 6);
    model.playToGrid(anotherRedCard, 1, 2);
    Assert.assertEquals(Color.RED, grid[1][1].getCardOnTile().getCardColor());
    Assert.assertEquals(Color.RED, grid[1][2].getCardOnTile().getCardColor());
  }

  //--------------------------------------------------------------------------------

  @Test(expected = IllegalArgumentException.class)
  public void testPlayerConstructorNullHand() {
    Player player = new HumanPlayer(null);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testCardNullName() {
    Card card = new Card(null, Color.BLUE, 1,
            2, 3, 4);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testCardNullColor() {
    Card card = new Card("card", null,
            1, 2, 3, 4);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testTileNullType() {
    Tile tile = new Tile(new Card("card", Color.BLUE, 1,
            2, 3, 4), null);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testModelNullRandom() {
    ThreeTriosModel model =
            new ThreeTriosGameModel(null);
  }

  @Test
  public void testGetTileType() {
    Tile tile = new Tile(card, TileType.CELL);
    Assert.assertEquals(tile.getTileType(), TileType.CELL);
  }

  @Test
  public void testGetCardOnTile() {
    Tile tile = new Tile(card, TileType.CELL);
    Assert.assertEquals(tile.getCardOnTile(), card);
  }

  @Test
  public void testGetPlayerColor() {
    List<Card> hand = List.of(
            new Card("card 1", Color.BLUE, 1, 2, 3, 4),
            new Card("card 2", Color.BLUE, 4, 3, 2, 1));
    Player player = new HumanPlayer(hand);
    Assert.assertEquals(player.getPlayerColor(), Color.BLUE);
  }

  @Test
  public void testGetHand() {
    List<Card> hand = List.of(
            new Card("card 1", Color.BLUE, 1, 2, 3, 4),
            new Card("card 2", Color.BLUE, 4, 3, 2, 1));
    Player player = new HumanPlayer(hand);
    Assert.assertEquals(player.getHand(),
            List.of(
                    new Card("card 1", Color.BLUE, 1, 2, 3, 4),
                    new Card("card 2", Color.BLUE, 4, 3, 2, 1)));
  }

  @Test
  public void testGetCardFromHand() {
    List<Card> hand = List.of(
            new Card("card 1", Color.BLUE, 1, 2, 3, 4),
            new Card("card 2", Color.BLUE, 4, 3, 2, 1));
    Player player = new HumanPlayer(hand);
    Assert.assertEquals(player.getCardFromHand(0),
            new Card("card 1", Color.BLUE, 1, 2, 3, 4));
  }

  @Test
  public void testSetHand() {
    List<Card> hand = List.of(
            new Card("card 1", Color.BLUE, 1, 2, 3, 4),
            new Card("card 2", Color.BLUE, 4, 3, 2, 1));
    Player player = new HumanPlayer(hand);
    List<Card> newHand = List.of(
            new Card("card 3", Color.BLUE, 5, 6, 7, 8));
    player.setHand(newHand);
    Assert.assertEquals(player.getHand(),
            List.of(
                    new Card("card 3", Color.BLUE, 5, 6, 7, 8)));
  }

  @Test
  public void testRemoveFromHand() {
    List<Card> hand = new ArrayList<Card>();
    hand.add(new Card("card 1", Color.BLUE, 1, 2, 3, 4));
    hand.add(new Card("card 2", Color.BLUE, 4, 3, 2, 1));
    Player player = new HumanPlayer(hand);
    player.removeFromHand(new Card("card 1", Color.BLUE, 1, 2, 3,
            4));
    Assert.assertEquals(player.getHand(),
            List.of(
                    new Card("card 2", Color.BLUE, 4, 3, 2,1)));
  }

  @Test
  public void testGetCardColor() {
    Assert.assertEquals(card.getCardColor(), Color.BLUE);
  }

  @Test
  public void testGetCardName() {
    Assert.assertEquals(card.getCardName(), "card");
  }

  @Test
  public void testGetAttackValue() {
    Assert.assertEquals(card.getAttackValue("north"),
            1);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testGetAttackValueInvalidDirection() {
    card.getAttackValue("gibberish");
  }

  @Test
  public void testSetOwnerColor() {
    card.setOwnerColor(Color.RED);
    Assert.assertEquals(card.getCardColor(), Color.RED);
  }

  @Test
  public void testSetOwnerColorSameColor() {
    card.setOwnerColor(Color.BLUE);
    Assert.assertEquals(card.getCardColor(), Color.BLUE);
  }

  @Test
  public void testComboAttack() {
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));

    Card cardToPlay = new Card("Blue", Color.BLUE,1,2,3,4);
    model.playToGrid(cardToPlay, 0, 1);

    Card cardToPlay2 = new Card("Blue2", Color.BLUE,1,2,3,4);
    model.playToGrid(cardToPlay2, 1, 2);

    Card cardToPlay3 = new Card("Blue3", Color.BLUE, 1, 1, 1, 1);
    model.playToGrid(cardToPlay3, 2, 2);

    //placing red in the middle should create a rippling effect
    Card cardToPlay4 = new Card("Red", Color.RED, 5, 6, 7, 8);
    model.playToGrid(cardToPlay4, 1, 1);

    Assert.assertEquals(grid[0][1].getCardOnTile().getCardColor(), Color.RED);
    Assert.assertEquals(grid[1][2].getCardOnTile().getCardColor(), Color.RED);
    Assert.assertEquals(grid[2][2].getCardOnTile().getCardColor(), Color.RED);
  }

  @Test
  public void testGetRows() {
    ThreeTriosModel model = new ThreeTriosGameModel();
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));
    Assert.assertEquals(model.getRows(), 3);
  }

  @Test
  public void testGetColumns() {
    ThreeTriosModel model = new ThreeTriosGameModel();
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));
    Assert.assertEquals(model.getColumns(), 3);
  }

  @Test
  public void testGetTile() throws IOException {
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));

    Card cardToPlay = new Card("Blue", Color.BLUE,1,2,3,4);
    model.playToGrid(cardToPlay, 0, 1);
    Assert.assertEquals(model.getTile(0, 1), new Tile(cardToPlay, TileType.CELL));
  }

  @Test
  public void testGetCurrentPlayer() throws IOException {
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));
    ArrayList<Card> hand = new ArrayList<>();
    hand.add(new Card("CARD_1", Color.RED, 10, 9, 8, 7));
    hand.add(new Card("CARD_2", Color.RED, 1, 5, 3, 8));
    hand.add(new Card("CARD_3", Color.RED, 9, 6, 10, 2));
    hand.add(new Card("CARD_4", Color.RED, 4, 2, 5, 1));
    hand.add( new Card("CARD_5", Color.RED, 3, 9, 2, 6));

    model.getCurrentPlayer().setHand(hand);
    Assert.assertEquals(model.getCurrentPlayer(), new HumanPlayer(hand));
  }

  @Test(expected = IllegalStateException.class)
  public void testStartGameInProgress() {
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));
  }

  @Test(expected = IllegalArgumentException.class)
  public void testStartGameAfterEnding() {
    Tile[][] grid = new Tile[0][0];
    List<Card> cards = new ArrayList<>();
    cards.add(new Card("card 1", Color.BLUE, 1, 2, 3, 4));
    cards.add(new Card("card 2", Color.BLUE, 2, 3, 4, 5));

    ThreeTriosModel model = new ThreeTriosGameModel();
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));
  }

  @Test(expected = IllegalArgumentException.class)
  public void testInvalidNumberOfCards() throws IOException {
    File gridConfigFile = new File(
            "configs" + File.separator + "reachableholeconfig");
    File cardConfigFile = new File(
            "configs" + File.separator + "10cardconfig");
    GridConfigurationReader gridReader = new GridConfigurationReader(gridConfigFile);
    CardConfigReader cardReader = new CardConfigReader(cardConfigFile);
    Tile[][] grid = gridReader.readConfig();
    List<Card> cards = cardReader.readConfig();

    ThreeTriosModel model = new ThreeTriosGameModel();
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));
  }

  @Test(expected = IllegalArgumentException.class)
  public void testDuplicateCards() {
    Tile[][] grid = new Tile[0][0];
    List<Card> cards = new ArrayList<>();
    cards.add(new Card("card 1", Color.BLUE, 1, 2, 3, 4));
    cards.add(new Card("card 1", Color.BLUE, 1, 2, 3, 4));

    ThreeTriosModel model = new ThreeTriosGameModel();
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));
  }

  @Test(expected = IllegalArgumentException.class)
  public void testEvenGridSize() {
    Tile[][] grid = new Tile[2][2];
    grid[0][0] = new Tile(null, TileType.CELL);
    grid[0][1] = new Tile(null, TileType.CELL);
    grid[1][0] = new Tile(null, TileType.CELL);
    grid[1][1] = new Tile(null, TileType.CELL);
    List<Card> cards = new ArrayList<>();
    cards.add(new Card("card 1", Color.BLUE, 1, 2, 3, 4));
    cards.add(new Card("card 2", Color.BLUE, 1, 1, 1, 4));

    ThreeTriosModel model = new ThreeTriosGameModel();
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));
  }

  @Test
  public void testIsGameOverTrue() {
    Tile[][] grid = new Tile[1][1];
    grid[0][0] = new Tile(null, TileType.CELL);
    List<Card> cards = new ArrayList<>();
    cards.add(new Card("card 1", Color.BLUE, 1, 2, 3, 4));
    cards.add(new Card("card 2", Color.BLUE, 1, 1, 1, 4));

    ThreeTriosModel model = new ThreeTriosGameModel();
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));
    model.playToGrid(model.getCurrentPlayer().getCardFromHand(0), 0, 0);
    Assert.assertEquals(model.isGameOver(), true);
  }

  @Test
  public void testIsGameOverFalse() {
    Tile[][] grid = new Tile[1][1];
    grid[0][0] = new Tile(null, TileType.CELL);
    List<Card> cards = new ArrayList<>();
    cards.add(new Card("card 1", Color.BLUE, 1, 2, 3, 4));
    cards.add(new Card("card 2", Color.BLUE, 1, 1, 1, 4));

    ThreeTriosModel model = new ThreeTriosGameModel();
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));
    Assert.assertEquals(model.isGameOver(), false);
  }

  @Test
  public void testPlayToGridPlacesCard() {
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));
    Card card = new Card("card", Color.RED, 1, 2, 3, 4);
    model.playToGrid(card, 0, 0);
    Assert.assertEquals(grid[0][0], new Tile(card, TileType.CELL));
  }

  @Test
  public void testPlaceCardNextToWeakerEnemy() {
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));
    Card card1 = new Card("card1", Color.RED, 1, 2, 3, 4);
    Card card2 = new Card("card2", Color.BLUE, 5, 5, 5, 5);
    model.playToGrid(card1, 0, 0);
    model.playToGrid(card2, 0, 1);

    Assert.assertEquals(model.getTile(0, 0).getCardOnTile().getCardColor(),
            Color.BLUE);
  }

  @Test
  public void testPlaceCardNextToStrongerEnemy() {
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));
    Card card1 = new Card("card1", Color.RED, 5, 5, 5, 5);
    Card card2 = new Card("card2", Color.BLUE, 1, 2, 3, 4);
    model.playToGrid(card1, 0, 0);
    model.playToGrid(card2, 0, 1);

    Assert.assertEquals(model.getTile(0, 1).getCardOnTile().getCardColor(),
            Color.BLUE);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testPlayOutOfBounds() {
    model.startGame(grid, cards, false, new HumanPlayer(new ArrayList<>()),
            new HumanPlayer(new ArrayList<>()));
    Card card1 = new Card("card1", Color.RED, 5, 5, 5, 5);
    model.playToGrid(card1, -1, -1);
  }

}
