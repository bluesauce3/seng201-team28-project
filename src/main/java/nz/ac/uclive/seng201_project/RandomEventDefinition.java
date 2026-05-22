package nz.ac.uclive.seng201_project;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * A class to hold the definition of a random event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class RandomEventDefinition {
    private String title;
    private String text;
    private int currencyChange;
    private Double statPenalty;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public int getCurrencyChange() {
        return currencyChange;
    }

    public void setCurrencyChange(int currencyChange) {
        this.currencyChange = currencyChange;
    }

    public Double getStatPenalty() {
        return statPenalty;
    }

    public void setStatPenalty(Double statPenalty) {
        this.statPenalty = statPenalty;
    }
}