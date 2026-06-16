package model.observer;

import model.TeaMakerModel;

public interface ModelObserver {
    void onModelChanged(TeaMakerModel model);
}