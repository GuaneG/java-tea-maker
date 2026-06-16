package model.states;

import model.MachineState;
import model.TeaMakerModel;

public class DoneState implements MachineState {
    @Override public String name() { return "DONE"; }

    @Override
    public void onFilled(TeaMakerModel model, int cups) {
        model.setMessage("DONE: press RESET to empty, then fill again.");
    }

    @Override
    public void onStart(TeaMakerModel model) {
        model.setMessage("DONE: press RESET first.");
    }

    @Override
    public void onBoilWater(TeaMakerModel model) {
        model.setMessage("DONE: press RESET first.");
    }

    @Override
    public void onReset(TeaMakerModel model) {
        model.transitionTo(new EmptyState());
        model.setFilledCups(0);
        model.buildAndSetDecoratedMessage();
    }
}
