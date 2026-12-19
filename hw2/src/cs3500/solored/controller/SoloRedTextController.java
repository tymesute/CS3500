package cs3500.solored.controller;

import java.io.IOException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

import cs3500.solored.model.hw02.Card;
import cs3500.solored.model.hw02.RedGameModel;
import cs3500.solored.view.hw02.RedGameView;
import cs3500.solored.view.hw02.SoloRedGameTextView;

/**
 * The text controller implementation of the Red Game controller which
 * interact with inputs from the player, the model, and outputs the result of the game.
 */
public class SoloRedTextController implements RedGameController {
  private Readable rd;
  private Appendable ap;
  private boolean gameQuit = false;

  /**
   * The constructor for the Text controller implementation.
   * @param rd a Readable input from the player.
   * @param ap an Appendable output of the game.
   * @throws IllegalArgumentException when either input or output is null.
   */
  public SoloRedTextController(Readable rd, Appendable ap) throws IllegalArgumentException {
    if ((rd == null ) != (ap == null)) {
      throw new IllegalArgumentException("Either input or output is null");
    }

    this.rd = rd;
    this.ap = ap;
  }

  @Override
  public <C extends Card> void playGame(RedGameModel<C> model, List<C> deck, boolean shuffle,
                                        int numPalettes, int handSize) {
    if (model == null) {
      throw new IllegalArgumentException("Model is null");
    }

    try {
      try {
        model.startGame(deck, shuffle, numPalettes, handSize);
      } catch (IllegalStateException e) {
        throw new IllegalArgumentException("Game already started or is over", e);
      }

      RedGameView currentView = new SoloRedGameTextView(model, ap);
      currentView.render();
      ap.append("\n");
      ap.append("Number of cards in deck: " + model.numOfCardsInDeck() + "\n");

      Scanner scanner = new Scanner(rd);
      while (scanner.hasNext() && !model.isGameOver() && !gameQuit) {
        String command = scanner.next();

        if (command.isEmpty()) {
          throw new IllegalStateException("Command is empty");
        }
        
        commandMenu(model, command, currentView, scanner);

        if (model.isGameOver() && !gameQuit) {
          if (model.isGameWon()) {
            ap.append("Game won.\n");
          } else {
            ap.append("Game lost.\n");
          }
          currentView.render();
          ap.append("\n");
          ap.append("Number of cards in deck: " + model.numOfCardsInDeck() + "\n");
          break;
        }
      }
    } catch (IOException e) {
      throw new IllegalStateException("Cannot read input or transmit game state", e);
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Game cannot be started", e);
    } catch (NoSuchElementException e) {
      throw new IllegalStateException("Failed to read input", e);
    }
  }







  private <C extends Card> void commandMenu(RedGameModel<C> model,
                                            String command, RedGameView currentView,
                                            Scanner scanner) throws IOException {
    switch (command) {
      case "q":
      case "Q":
        quitGame(model, currentView);
        break;
      case "palette":
        paletteCommand(model, scanner, currentView);
        break;

      case "canvas":
        canvasCommand(model, scanner, currentView);
        break;

      default:
        ap.append("Invalid command. Try again. " + command + "\n");
        currentView.render();
        ap.append("\n");
        ap.append("Number of cards in deck: " + model.numOfCardsInDeck() + "\n");
        break;
    }
  }


  private <C extends Card> void paletteCommand(RedGameModel<C> model, Scanner scanner,
                                               RedGameView view) throws IOException {
    String paletteIndex = readNextValidInput(scanner, false);
    if (paletteIndex.equalsIgnoreCase("q")) {
      quitGame(model, view);
      return;
    }

    String cardIndex = readNextValidInput(scanner, false);
    if (cardIndex.equalsIgnoreCase("q")) {
      quitGame(model, view);
      return;
    }

    if (!paletteIndex.equals("q") && !cardIndex.equals("q")) {
      try {
        model.playToPalette(Integer.parseInt(paletteIndex) - 1, Integer.parseInt(cardIndex) - 1);

        if (!model.isGameOver()) {
          model.drawForHand();
        }

        view.render();
        ap.append("\n");
        ap.append("Number of cards in deck: " + model.numOfCardsInDeck() + "\n");

      } catch (IllegalArgumentException | IllegalStateException e) {
        ap.append("Invalid move. Try again. " + e.getMessage() + "\n");
        view.render();
        ap.append("\n");
        ap.append("Number of cards in deck: " + model.numOfCardsInDeck() + "\n");
      }
    } else {
      quitGame(model, view);
    }
  }

  private <C extends Card> void canvasCommand(RedGameModel<C> model, Scanner scanner,
                                              RedGameView view) throws IOException {
    String cardIndex = readNextValidInput(scanner, true);
    if (cardIndex.equalsIgnoreCase("q")) {
      quitGame(model, view);
      return;
    }

    if (!cardIndex.equals("q")) {
      try {
        model.playToCanvas(Integer.parseInt(cardIndex) - 1);
        view.render();
        ap.append("\n");
        ap.append("Number of cards in deck: " + model.numOfCardsInDeck() + "\n");

      } catch (IllegalArgumentException | IllegalStateException | IndexOutOfBoundsException e) {
        ap.append("Invalid move. Try again. " + e.getMessage() + "\n");
        view.render();
        ap.append("\n");
        ap.append("Number of cards in deck: " + model.numOfCardsInDeck() + "\n");
      }
    } else {
      quitGame(model, view);
    }
  }

  private String readNextValidInput(Scanner scanner, boolean returnImmediately) throws IOException {
    while (true) {
      String input = scanner.next();

      if (input.equalsIgnoreCase("q")) {
        return "q";
      }
      try {
        if (Integer.parseInt(input) >= 0) { // integer and positive, check validity later
          return input;
        }
      } catch (NumberFormatException ignored) { //not integer, keeps looping
      }

    }
  }

  private <C extends Card> void quitGame(RedGameModel<C> model, RedGameView view)
          throws IOException {
    ap.append("Game quit!\n");
    ap.append("State of game when quit:\n");
    view.render();
    ap.append("\n");
    ap.append("Number of cards in deck: " + model.numOfCardsInDeck() + "\n");
    gameQuit = true;
  }
}


