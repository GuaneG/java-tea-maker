package model.states;

import model.MachineState;
import model.TeaMakerModel;

public class BoilingState implements MachineState {
    @Override public String name() { return "BOILING WATER"; }

    @Override public void onFilled(TeaMakerModel model, int cups) {
        model.setMessage("Busy: cannot fill while boiling water.");
    }

    @Override public void onStart(TeaMakerModel model) {
        model.setMessage("Busy: cannot start tea now.");
    }

    @Override public void onBoilWater(TeaMakerModel model) {
        model.setMessage("Busy: already boiling water.");
    }

    @Override public void onReset(TeaMakerModel model) {
        model.setMessage("Wait until DONE, then RESET.");
    }
}
