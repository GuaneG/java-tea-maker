package model.states;

import model.MachineState;
import model.TeaMakerModel;

public class TeaState implements MachineState {
    @Override public String name() { return "MAKING TEA"; }

    @Override public void onFilled(TeaMakerModel model, int cups) {
        model.setMessage("Busy: cannot fill while making tea.");
    }

    @Override public void onStart(TeaMakerModel model) {
        model.setMessage("Busy: already making tea.");
    }

    @Override public void onBoilWater(TeaMakerModel model) {
        model.setMessage("Busy: cannot boil water now.");
    }

    @Override public void onReset(TeaMakerModel model) {
        model.setMessage("Wait until DONE, then RESET.");
    }
}
