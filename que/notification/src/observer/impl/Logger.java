package observer.impl;

import observer.Observer;

public class Logger implements Observer {
    private static volatile Logger instance;
    
    private Logger() {}
    
    public static Logger getInstance() {
        if (instance == null) {
            synchronized (Logger.class) {
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    @Override
    public void update(String message) {
        System.out.println("Logger: " + message);
    }
    
}
