package strategy.impl;

import strategy.RouteStrategy;

public class WalkingStrategy implements RouteStrategy {

    @Override
    public void buildRoute(String source, String destination) {
        System.out.println("Walking route from " + source + " to " + destination + ": shortest way using footpaths");
    }
}
