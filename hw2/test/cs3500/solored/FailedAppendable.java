package cs3500.solored;

import java.io.IOException;

/**
 * A mock to simulate a failure in writing to an Appendable.
 */
public class FailedAppendable implements Appendable {
  @Override
  public Appendable append(CharSequence csq) throws IOException {
    throw new IOException("Failed output");
  }

  @Override
  public Appendable append(CharSequence csq, int start, int end) throws IOException {
    throw new IOException("Failed output");
  }

  @Override
  public Appendable append(char c) throws IOException {
    throw new IOException("Failed output");
  }
}
