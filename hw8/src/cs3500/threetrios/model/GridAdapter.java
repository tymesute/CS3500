package cs3500.threetrios.model;

import cs3500.threetrios.provider.model.Cell;
import cs3500.threetrios.provider.model.CellPosition;
import cs3500.threetrios.provider.model.Grid;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * An object adapter that adapts the ThreeTriosGameModel class to the provider's
 * Grid interface.
 */
public class GridAdapter implements Grid {
  private final ThreeTriosGameModel adaptee;

  /**
   * Constructor for Grid adapter which takes in a ThreeTriosGameModel object.
   * @param adaptee ThreeTriosGameModel object.
   */
  public GridAdapter(ThreeTriosGameModel adaptee) {
    this.adaptee = adaptee;
  }

  @Override
  public int getRows() {
    return adaptee.getRows();
  }

  @Override
  public int getCols() {
    return adaptee.getColumns();
  }

  @Override
  public Cell getCell(CellPosition pos) {
    Tile tile = adaptee.getTile(pos.getRow(), pos.getCol());
    return new TileAdapter(tile); // TileAdapter adapts Tile to Cell
  }

  @Override
  public boolean isValidPos(CellPosition pos) {
    int row = pos.getRow();
    int col = pos.getCol();
    return row >= 0 && row < getRows() && col >= 0 && col < getCols();
  }

  @Override
  public List<CellPosition> getEmptyCells() {
    List<CellPosition> emptyCells = new ArrayList<>();
    for (int row = 0; row < getRows(); row++) {
      for (int col = 0; col < getCols(); col++) {
        if (adaptee.getTile(row, col).getCardOnTile() == null) {
          emptyCells.add(new CellPosition(row, col));
        }
      }
    }
    return emptyCells;
  }

  @Override
  public int numCardCells() {
    int count = 0;
    for (int row = 0; row < getRows(); row++) {
      for (int col = 0; col < getCols(); col++) {
        if (adaptee.getTile(row, col).getTileType() == TileType.CELL) {
          count++;
        }
      }
    }
    return count;
  }

  @Override
  public Map<CellPosition, Cell> getCells() {
    Map<CellPosition, Cell> cells = new HashMap<>();
    for (int row = 0; row < getRows(); row++) {
      for (int col = 0; col < getCols(); col++) {
        CellPosition pos = new CellPosition(row, col);
        cells.put(pos, getCell(pos));
      }
    }
    return cells;
  }
}
