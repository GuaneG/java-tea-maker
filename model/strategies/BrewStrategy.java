package model.strategies;

public interface BrewStrategy {
    String actionName();   // "TEA" or "BOIL"
    int durationMs();      // timer duration
}
