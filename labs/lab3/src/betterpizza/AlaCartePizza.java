package betterpizza;

import java.util.HashMap;

import pizza.Crust;
import pizza.Size;
import pizza.ToppingName;
import pizza.ToppingPortion;

/**
 * Represents an AlaCarte Pizza.
 */
public class AlaCartePizza extends PizzaBuilder implements ObservablePizza {
  protected Crust crust;
  protected Size size;
  protected HashMap<ToppingName, ToppingPortion> toppings;

  /**
   * Instantiaties an alacarte pizza object.
   * @param size size of pizza.
   * @param crust crust size of pizza.
   * @param toppings toppings size of pizza.w
   */
  protected AlaCartePizza(Size size, Crust crust, HashMap<ToppingName, ToppingPortion> toppings) {

    if (crust == null || size == null || toppings == null) {
      throw new IllegalArgumentException();
    }
    this.crust = crust;
    this.size = size;
    this.toppings = toppings;
  }


  /**
   * Builder class for alarcarte pizza.
   */
  public static class AlaCartePizzaBuilder {
    protected Crust crust;
    protected Size size;
    protected HashMap<ToppingName, ToppingPortion> toppings;


    public AlaCartePizzaBuilder crust(Crust crust) {
      this.crust = crust;
      return this;
    }

    public AlaCartePizzaBuilder size(Size size) {
      this.size = size;
      return this;
    }

    public AlaCartePizzaBuilder addTopping(ToppingName toppingName, ToppingPortion toppingPortion) {
      this.toppings.put(toppingName, toppingPortion);
      return this;
    }

    /**
     * build function for alarcarte pizza which calls the alacarte pizza constructor.
     * @return AlarCartePizza
     */
    public AlaCartePizza build() {
      if (this.size == null) {
        throw new IllegalStateException();
      }

      return new AlaCartePizza(this.size, this.crust, this.toppings);
    }

    public AlaCartePizzaBuilder returnBuilder() {
      return this;
    }

    


  }




  /**
   * Get the cost of this pizza.
   *
   * @return the cost of this pizza in MM.CC format
   */
  @Override
  public double cost() {
    return 0;
  }

  /**
   * Determines if the specified topping is on this pizza and if so, return its portion.
   *
   * @param name the name of the topping
   * @return the portion of this topping on this pizza, or null if the given topping is not
   *     on this pizza
   */
  @Override
  public ToppingPortion hasTopping(ToppingName name) {
    return null;
  }
}
