package cs3500.threetrios.controller.configurationreader;

import cs3500.threetrios.model.Card;
import cs3500.threetrios.model.Color;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Reads card configuration files for Three Trios game.
 */
public class CardConfigReader implements ConfigurationReader<List<Card>> {
  private final File file;

  /**
   * Function object to call on to read card configuration file.
   * @param file card config file to be read
   */
  public CardConfigReader(File file) {
    if (file == null) {
      throw new IllegalArgumentException("File cannot be null.");
    }
    this.file = file;
  }

  @Override
  public List<Card> readConfig() throws IOException {
    List<Card> cards = new ArrayList<>();

    try (Scanner scanner = new Scanner(file)) {
      while (scanner.hasNextLine()) {
        String line = scanner.nextLine().trim();
        if (line.isEmpty()) {
          continue;
        }

        String[] parts = line.split(" ");
        if (parts.length != 5) {
          throw new IOException("Invalid card format: " + line);
        }

        String name = parts[0];
        int north = parseAttackValue(parts[1]);
        int south = parseAttackValue(parts[2]);
        int east = parseAttackValue(parts[3]);
        int west = parseAttackValue(parts[4]);

        // Default color to BLUE, can adjust later
        cards.add(new Card(name, Color.BLUE, north, south, east, west));
      }
      return cards;
    } catch (FileNotFoundException e) {
      throw new IOException("Card configuration file not found", e);
    }
  }

  // converts strings 1-9 to ints, and converts "A" to int 1
  private int parseAttackValue(String value) throws IOException {
    int attackValue = 0;
    switch (value) {
      case "1":
        attackValue = 1;
        break;
      case "2":
        attackValue = 2;
        break;
      case "3":
        attackValue = 3;
        break;
      case "4":
        attackValue = 4;
        break;
      case "5":
        attackValue = 5;
        break;
      case "6":
        attackValue = 6;
        break;
      case "7":
        attackValue = 7;
        break;
      case "8":
        attackValue = 8;
        break;
      case "9":
        attackValue = 9;
        break;
      case "A":
        attackValue = 10;
        break;
      default:
        throw new IOException("Invalid attack value: " + value);
    }
    return attackValue;
  }
}
