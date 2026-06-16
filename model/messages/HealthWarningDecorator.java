package model.messages;

public class HealthWarningDecorator implements Message {
    private final Message inner;
    private final int todayTotalCups;
    private final int threshold;

    public HealthWarningDecorator(Message inner, int todayTotalCups, int threshold) {
        this.inner = inner;
        this.todayTotalCups = todayTotalCups;
        this.threshold = threshold;
    }

    @Override
    public String build() {
        String base = inner.build();
        if (todayTotalCups > threshold) {
            return base + "\n\n⚠ Health Warning: The number of total cups today has reached to "
                    + todayTotalCups + " (threshold: " + threshold + ")";
        }
        return base;
    }
}
