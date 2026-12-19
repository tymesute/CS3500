package cs3500.threetrios.view;

import java.awt.BorderLayout;

import javax.swing.JFrame;

import cs3500.threetrios.controller.Features;
import cs3500.threetrios.model.Color;
import cs3500.threetrios.model.ReadonlyThreeTriosModel;

/**
 * Represents the entire frame for the view which includes a center grid that players can
 * play their card to and two panels on the left and right for each of the player's hand.
 */
public class ThreeTriosGraphicView extends JFrame implements ThreeTriosView {
  private final ReadonlyThreeTriosModel model;
  private final PlayerHandPanel leftPanel;
  private final PlayerHandPanel rightPanel;
  private final GridPanel middlePanel;

  /**
   * The constructor for the playable view of the game.
   * @param model the model of the ThreeTrios game.
   */
  public ThreeTriosGraphicView(ReadonlyThreeTriosModel model) {
    super();
    if (model == null) {
      throw new IllegalArgumentException("Model cannot be null.");
    }
    this.model = model;

    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setLayout(new BorderLayout(-1, -1));
    this.setSize(1000, 800);

    if (model.getPlayer1() == null || model.getPlayer2() == null) {
      throw new IllegalArgumentException("Players in the model cannot be null.");
    }

    leftPanel = new PlayerHandPanel(model.getPlayer1().getHand(),
            model.getPlayer1().getPlayerColor());
    rightPanel = new PlayerHandPanel(model.getPlayer2().getHand(),
            model.getPlayer2().getPlayerColor());
    middlePanel = new GridPanel(model.getGrid());

    // Add panels to layout
    this.add(leftPanel, BorderLayout.WEST);
    this.add(rightPanel, BorderLayout.EAST);
    this.add(middlePanel, BorderLayout.CENTER);
    this.setVisible(true);

    // From Assignment 6. Overridden by Assignment 7
    //updateTitleCurrentPlayer();
  }

  @Override
  public void addFeatures(Features features) {
    // Pass Features to panels
    leftPanel.addCardClickListener((cardIndex) -> features.selectCard(Color.RED, cardIndex));
    rightPanel.addCardClickListener((cardIndex) -> features.selectCard(Color.BLUE, cardIndex));
    middlePanel.addCellClickListener(features::tileClicked);
  }

  @Override
  public void highlightCard(Color playerColor, int cardIndex) {
    if (playerColor == Color.RED) {
      leftPanel.highlightCard(cardIndex);
    } else if (playerColor == Color.BLUE) {
      rightPanel.highlightCard(cardIndex);
    }
  }

  @Override
  public void refreshView() {
    leftPanel.refreshHand(this.model.getPlayer1().getHand());
    rightPanel.refreshHand(this.model.getPlayer2().getHand());
    middlePanel.refreshGrid(model.getGrid());

    this.revalidate();
    this.repaint();
  }

  private void updateTitleCurrentPlayer() {
    String currentPlayer = model.getCurrentPlayer().getPlayerColor() == Color.RED
            ? "RED"
            : "BLUE";
    this.setTitle("Current Player: " + currentPlayer);
  }

}
