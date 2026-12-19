package cs3500.threetrios.controller;

import cs3500.threetrios.model.Color;
import cs3500.threetrios.model.Player;
import cs3500.threetrios.model.ThreeTriosGameAdapter;
import cs3500.threetrios.provider.controller.GUIController;
import cs3500.threetrios.provider.model.CellPosition;
import cs3500.threetrios.provider.model.ModelListener;
import cs3500.threetrios.provider.view.ViewFeatures;
import cs3500.threetrios.provider.view.WholeGameView;

/**
 * Adapts our Three Trios Graphics Controller to provider's interfaces.
 */
public class ControllerAdapter implements ViewFeatures, ModelListener,
        cs3500.threetrios.model.ModelListener, GUIController {
  private final ThreeTrioGraphicsController controller;
  private final WholeGameView view;
  private final Player player;
  private final ThreeTriosGameAdapter model;
  private int currentCardIdx;

  /**
   * Constructs a controller adapter.
   * @param controller adaptee controller
   * @param view view of provider's game
   * @param player player being controlled
   * @param model adapted model being played on
   */
  public ControllerAdapter(ThreeTrioGraphicsController controller, WholeGameView view,
                           Player player, ThreeTriosGameAdapter model) {
    this.controller = controller;
    this.view = view;
    this.player = player;
    this.model = model;

    this.model.addFeatureListener(this);
    this.view.addFeatureListener(this);
  }

  @Override
  public void canGo(Player currTurn) {
    if (currTurn.equals(player)) {
      this.view.allowTurn();
    }
  }

  @Override
  public void endGame() {

  }

  @Override
  public void runGame() {

  }

  @Override
  public void selectedCardNum(int selectedCardNum) {
    this.controller.selectCard(Color.RED, selectedCardNum - 1);
    this.view.update();
    this.currentCardIdx = selectedCardNum - 1;
  }

  @Override
  public void selectedGridCoord(CellPosition selectedGridCell) {
    this.controller.tileClicked(selectedGridCell.getRow(), selectedGridCell.getCol());
    this.player.removeFromHand(player.getCardFromHand(currentCardIdx));
    this.view.update();
  }

  @Override
  public void onModelStateChanged() {
    this.view.update();
  }

  @Override
  public void displayWinner() {

  }
}
