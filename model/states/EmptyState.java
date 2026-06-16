package model.states;

import  model.MachineState;
import  model.TeaMakerModel;

public class EmptyState implements MachineState {
    @Override public String name() { return "EMPTY"; }

    @Override
    public void onFilled(TeaMakerModel model, int cups) {
        if (cups <= 0) {
            model.setMessage("Please enter a positive number of cups.");
            return;
        }
        model.setFilledCups(cups);
        model.transitionTo(new IdleState());
        model.buildAndSetDecoratedMessage();
    }

    @Override
    public void onStart(TeaMakerModel model) {
        model.setMessage("Warning: Machine is EMPTY. Please fill first.");
    }

    @Override
    public void onBoilWater(TeaMakerModel model) {
        model.setMessage("Warning: Machine is EMPTY. Please fill first.");
    }

    @Override
    public void onReset(TeaMakerModel model) {
        model.setFilledCups(0);
        model.setMessage("Already EMPTY.");
    }
}
