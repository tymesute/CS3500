package cs3500.threetrios.model;

import cs3500.threetrios.provider.model.Card;
import cs3500.threetrios.provider.model.CellPosition;
import cs3500.threetrios.provider.model.Grid;
import cs3500.threetrios.provider.model.ModelListener;
import cs3500.threetrios.provider.model.ThreeTriosGame;
import cs3500.threetrios.provider.player.PlayerColor;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Adapter for the ThreeTriosGameModel to the provider's ThreeTriosGame interface.
 */
public class ThreeTriosGameAdapter implements ThreeTriosGame {
  private final ThreeTriosGameModel adaptee;

  /**
   * Adapts the given model to the provider's Three Trios model interface.
   * @param adaptee ThreeTriosGameModel object.
   */
  public ThreeTriosGameAdapter(ThreeTriosGameModel adaptee) {
    this.adaptee = adaptee;
  }

  //------------------------------provider's ThreeTriosGame--------------------
  @Override
  public void makeGame(File gridConfig, File cardConfig) throws FileNotFoundException {
    // Not needed, as the game is already initialized in our setup
  }

  @Override
  public void startGame() {
    // Not needed, as the game is already started in our setup
  }

  @Override
  public void move(Card card, CellPosition position) {
    adaptee.playToGrid(((CardAdapter) card).getAdaptee(), position.getRow(),
            position.getCol());
  }

  @Override
  public void addFeatureListener(ModelListener listener) {
    this.adaptee.addModelListener((cs3500.threetrios.model.ModelListener) listener);
  }

  @Override
  public int getWinningScore() {
    if (!adaptee.isGameOver()) {
      throw new IllegalStateException("Game is not over yet.");
    }
    return Math.max(adaptee.playerScore(adaptee.getPlayer1()),
            adaptee.playerScore(adaptee.getPlayer2()));
  }

  //----------------------------provider's ReadOnlyThreeTriosGame----------
  @Override
  public int[] getDimensions() {
    return adaptee.getGridDimensions();
  }

  @Override
  public boolean canPlayAt(CellPosition position) {
    return adaptee.canPlayToGrid(position.getRow(), position.getCol());
  }

  @Override
  public int numOfFlipsIf(Card card, CellPosition position) {
    return adaptee.flippableCardsNum(((CardAdapter) card).getAdaptee(),
            position.getRow(), position.getCol());
  }

  @Override
  public int scoreOf(Player player) {
    return adaptee.playerScore(player);
  }

  @Override
  public Player getWinner() throws IllegalStateException {
    return adaptee.getWinner();
  }

  @Override
  public Grid getROGrid() {
    return new GridAdapter(adaptee);
  }

  @Override
  public List<Card> getROHandOf(PlayerColor color) {
    if (color == PlayerColor.RED) {
      return adaptee.getPlayer1().getHand().stream()
              .map(CardAdapter::new)
              .collect(Collectors.toList());
    } else if (color == PlayerColor.BLUE) {
      return adaptee.getPlayer2().getHand().stream()
              .map(CardAdapter::new)
              .collect(Collectors.toList());
    }
    throw new IllegalArgumentException("Invalid player color.");
  }
}
