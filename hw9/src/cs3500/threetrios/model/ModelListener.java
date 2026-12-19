package cs3500.threetrios.model;

/**
 * Listener interface for classes that listens to the changes in the model.
 */
public interface ModelListener {
  /**
   * Observer method which indicates when there is changes in the model.
   */
  void onModelStateChanged();
}
