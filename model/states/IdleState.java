package model.states;

import model.MachineState;
import model.TeaMakerModel;

public class IdleState implements MachineState {
    @Override public String name() { return "IDLE"; }

    @Override
    public void onFilled(TeaMakerModel model, int cups) {
        // idle da tekrar dolsun
        if (cups <= 0) {
            model.setMessage("Please enter a positive number of cups.");
            return;
        }
        model.setFilledCups(cups);
        model.buildAndSetDecoratedMessage();
    }

    @Override
    public void onStart(TeaMakerModel model) {
        model.setStrategy(model.makeTeaStrategy());
        model.setLastAction("TEA");
        model.transitionTo(new TeaState());
        model.buildAndSetDecoratedMessage();
        model.startTimerForCurrentStrategy();
    }

    @Override
    public void onBoilWater(TeaMakerModel model) {
        model.setStrategy(model.boilWaterStrategy());
        model.setLastAction("BOIL");
        model.transitionTo(new BoilingState());
        model.buildAndSetDecoratedMessage();
        model.startTimerForCurrentStrategy();
    }

    @Override
    public void onReset(TeaMakerModel model) {
        model.transitionTo(new EmptyState());
        model.setFilledCups(0);
        model.buildAndSetDecoratedMessage();
    }
}
