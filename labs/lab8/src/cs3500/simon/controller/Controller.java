package cs3500.simon.controller;

import cs3500.simon.model.Simon;
import cs3500.simon.model.ColorGuess;
import cs3500.simon.view.SimonView;
import cs3500.simon.view.ViewFeatures;

/**
 * Controller class of the game.
 */
public class Controller implements ViewFeatures {
  private final Simon model;
  private final SimonView view;

  /**
   * Constructor for controller.
   * @param model model of game.
   * @param view view of game.
   */
  public Controller(Simon model, SimonView view) {
    this.model = model;
    this.view = view;
    this.view.addFeatureListener(this);
  }

  public void goGame() {
    this.view.display(true);
  }

  @Override
  public void selectedColor(ColorGuess s) {
    boolean success = this.model.enterNextColor(s);
    if (success) {
      this.view.advance();
    } else {
      this.view.error();
    }
  }

  @Override
  public void quit() {
    System.exit(0);
  }
}
