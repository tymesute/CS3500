package cs3500.threetrios.model;

import cs3500.threetrios.provider.model.Card;
import cs3500.threetrios.provider.model.Cell;
import cs3500.threetrios.provider.model.Direction;

/**
 * An Object adapter class that adapts Tile to the Cell interface.
 */
public class TileAdapter implements Cell {
  private final Tile adaptee;

  /**
   * Constructor for TileAdapter which takes in a Tile object.
   * @param adaptee tile object.
   */
  public TileAdapter(Tile adaptee) {
    this.adaptee = adaptee;
  }

  @Override
  public boolean isCell() {
    return adaptee.getTileType() == TileType.CELL;
  }

  @Override
  public Card getCard() {
    return adaptee.getCardOnTile() != null ? new CardAdapter(adaptee.getCardOnTile()) : null;
  }

  @Override
  public void setCard(Card card) {
    if (!isCell()) {
      throw new IllegalStateException("Cannot place a card on a non-cell tile.");
    }
    adaptee.setCardOnTile(((CardAdapter) card).getAdaptee());
  }

  @Override
  public boolean hasCard() {
    return adaptee.getCardOnTile() != null;
  }

  @Override
  public Cell getNeighborAt(Direction dir) {
    throw new UnsupportedOperationException("Neighbor relations are not stored in Tile.");
  }

  @Override
  public void changeNeighbor(Direction dir, Cell that) {
    throw new UnsupportedOperationException("Neighbor relationships are not stored in Tile.");
  }
}
