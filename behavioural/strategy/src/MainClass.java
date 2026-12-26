import navigation.Navigator;
import strategy.impl.BicycleStrategy;
import strategy.impl.CarStrategy;
import strategy.impl.WalkingStrategy;

public class MainClass {
    public static void main(String[] args) throws Exception {
        Navigator navigator = new Navigator(new CarStrategy());
        navigator.navigate("Home", "Office");

        navigator.setStrategy(new BicycleStrategy());
        navigator.navigate("Home", "Park");

        navigator.setStrategy(new WalkingStrategy());
        navigator.navigate("Home", "Market");
    }
}
