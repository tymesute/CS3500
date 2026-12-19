package cs3500.threetrios.controller;

import javax.swing.*;

import cs3500.threetrios.model.Color;
import cs3500.threetrios.model.ModelListener;
import cs3500.threetrios.model.ThreeTriosModel;

/**
 * Mock class for Three Trios Controller which logs when methods are called.
 */
public class MockController implements Features, ModelListener {
  private final StringBuilder log = new StringBuilder();
  private ThreeTriosModel model;
  private int currentCardIndex = -1;

  /**
   * Constructs a mock controller.
   * @param model model to be read/used
   */
  public MockController(ThreeTriosModel model) {
    model.addModelListener(this);
    this.model = model;
    this.currentCardIndex = -1;
  }

  @Override
  public void selectCard(Color playerColor, int cardIndex) {
    if (!model.getCurrentPlayer().equals(model.getPlayer2())) {
      throw new IllegalStateException("It's not your turn!");
    }

    if (!playerColor.equals(model.getPlayer1().getPlayerColor())) {
      throw new IllegalArgumentException("You cannot select cards from your opponent's deck!");
    }
    log.append("selectCard called\n");
    currentCardIndex = cardIndex;
  }

  @Override
  public void tileClicked(int row, int col) {
    if (currentCardIndex == -1) {
      throw new IllegalArgumentException("You must select a card before clicking on a tile.");
    }
    log.append("tileClicked called\n");
    // Reset the card index after the action
    currentCardIndex = -1;
  }

  @Override
  public void makeAIMove() {
    log.append("makeAIMove called\n");
  }

  @Override
  public void onModelStateChanged() {
    log.append("onModelStateChanged called\n");
    makeAIMove();
  }

  /**
   * Gets a log of all the methods that were called.
   * @return String of the called methods
   */
  public String getLog() {
    return log.toString();
  }
}
