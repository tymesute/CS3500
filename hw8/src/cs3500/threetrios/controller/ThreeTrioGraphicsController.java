package cs3500.threetrios.controller;

import cs3500.threetrios.model.Card;
import cs3500.threetrios.model.Color;
import cs3500.threetrios.model.ModelListener;
import cs3500.threetrios.model.Player;
import cs3500.threetrios.model.ThreeTriosModel;
import cs3500.threetrios.strategies.Move;
import cs3500.threetrios.view.ThreeTriosGraphicView;
import javax.swing.JOptionPane;

/**
 * Controller class for ThreeTrioGraphics implementation which extends listeners
 * from the view and model.
 */
public class ThreeTrioGraphicsController implements Features, ModelListener {
  private final ThreeTriosModel model;
  private final Player player;
  private final ThreeTriosGraphicView view;
  private int currentCardIndex = -1;

  /**
   * Constructor for the graphic controller.
   * @param model model of the game.
   * @param player current player of the game.
   * @param view view of the game.
   */
  public ThreeTrioGraphicsController(ThreeTriosModel model, Player player,
                                     ThreeTriosGraphicView view) {
    if (model == null || player == null || view == null) {
      throw new IllegalArgumentException("Model, player, or view cannot be null.");
    }
    this.model = model;
    this.player = player;
    this.view = view;
    this.view.addFeatures(this);
    this.model.addModelListener(this);
    updateTurn();
  }

  @Override
  public void selectCard(Color playerColor, int cardIndex) {
    if (player.isHuman()) {
      if (!model.getCurrentPlayer().equals(player)) {
        JOptionPane.showMessageDialog(null, "It's not your turn!");
        throw new IllegalStateException("It's not your turn!");
      }

      if (!playerColor.equals(player.getPlayerColor())) {
        JOptionPane.showMessageDialog(null, "You cannot select " +
                "cards from your opponent's deck!");
        throw new IllegalArgumentException("You cannot select cards from your opponent's deck!");
      }

      try {
        Card card = player.getCardFromHand(cardIndex);
        currentCardIndex = cardIndex;
        view.highlightCard(playerColor, cardIndex);
      } catch (IllegalArgumentException e) {
        JOptionPane.showMessageDialog(null, "Invalid card selection: " +
                e.getMessage());
        throw new IllegalArgumentException("Invalid card selection: " + e.getMessage());
      }
    }
    else {
      JOptionPane.showMessageDialog(null, "Cannot play on " +
              "AI window.");
      throw new IllegalStateException("Cannot play on AI Window.");
    }
  }

  @Override
  public void tileClicked(int row, int col) {
    if (player.isHuman()) {
      if (!model.getCurrentPlayer().equals(player)) {
        JOptionPane.showMessageDialog(null, "It's not your turn!");
        throw new IllegalStateException("It's not your turn!");
      }

      if (currentCardIndex == -1) {
        JOptionPane.showMessageDialog(null, "You must select a card " +
                "before placing it.");
        throw new IllegalArgumentException("You cannot select cards from your opponent's deck!");
      }

      try {
        Card selectedCard = player.getCardFromHand(currentCardIndex);
        if (model.canPlayToGrid(row, col)) {
          model.playToGrid(selectedCard, row, col);
          player.removeFromHand(selectedCard);
          currentCardIndex = -1; // Reset after successful play
          view.refreshView();
          updateTurn();
        } else {
          JOptionPane.showMessageDialog(null, "Cannot play to " +
                  "the selected tile.");
          throw new IllegalStateException("Cannot play to the selected tile.");
        }
      } catch (IllegalArgumentException e) {
        JOptionPane.showMessageDialog(null, "Invalid move: " +
                e.getMessage());
        throw new IllegalArgumentException("Invalid move: " + e.getMessage());
      } catch (IllegalStateException e) {
        JOptionPane.showMessageDialog(null, "Game state error: " +
                e.getMessage());
        throw new IllegalStateException("Game state error: " + e.getMessage());
      }
    }
    else {
      JOptionPane.showMessageDialog(null, "Cannot play on " +
              "AI window.");
      throw new IllegalStateException("Cannot play on AI Window.");
    }
  }

  private void updateTurn() {
    if (model.isGameOver()) {
      displayWinner();
    } else if (model.getCurrentPlayer().equals(player)) {
      view.setTitle("Your Turn");
    } else {
      view.setTitle("Waiting for Opponent");
    }
    view.refreshView();
  }

  @Override
  public void displayWinner() {
    try {
      Player winner = model.getWinner();
      if (winner == null) {
        String message = "Game Over!\nThe game is tied.";
        JOptionPane.showMessageDialog(null, message, "Game Over",
                JOptionPane.INFORMATION_MESSAGE);
      } else {
        int winnerScore = model.playerScore(winner);
        String message = "Game Over!\nWinner: " + winner.getPlayerColor() + "\nScore: " +
                winnerScore;
        JOptionPane.showMessageDialog(null, message, "Game Over",
                JOptionPane.INFORMATION_MESSAGE);
      }
    } catch (IllegalStateException e) {
      JOptionPane.showMessageDialog(null, "Error determining winner: " +
              e.getMessage(), "Game Over", JOptionPane.ERROR_MESSAGE);
    }
  }

  @Override
  public void onModelStateChanged() {
    view.refreshView(); // Refresh view when model updates
    updateTurn();
    if (model.getCurrentPlayer().equals(player) && !player.isHuman()) {
      this.makeAIMove();
    }
  }

  @Override
  public void makeAIMove() {
    if (!model.getCurrentPlayer().isHuman() && !player.isHuman()) {
      Move move = player.getStrategy().chooseMove(this.model, player);
      int row = move.getRow();
      int col = move.getCol();

      if (this.model.canPlayToGrid(row, col)) {
        Card cardToBePlayed = player.getCardFromHand(move.getCardIndex());
        this.model.playToGrid(cardToBePlayed, row, col);
        player.removeFromHand(cardToBePlayed);
      }
    }
  }

}
