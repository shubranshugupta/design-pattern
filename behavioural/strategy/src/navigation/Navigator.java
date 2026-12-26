package navigation;

import strategy.RouteStrategy;

public class Navigator {
    private RouteStrategy strategy;

    public Navigator(RouteStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(RouteStrategy strategy) {
        this.strategy = strategy;
    }

    public void navigate(String source, String destination) {
        strategy.buildRoute(source, destination);
    }
}
