import org.junit.Assert;
import org.junit.Test;

import java.io.StringReader;

import spreadsheet.SparseSpreadSheet;
import spreadsheet.SpreadSheetController;
import spreadsheet.SpreadSheet;


/**
 * Test SpreadSheetController class.
 */
public class TestSpreadSheetController {
  @Test
  public void testWelcomeMessage() {
    SpreadSheet spreadSheet = new SparseSpreadSheet();
    Readable in = new StringReader("menu");
    Appendable out = new StringBuilder();

    SpreadSheetController spreadSheetController = new SpreadSheetController(spreadSheet, in, out);
    spreadSheetController.control();

    Assert.assertEquals("Welcome to the spreadsheet program!\n"
            + "Supported user instructions are: \n"
            + "assign-value row-num col-num value (set a cell to a value)\n"
            + "print-value row-num col-num (print the value at a given cell)\n"
            + "menu (Print supported instruction list)\n"
            + "q or quit (quit the program) \n"
            + "Type instruction: Welcome to the spreadsheet program!\n"
            + "Supported user instructions are: \n"
            + "assign-value row-num col-num value (set a cell to a value)\n"
            + "print-value row-num col-num (print the value at a given cell)\n"
            + "menu (Print supported instruction list)\n"
            + "q or quit (quit the program) \n"
            + "Thank you for using this program!", out.toString());

  }

  @Test
  public void testFarwellMessage() {
    SpreadSheet spreadSheet = new SparseSpreadSheet();
    Readable in = new StringReader("q");
    Appendable out = new StringBuilder();

    SpreadSheetController spreadSheetController = new SpreadSheetController(spreadSheet, in, out);
    spreadSheetController.control();

    Assert.assertEquals("Welcome to the spreadsheet program!\n"
            + "Supported user instructions are: \n"
            + "assign-value row-num col-num value (set a cell to a value)\n"
            + "print-value row-num col-num (print the value at a given cell)\n"
            + "menu (Print supported instruction list)\n"
            + "q or quit (quit the program) \n"
            + "Type instruction: Thank you for using this program!", out.toString());
  }
}
