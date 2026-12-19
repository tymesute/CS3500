package cs3500.threetrios.strategies;

import java.util.Objects;

/**
 * Represents a move in Three Trios to be returned by a strategy, with the coordinates of the move,
 * the index of the card to be played in the player's hand, and the score of the move, which
 * is dependent on the strategy that is being used.
 */
public class Move implements Comparable<Move> {
  private final int row;
  private final int col;
  private final int cardIndex;
  private final int score;  // either total attack value or flip count, depending on strategy

  /**
   * Constructs a move to be played in Three Trios by a strategy.
   * @param row row to place the card
   * @param col column to place the card
   * @param cardIndex index of the card in the player's hand
   * @param score score of the move
   */
  public Move(int row, int col, int cardIndex, int score) {
    this.row = row;
    this.col = col;
    this.cardIndex = cardIndex;
    this.score = score;
  }

  @Override
  public int compareTo(Move other) {
    // Higher score is better; if scores are equal, prioritize by row, column, then card index
    if (this.score != other.score) {
      return Integer.compare(other.score, this.score);
    }
    if (this.row != other.row) {
      return Integer.compare(this.row, other.row);
    }
    if (this.col != other.col) {
      return Integer.compare(this.col, other.col);
    }
    return Integer.compare(this.cardIndex, other.cardIndex);
  }

  @Override
  public boolean equals(Object other) {
    if (!(other instanceof Move)) {
      return false;
    }
    Move that = (Move) other;
    return this.row == that.row
            && this.col == that.col
            && this.cardIndex == that.cardIndex
            && this.score == that.score;
  }

  @Override
  public int hashCode() {
    return Objects.hash(row, col, cardIndex, score);
  }

  @Override
  public String toString() {
    return ("row: " + row + " col: " + col + " idx: " + cardIndex + " score: " + score);
  }

  public int getRow() {
    return row;
  }

  public int getCol() {
    return col;
  }

  public int getCardIndex() {
    return cardIndex;
  }

}