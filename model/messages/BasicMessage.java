package model.messages;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

public class BasicMessage implements Message {
    private final LocalDate date;
    private final String stateName;

    public BasicMessage(LocalDate date, String stateName) {
        this.date = date;
        this.stateName = stateName;
    }

    @Override
    public String build() {
        String day = date.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        return "Day: " + day + "\nDate: " + date + "\nState: " + stateName;
    }
}
