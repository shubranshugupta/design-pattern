package strategy.impl;

import strategy.RouteStrategy;

public class CarStrategy implements RouteStrategy {

    @Override
    public void buildRoute(String source, String destination) {
        System.out.println("Car route from " + source + " to " + destination + ": fastest way using highways");
    }
}
