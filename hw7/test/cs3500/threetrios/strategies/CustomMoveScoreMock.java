package cs3500.threetrios.strategies;

import java.util.HashMap;
import java.util.Map;

import cs3500.threetrios.model.Card;
import cs3500.threetrios.model.ThreeTriosGameModel;

/**
 * Mock model to set custom scores to moves in order to test whether a strategy is choosing
 * the move with the highest score.
 */
public class CustomMoveScoreMock extends ThreeTriosGameModel {
  private final Map<String, Integer> moveScores; // key = "row,col", value = score
  private final int rows;
  private final int cols;

  /**
   * Initializes a mock model with customizable move scores.
   * @param rows rows of board
   * @param cols columns of board
   */
  public CustomMoveScoreMock(int rows, int cols) {
    this.rows = rows;
    this.cols = cols;
    this.moveScores = new HashMap<>();
  }

  // Set custom score for a specific move (row, col)
  public void setMoveScore(int row, int col, int score) {
    moveScores.put(row + "," + col, score);
  }

  @Override
  public int flippableCardsNum(Card card, int row, int col) {
    return moveScores.get(row + "," + col);
  }

  // Check if a move is playable (valid position)
  @Override
  public boolean canPlayToGrid(int row, int col) {
    // Simulate that all positions are playable for simplicity (can be customized)
    return row >= 0 && row < rows && col >= 0 && col < cols;
  }

  @Override
  public int getRows() {
    return rows;
  }

  @Override
  public int getColumns() {
    return cols;
  }

  @Override
  public String toString() {
    return "MockThreeTriosGameModel{" +
            "moveScores=" + moveScores +
            ", rows=" + rows +
            ", cols=" + cols +
            '}';
  }
}
