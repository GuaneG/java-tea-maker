package model;

import model.db.CupLogRepository;
import model.messages.BasicMessage;
import model.messages.HealthWarningDecorator;
import model.messages.Message;
import model.observer.ModelObserver;
import model.states.*;
import model.strategies.BoilWaterStrategy;
import model.strategies.BrewStrategy;
import model.strategies.MakeTeaStrategy;

import javax.swing.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TeaMakerModel {

    private final int dailyThreshold = 10;


    private MachineState state = new EmptyState();


    private BrewStrategy currentStrategy = null;


    private int filledCups = 0;
    private String lastAction = ""; // "TEA"/"BOIL"
    private final LocalDate today = LocalDate.now();
    private int monthlyTotal;

    private Timer timer;

    private final CupLogRepository repo = new CupLogRepository();

    private final List<ModelObserver> observers = new ArrayList<>();

    public void addObserver(ModelObserver o) { observers.add(o); }

    public void notifyObservers() {
        for (ModelObserver o : observers) o.onModelChanged(this);
    }


    public void handleFilled(String cupsText) {
        int cups;
        try {
            cups = Integer.parseInt(cupsText.trim());
        } catch (Exception e) {
            setMessage("Invalid cups value. Please enter a number.");
            notifyObservers();
            return;
        }
        state.onFilled(this, cups);
        notifyObservers();
    }

    public void handleStart() {
        state.onStart(this);
        notifyObservers();
    }

    public void handleBoilWater() {
        state.onBoilWater(this);
        notifyObservers();
    }

    public void handleReset() {
        state.onReset(this);
        notifyObservers();
    }

    public void handleTotalCups() {
        monthlyTotal = repo.getTotalCupsForMonth(
                LocalDate.now().getYear(),
                LocalDate.now().getMonthValue()
        );

        setMessage("Total cups in current month: " + monthlyTotal);
        notifyObservers();
    }

    public int getMonthlyTotal() {
        return monthlyTotal;
    }

    public String getDay() {
        return LocalDate.now()
                .getDayOfWeek()
                .toString();
    }

    public String getDate() {
        return LocalDate.now().toString();
    }


    // state pattern
    public void transitionTo(MachineState newState) {
        this.state = newState;
    }

    public void setFilledCups(int cups) { this.filledCups = cups; }
    public int getFilledCups() { return filledCups; }

    public void setStrategy(BrewStrategy s) { this.currentStrategy = s; }
    public BrewStrategy getStrategy() { return currentStrategy; }

    public void startTimerForCurrentStrategy() {
        if (currentStrategy == null) return;

        stopTimerIfAny();

        int ms = currentStrategy.durationMs();
        timer = new Timer(ms, e -> {

            transitionTo(new DoneState());
            repo.insertCupLog(LocalDate.now(), filledCups, currentStrategy.actionName());
            buildAndSetDecoratedMessage();
            notifyObservers();
            stopTimerIfAny();
        });
        timer.setRepeats(false);
        timer.start();
    }

    private void stopTimerIfAny() {
        if (timer != null) {
            timer.stop();
            timer = null;
        }
    }

    public void setLastAction(String action) { this.lastAction = action; }
    public String getLastAction() { return lastAction; }

    // decarator
    private String message = "";

    public void buildAndSetDecoratedMessage() {
        int todayTotal = repo.getTotalCupsForDay(LocalDate.now());
        Message base = new BasicMessage(LocalDate.now(), state.name());
        Message decorated = new HealthWarningDecorator(base, todayTotal, dailyThreshold);
        this.message = decorated.build();
    }

    public void setMessage(String msg) { this.message = msg; }
    public String getMessage() { return message; }


    public String getStateName() { return state.name(); }

    public boolean isActionButtonsEnabled() {

        return !(state instanceof TeaState) && !(state instanceof BoilingState);
    }

    public int getDailyThreshold() { return dailyThreshold; }

    // strategy patter
    public BrewStrategy makeTeaStrategy() { return new MakeTeaStrategy(); }
    public BrewStrategy boilWaterStrategy() { return new BoilWaterStrategy(); }
}
