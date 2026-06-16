package model;

public interface MachineState {
    String name();

    void onFilled(TeaMakerModel model, int cups);
    void onStart(TeaMakerModel model);
    void onBoilWater(TeaMakerModel model);
    void onReset(TeaMakerModel model);
}
