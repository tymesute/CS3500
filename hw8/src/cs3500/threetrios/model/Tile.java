package cs3500.threetrios.model;

import java.util.Objects;

/**
 * Represents a tile on the grid of a Three Trios game.
 */
public class Tile {
  private Card cardOnTile;
  private final TileType tileType;

  /**
   * Instantiates a tile with a card on top and the type of tile that it is.
   * @param cardOnTile card that's on the tile
   * @param tileType type of tile
   */
  public Tile(Card cardOnTile, TileType tileType) {
    // chose to allow null card on tile when there is no card on tile.
    if (tileType == null) {
      throw new IllegalArgumentException("Tile type cannot be null");
    }
    this.cardOnTile = cardOnTile;
    this.tileType = tileType;
  }

  /**
   * Returns the type of this tile.
   * @return tile type
   */
  public TileType getTileType() {
    return tileType;
  }


  /**
   * Returns the card on this tile.
   * @return card on tile
   */
  public Card getCardOnTile() {
    return cardOnTile;
  }

  @Override
  public boolean equals(Object other) {
    if (!(other instanceof Tile)) {
      return false;
    }
    Tile that = (Tile) other;
    return this.cardOnTile == that.getCardOnTile()
            && this.tileType == that.getTileType();
  }

  @Override
  public int hashCode() {
    return Objects.hash(cardOnTile, tileType);
  }


  /**
   * Sets card on tile given a card.
   * @param cardOnTile card given.
   */
  public void setCardOnTile(Card cardOnTile) {
    if (this.tileType != TileType.CELL) {
      throw new IllegalStateException("Cannot place a card on a non-cell tile.");
    }
    this.cardOnTile = cardOnTile;
  }



}
