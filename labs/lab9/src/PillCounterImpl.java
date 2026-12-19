/**
 * Represents a Pill Counter which uses the decorator pattern.
 */
public class PillCounterImpl implements PillCounter {
  private final PillCounter delegate;

  /**
   * Constructor for decorator.
   * @param delegate delegate object.
   */
  public PillCounterImpl(PillCounter delegate) {
    this.delegate = delegate;
  }

  @Override
  public void addPill(int count) {
    delegate.addPill(count);
  }

  @Override
  public void removePill() {
    delegate.removePill();
  }

  @Override
  public void reset() {
    delegate.reset();
  }

  @Override
  public int getPillCount() {
    return delegate.getPillCount();
  }
}
