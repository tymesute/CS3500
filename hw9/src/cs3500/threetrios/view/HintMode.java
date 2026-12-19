package cs3500.threetrios.view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Graphics2D;
import java.awt.Font;

import cs3500.threetrios.controller.Features;
import cs3500.threetrios.model.Color;
import cs3500.threetrios.model.ReadonlyThreeTriosModel;
import cs3500.threetrios.model.TileType;

/**
 * Hint mode for Three Trios that shows the number of cards a given card would flip if placed
 * on each tile.
 **/
public class HintMode implements ThreeTriosView {
  private boolean hintsOn;
  private final ThreeTriosGraphicView view;
  private final ReadonlyThreeTriosModel model;
  private final HintOverlayPanel hintOverlay;
  private Color lastHighlightedColor = null;
  private int lastHighlightedCardIndex = -1;

  /**
   * Wrapper for Three Trios view that can display hints.
   * @param view view to wrap around
   * @param model model of the game to be used
   */
  public HintMode(ThreeTriosGraphicView view, ReadonlyThreeTriosModel model) {
    this.model = model;
    this.view = view;
    this.hintsOn = false;

    hintOverlay = new HintOverlayPanel(model);

    // Toggle hints on 'h' press
    view.addKeyListener(new KeyAdapter() {
      @Override
      public void keyPressed(KeyEvent e) {
        if (e.getKeyChar() == 'h') {
          hintsOn = !hintsOn;
          if (!hintsOn) {
            // Clear hints if turned off
            hintOverlay.clearHints();
            hintOverlay.repaint();
          } else {
            // If turned on and we have a highlighted card, recalculate hints
            if (lastHighlightedColor != null && lastHighlightedCardIndex != -1) {
              recalculateHints();
            }
            hintOverlay.repaint();
          }
        }
      }
    });
    // Set the glass pane to show hints
    view.setGlassPane(hintOverlay);
    hintOverlay.setVisible(true);
  }

  @Override
  public void addFeatures(Features features) {
    view.addFeatures(features);
  }

  @Override
  public void highlightCard(Color playerColor, int cardIndex) {
    lastHighlightedColor = playerColor;
    lastHighlightedCardIndex = cardIndex;

    hintOverlay.clearHints();

    if (hintsOn) {
      recalculateHints();
    }

    view.highlightCard(playerColor, cardIndex);

    // Repaint to reflect new hints (if any)
    hintOverlay.repaint();
  }

  @Override
  public void refreshView() {
    view.refreshView();

    // If hints are on and we have a highlighted card, recompute hints
    if (hintsOn && lastHighlightedColor != null && lastHighlightedCardIndex != -1) {
      hintOverlay.clearHints();
      recalculateHints();
      hintOverlay.repaint();
    }
  }

  @Override
  public void setTitle(String yourTurn) {
    view.setTitle(yourTurn);
  }

  /**
   * Recalculates the hints for the currently highlighted card.
   */
  private void recalculateHints() {
    Component centerComp = ((BorderLayout) view.getContentPane().getLayout())
            .getLayoutComponent(BorderLayout.CENTER);
    if (centerComp instanceof GridPanel) {
      GridPanel gridPanel = (GridPanel) centerComp;

      int rows = model.getRows();
      int cols = model.getColumns();

      for (int row = 0; row < rows; row++) {
        for (int col = 0; col < cols; col++) {
          if (model.canPlayToGrid(row, col)
                  && model.getGrid()[row][col].getCardOnTile() == null
                  && model.getGrid()[row][col].getTileType() == TileType.CELL) {

            int flippable;
            if (lastHighlightedColor.equals(Color.RED)) {
              flippable = model.flippableCardsNum(
                      model.getPlayer1().getCardFromHand(lastHighlightedCardIndex),
                      row, col);
            } else {
              flippable = model.flippableCardsNum(
                      model.getPlayer2().getCardFromHand(lastHighlightedCardIndex),
                      row, col);
            }
            hintOverlay.setHint(row, col, flippable, gridPanel);
          }
        }
      }
    }
  }

  /**
   * Inner class for drawing hints on a glass pane overlay.
   */
  private static class HintOverlayPanel extends JPanel {
    private final ReadonlyThreeTriosModel model;
    private final Map<String, Integer> hints = new HashMap<>();
    private GridPanel cachedGridPanel;

    HintOverlayPanel(ReadonlyThreeTriosModel model) {
      this.model = model;
      setOpaque(false);
    }

    void setHint(int row, int col, int flippable, GridPanel gridPanel) {
      hints.put(row + "," + col, flippable);
      this.cachedGridPanel = gridPanel;
    }

    void clearHints() {
      hints.clear();
      cachedGridPanel = null; // Could keep it if we want, but clearing is safer
    }

    @Override
    protected void paintComponent(Graphics g) {
      super.paintComponent(g);

      if (cachedGridPanel == null) {
        return;
      }

      Graphics2D g2d = (Graphics2D) g;
      g2d.setFont(new Font("Arial", Font.BOLD, 14));
      g2d.setColor(java.awt.Color.BLACK);

      int rows = model.getRows();
      int cols = model.getColumns();

      for (int row = 0; row < rows; row++) {
        for (int col = 0; col < cols; col++) {
          String key = row + "," + col;
          if (hints.containsKey(key)) {
            int flippable = hints.get(key);

            // Get cell panel from the grid
            int index = row * cols + col;
            if (index < cachedGridPanel.getComponentCount()) {
              Component cell = cachedGridPanel.getComponent(index);
              // Convert cell coords to overlay coords
              java.awt.Point cellOnOverlay = SwingUtilities.convertPoint(cell.getParent(),
                      cell.getLocation(), this);
              int x = cellOnOverlay.x + 5;
              int y = cellOnOverlay.y + cell.getHeight() - 5;

              g2d.drawString(String.valueOf(flippable), x, y);
            }
          }
        }
      }
    }
  }
}
