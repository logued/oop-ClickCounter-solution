package org.example;

// Solution to Click Counter exercise on Moodle

public class ClickCounter {
    private int count = 0;
    private final int maxCount;

    public ClickCounter(int maxCount) {
        this.maxCount = maxCount;
    }

    public void increment() {
        if (count < maxCount) {     // increment only if count has not reached the max limit
            count++;
        }
    }

    public void undo() {
        if (count > 0) {  // dont allow count to become negative
            count--;
        }
    }

    public void reset() {
        count = 0;
    }

    public void display() {
        System.out.println("Current count = " + count);
    }

    public int getCount() {
        return count;
    }
}
