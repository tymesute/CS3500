package cs3500.threetrios.view;

import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.JPanel;


import cs3500.threetrios.model.Card;

/**
 * Represents a Card graphic with the player's color and the attack values.
 */
public class CardPanel extends JPanel {
  private Card card;

  /**
   * Constructor for the card visualization on the grid.
   * @param card the card to visualize.
   */
  public CardPanel(Card card) {
    if (card == null) {
      throw new IllegalArgumentException("Card cannot be null.");
    }

    this.card = card;

    this.setPreferredSize(new Dimension(100, 150));

    if (card.getCardColor().equals(cs3500.threetrios.model.Color.RED)) {
      this.setBackground(java.awt.Color.PINK);
    } else if (card.getCardColor().equals(cs3500.threetrios.model.Color.BLUE)) {
      this.setBackground(java.awt.Color.CYAN);
    } else {
      this.setBackground(java.awt.Color.LIGHT_GRAY); // Default for undefined colors
    }
  }

  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2d = (Graphics2D) g;

    // Draw card outline
    //g2d.setColor(java.awt.Color.BLACK);
    g2d.drawRect(0, 0, this.getWidth(), this.getHeight());

    g2d.setFont(new Font("Arial", Font.BOLD, 16));
    String north = formatValue(card.getAttackValue("NORTH"));
    String south = formatValue(card.getAttackValue("SOUTH"));
    String east = formatValue(card.getAttackValue("EAST"));
    String west = formatValue(card.getAttackValue("WEST"));

    g2d.drawString(north, getWidth() / 2 - 8, 25);
    g2d.drawString(west, 15, getHeight() / 2);
    g2d.drawString(east, getWidth() - 25, getHeight() / 2);
    g2d.drawString(south, getWidth() / 2 - 8, getHeight() - 25);
  }

  private String formatValue(int value) {
    return value == 10 ? "A" : String.valueOf(value);
  }

}
