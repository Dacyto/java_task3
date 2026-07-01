package patterns.decorator;

public class SimplePizza implements  Pizza {

    @Override
    public String getDescription() {
        return "Пицца";
    }

    @Override
    public double getCost() {
        return 100.0;
    }
}
