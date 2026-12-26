package strategy.impl;

import strategy.RouteStrategy;

public class BicycleStrategy implements RouteStrategy {

    @Override
    public void buildRoute(String source, String destination) {
        System.out.println("Bicycle route from " + source + " to " + destination + ": using cycle lanes and avoiding highways");
    }
}
