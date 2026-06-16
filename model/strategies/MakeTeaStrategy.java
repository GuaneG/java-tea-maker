package model.strategies;

public class MakeTeaStrategy implements BrewStrategy {
    @Override public String actionName() { return "TEA"; }
    @Override public int durationMs() { return 3500; } // demo için kısa
}
