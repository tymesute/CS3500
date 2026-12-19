package cs3500.threetrios.model;

import org.junit.Assert;
import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import cs3500.threetrios.controller.configurationreader.CardConfigReader;
import cs3500.threetrios.controller.configurationreader.ConfigurationReader;
import cs3500.threetrios.controller.configurationreader.GridConfigurationReader;

/**
 * Test class for Three Trios configuration file readers.
 */
public class TestConfigReader {

  @Test(expected = IllegalArgumentException.class)
  public void testNullCardConfigReaderNullFile() {
    ConfigurationReader reader = new CardConfigReader(null);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testNullGridConfigReaderNullFile() {
    ConfigurationReader reader = new GridConfigurationReader(null);
  }

  @Test(expected = IOException.class)
  public void testInvalidCardConfigPath() throws IOException {
    ConfigurationReader reader = new CardConfigReader(new File("gibberish path"));
    reader.readConfig();
  }

  @Test(expected = IOException.class)
  public void testInvalidGridConfigPath() throws IOException {
    ConfigurationReader reader = new GridConfigurationReader(new File("gibberish path"));
    reader.readConfig();
  }

  @Test(expected = IOException.class)
  public void testInvalidCardConfigFormat() throws IOException {
    ConfigurationReader reader = new CardConfigReader(new File(
            "configs" + File.separator + "noholesconfig"));
    reader.readConfig();
  }

  @Test(expected = IOException.class)
  public void testInvalidGridConfigFormat() throws IOException {
    ConfigurationReader reader = new GridConfigurationReader(new File(
            "configs" + File.separator + "10cardconfig"));
    reader.readConfig();
  }

  @Test
  public void testValidCardConfig() throws IOException {
    ConfigurationReader reader = new CardConfigReader(new File(
            "configs" + File.separator + "10cardconfig"));
    Assert.assertEquals(reader.readConfig(),
            List.of(new Card("CARD_1", Color.BLUE, 10, 9, 8, 7),
                    new Card("CARD_2", Color.BLUE, 1, 5, 3, 8),
                    new Card("CARD_3", Color.BLUE, 9, 6, 10, 2),
                    new Card("CARD_4", Color.BLUE, 4, 2, 5, 1),
                    new Card("CARD_5", Color.BLUE, 3, 9, 2, 6),
                    new Card("CARD_6", Color.BLUE, 1, 3, 7, 4),
                    new Card("CARD_7", Color.BLUE, 7, 8, 4, 3),
                    new Card("CARD_8", Color.BLUE, 3, 10, 9, 1),
                    new Card("CARD_9", Color.BLUE, 2, 8, 5, 10),
                    new Card("CARD_10", Color.BLUE, 1, 3, 4, 9)));
  }

  @Test
  public void testValidGridConfig() throws IOException {
    ConfigurationReader reader = new GridConfigurationReader(new File(
            "configs" + File.separator + "noholesconfig"));
    Assert.assertEquals(reader.readConfig(),
            Arrays.asList(
                    Arrays.asList(
                            new Tile(null, TileType.CELL),
                            new Tile(null, TileType.CELL),
                            new Tile(null, TileType.CELL)),
                    Arrays.asList(
                            new Tile(null, TileType.CELL),
                            new Tile(null, TileType.CELL),
                            new Tile(null, TileType.CELL)),
                    Arrays.asList(
                            new Tile(null, TileType.CELL),
                            new Tile(null, TileType.CELL),
                            new Tile(null, TileType.CELL))));
  }
}
