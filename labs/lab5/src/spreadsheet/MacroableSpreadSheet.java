package spreadsheet;

/**
 * Interface for spreadsheet that can run macro functions.
 */
public interface MacroableSpreadSheet extends SpreadSheet {
  void executeMacro(Macro macro);
}
