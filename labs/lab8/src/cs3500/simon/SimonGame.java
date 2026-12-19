package cs3500.simon;

import cs3500.simon.controller.Controller;
import cs3500.simon.model.Simon;
import cs3500.simon.model.SimonSays;
import cs3500.simon.view.SimonView;
import cs3500.simon.view.SimpleSimonView;

/**
 * Main class to interact with all MVC components of Simon Game.
 */
public class SimonGame {

  /**
   * Main method to call.
   * @param args arguments that can be set.
   */
  public static void main(String[] args) {
    Simon model = new SimonSays.Builder().build(); // Feel free to customize this as desired
    SimonView view = new SimpleSimonView(model);
    Controller controller = new Controller(model, view);
    controller.goGame();
  }
}
