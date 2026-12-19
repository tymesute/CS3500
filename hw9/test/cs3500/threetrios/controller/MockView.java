package cs3500.threetrios.controller;

import cs3500.threetrios.model.Color;
import cs3500.threetrios.view.ThreeTriosGraphicView;

/**
 * Mock view for test with controller.
 */
public class MockView extends ThreeTriosGraphicView {
  private final StringBuilder log;

  /**
   * Constructor for mock view.
   * @param model model of game.
   */
  public MockView(MockModel model) {
    super(model);
    this.log = new StringBuilder();
  }

  /**
   * Highlight card method mocked from graphic view.
   * @param playerColor red or blue.
   * @param cardIndex the index of the card clicked.
   */
  public void highlightCard(Color playerColor, int cardIndex) {
    log.append("highlightCard called with: ").append(playerColor).append(", ")
            .append(cardIndex).append("\n");
  }


  @Override
  public void addFeatures(Features features) {
    log.append("addFeatures called\n");
  }

  @Override
  public void setTitle(String title) {
    log.append("setTitle called with: ").append(title).append("\n");
  }

  @Override
  public void refreshView() {
    log.append("refreshView called\n");
  }

  public String getLog() {
    return log.toString();
  }
}
