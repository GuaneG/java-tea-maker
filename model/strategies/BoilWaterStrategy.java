package model.strategies;

public class BoilWaterStrategy implements BrewStrategy {
    @Override public String actionName() { return "BOIL"; }
    @Override public int durationMs() { return 2500; } // demo için kısa
}
