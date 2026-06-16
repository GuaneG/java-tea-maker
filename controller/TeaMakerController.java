package controller;

import model.TeaMakerModel;
import view.TeaMakerView;

public class TeaMakerController {
    private final TeaMakerModel model;
    private final TeaMakerView view;

    public TeaMakerController(TeaMakerModel model, TeaMakerView view) {
        this.model = model;
        this.view = view;


        this.model.addObserver(view);

        // ui eventleri bağlama
        view.onFilled(() -> model.handleFilled(view.getFilledText()));
        view.onStart(() -> model.handleStart());
        view.onBoil(() -> model.handleBoilWater());
        view.onReset(() -> {
            model.handleReset();
            view.clearFilled();   // reset sonrası textfield temizle
        });
        view.onTotal(() -> model.handleTotalCups());

        model.notifyObservers();
    }
}
