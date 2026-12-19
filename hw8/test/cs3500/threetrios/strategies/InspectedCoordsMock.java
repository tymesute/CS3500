package cs3500.threetrios.strategies;

import cs3500.threetrios.model.ThreeTriosGameModel;

/**
 * Mock model to inspect and record the coordinates that the strategies go over.
 */
public class InspectedCoordsMock extends ThreeTriosGameModel {
  private final Appendable inspectedCoordinatesLog;  // Log of inspected coordinates
  private final int rows;
  private final int cols;

  /**
   * Constructs a mock model that records the inspected coordinates.
   */
  public InspectedCoordsMock() {
    this.inspectedCoordinatesLog = new StringBuilder();
    this.rows = 3;  // 3 x 3 board by default
    this.cols = 3;
  }

  // Records inspected coordinates in the Appendable log
  @Override
  public boolean canPlayToGrid(int row, int col) {
    try {
      inspectedCoordinatesLog.append("Inspected (" + row + "," + col + ")\n");
    } catch (Exception e) {
      e.printStackTrace();  // handles potential I/O exception
    }
    return super.canPlayToGrid(row, col);
  }

  @Override
  public int getRows() {
    return this.rows;
  }

  @Override
  public int getColumns() {
    return this.cols;
  }

  @Override
  public String toString() {
    return inspectedCoordinatesLog.toString();
  }
}
