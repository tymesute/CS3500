package cs3500.threetrios.view;

import javax.swing.JPanel;
import javax.swing.BorderFactory;
import java.awt.GridLayout;
import java.awt.Dimension;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.function.Consumer;

import cs3500.threetrios.model.Card;

/**
 * Panel for the left and right section of the frame which contains the player's hands.
 */
public class PlayerHandPanel extends JPanel {
  private List<Card> hand;
  private int selectedCardIndex = -1;
  private Consumer<Integer> cardClickListener;

  /**
   * Constructor for the player hand's panels.
   * @param hand player's hand.
   * @param playerColor color of the player.
   */
  public PlayerHandPanel(List<Card> hand, cs3500.threetrios.model.Color playerColor) {
    if (hand == null) {
      throw new IllegalArgumentException("Hand cannot be null.");
    }
    this.hand = hand;

    // Configure panel
    this.setPreferredSize(new Dimension(150, 500));
    this.setLayout(new GridLayout(0, 1, 0, 0));
    this.setBackground(playerColor == cs3500.threetrios.model.Color.RED ? Color.PINK : Color.CYAN);

    createCardPanels();
  }

  private void createCardPanels() {
    this.removeAll();
    for (int i = 0; i < hand.size(); i++) {
      Card card = hand.get(i);
      CardPanel cardPanel = new CardPanel(card);

      final int cardIndex = i;
      cardPanel.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
          if (selectedCardIndex == cardIndex) {
            deselectCard();
          } else {
            selectedCardIndex = cardIndex;
          }
          updateCardHighlights();
          if (cardClickListener != null) {
            cardClickListener.accept(selectedCardIndex);
          }
        }
      });

      this.add(cardPanel);
    }
    this.revalidate();
    this.repaint();
  }

  private void updateCardHighlights() {
    for (int i = 0; i < this.getComponentCount(); i++) {
      JPanel cardPanel = (JPanel) this.getComponent(i);
      if (i == selectedCardIndex) {
        cardPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 4));
      } else {
        cardPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
      }
    }
  }

  /**
   * Sets the callback listener for card clicks.
   * @param listener the callback to handle card clicks
   */
  public void addCardClickListener(Consumer<Integer> listener) {
    this.cardClickListener = listener;
  }

  /**
   * Highlights the specified card.
   * @param cardIndex the index of the card to highlight
   */
  public void highlightCard(int cardIndex) {
    selectedCardIndex = cardIndex;
    updateCardHighlights();
  }

  /**
   * Deselects any currently selected card. The console prints -1 to show that
   * a card has been deselected.
   */
  public void deselectCard() {
    selectedCardIndex = -1;
    updateCardHighlights();
  }

  /**
   * If a card has been played, the panel must re-render to upate the cards.
   * @param updatedHand the new hand which should be rendered.
   */
  public void refreshHand(List<Card> updatedHand) {
    this.hand = updatedHand;
    createCardPanels();
  }

}
