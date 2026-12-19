package spreadsheet;

/**
 * Represents a new spreadsheet that can run macro in addition to the original functions.
 */
public class UpgradedSpreadSheet implements MacroableSpreadSheet {
  private final SpreadSheet sheet;


  /**
   * Constructs the upgraded spreadsheet.
   * @param sheet takes in a Spreadsheet.
   */
  public UpgradedSpreadSheet(SpreadSheet sheet) {
    this.sheet = sheet;
  }

  @Override
  public void executeMacro(Macro macro) {
    macro.execute(this);
  }

  @Override
  public double get(int row, int col) throws IllegalArgumentException {
    return sheet.get(row, col);
  }

  @Override
  public void set(int row, int col, double value) throws IllegalArgumentException {
    sheet.set(row, col, value);
  }

  @Override
  public boolean isEmpty(int row, int col) throws IllegalArgumentException {
    return sheet.isEmpty(row, col);
  }

  @Override
  public int getWidth() {
    return sheet.getWidth();
  }

  @Override
  public int getHeight() {
    return sheet.getHeight();
  }
}
