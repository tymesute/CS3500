package cs3500.threetrios.controller.configurationreader;

import cs3500.threetrios.model.Tile;
import cs3500.threetrios.model.TileType;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

/**
 * Reads card configuration files for Three Trios game.
 */
public class GridConfigurationReader implements ConfigurationReader<Tile[][]> {
  private final File file;

  /**
   * Function object to call on to read grid configuration file.
   * @param file grid config file to be read
   */
  public GridConfigurationReader(File file) {
    if (file == null) {
      throw new IllegalArgumentException("File cannot be null.");
    }
    this.file = file;
  }

  @Override
  public Tile[][] readConfig() throws IOException {
    try (Scanner scanner = new Scanner(file)) {
      // Read dimensions
      if (!scanner.hasNextInt()) {
        throw new IOException("Invalid row count");
      }
      int rows = scanner.nextInt();

      if (!scanner.hasNextInt()) {
        throw new IOException("Invalid column count");
      }
      int columns = scanner.nextInt();

      Tile[][] grid = new Tile[rows][columns];

      // Read each row of the grid
      for (int row = 0; row < rows; row++) {
        if (!scanner.hasNext()) {
          throw new IOException("Unexpected end of grid data");
        }
        String line = scanner.next();

        if (line.length() != columns) {
          throw new IOException("Invalid column count in row " + row);
        }

        for (int col = 0; col < columns; col++) {
          char cell = line.charAt(col);
          TileType type;

          switch (cell) {
            case 'C':
              type = TileType.CELL;
              break;
            case 'X':
              type = TileType.HOLE;
              break;
            default:
              throw new IOException("Invalid cell type: " + cell);
          }
          grid[row][col] = new Tile(null, type);  // Initialize each tile with type and null card
        }
      }
      return grid;
    } catch (FileNotFoundException e) {
      throw new IOException("Grid configuration file not found", e);
    }
  }
}
