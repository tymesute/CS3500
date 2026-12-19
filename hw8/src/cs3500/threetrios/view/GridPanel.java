package cs3500.threetrios.view;

import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Graphics;
import java.awt.Font;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.function.BiConsumer;
import javax.swing.JPanel;
import javax.swing.BorderFactory;

import cs3500.threetrios.model.Tile;
import cs3500.threetrios.model.TileType;
import cs3500.threetrios.model.Card;
import cs3500.threetrios.model.Color;

/**
 * Represents the center grid panel visualization with cells and holes which players can
 * play their card to.
 */
public class GridPanel extends JPanel {
  private Tile[][] grid;
  private BiConsumer<Integer, Integer> cellClickListener;

  /**
   * Constructor to instantiate the grid panel.
   * @param grid the grid to visualize.
   */
  public GridPanel(Tile[][] grid) {
    if (grid == null) {
      throw new IllegalArgumentException("Grid configuration cannot be null.");
    }
    this.grid = grid;
    initializeGrid();
  }

  private void initializeGrid() {
    this.removeAll();
    int rows = grid.length;
    int cols = grid[0].length;

    this.setLayout(new GridLayout(rows, cols, 0, 0));

    for (int row = 0; row < rows; row++) {
      for (int col = 0; col < cols; col++) {
        Tile tile = grid[row][col];
        JPanel tilePanel = cardOnTile(tile);

        cardColor(tile, tilePanel);

        tilePanel.setBorder(BorderFactory.createLineBorder(java.awt.Color.BLACK, 1));
        final int gridRow = row;
        final int gridCol = col;
        tilePanel.addMouseListener(new MouseAdapter() {
          @Override
          public void mouseClicked(MouseEvent e) {
            if (cellClickListener != null) {
              cellClickListener.accept(gridRow, gridCol);
            }
          }
        });

        this.add(tilePanel);
      }
    }
    this.revalidate();
    this.repaint();
  }


  private JPanel cardOnTile(Tile tile) {
    // Draw attack values if a card is present
    return new JPanel() {
      @Override
      protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        Card card = tile.getCardOnTile();
        if (card != null) {
          // Draw attack values if a card is present
          g2d.setFont(new Font("Arial", Font.BOLD, 16));
          g2d.setColor(java.awt.Color.BLACK);
          String north = formatValue(card.getAttackValue("NORTH"));
          String south = formatValue(card.getAttackValue("SOUTH"));
          String east = formatValue(card.getAttackValue("EAST"));
          String west = formatValue(card.getAttackValue("WEST"));

          g2d.drawString(north,
                  getWidth() / 2 - g2d.getFontMetrics().stringWidth(north) / 2, 20);
          g2d.drawString(west, 10,
                  getHeight() / 2 + g2d.getFontMetrics().getAscent() / 2);
          g2d.drawString(east, getWidth() - 20 - g2d.getFontMetrics().stringWidth(east),
                  getHeight() / 2 + g2d.getFontMetrics().getAscent() / 2);
          g2d.drawString(south, getWidth() / 2 - g2d.getFontMetrics().stringWidth(south) / 2,
                  getHeight() - 10);
        }
      }
    };
  }

  private static void cardColor(Tile tile, JPanel tilePanel) {
    Card card = tile.getCardOnTile();
    if (card != null) {
      if (card.getCardColor() == Color.RED) {
        tilePanel.setBackground(java.awt.Color.PINK);
      } else if (card.getCardColor() == Color.BLUE) {
        tilePanel.setBackground(java.awt.Color.CYAN);
      }
    } else {
      if (tile.getTileType() == TileType.CELL) {
        tilePanel.setBackground(java.awt.Color.YELLOW);
      } else if (tile.getTileType() == TileType.HOLE) {
        tilePanel.setBackground(java.awt.Color.GRAY);
      }
    }
  }

  private String formatValue(int value) {
    return value == 10 ? "A" : String.valueOf(value);
  }

  /**
   * Sets a listener to handle cell click events.
   * @param listener the callback to handle cell clicks
   */
  public void addCellClickListener(BiConsumer<Integer, Integer> listener) {
    this.cellClickListener = listener;
  }

  /**
   * Refreshes the grid based on the updated tiles.
   * @param updatedGrid the new grid configuration
   */
  public void refreshGrid(Tile[][] updatedGrid) {
    this.grid = updatedGrid;
    initializeGrid();
  }
}

