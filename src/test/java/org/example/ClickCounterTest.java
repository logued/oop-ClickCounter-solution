package org.example;

import static org.junit.jupiter.api.Assertions.*;

/// To test methods, we must setup the ClickCounter object in a
/// particular state, then call the method we wish to test, and then check
/// the results to see if the actual result is the same as the expected result.
///
class ClickCounterTest {

    ClickCounter clicker;

    // Before each test is run, we must create a ClickCounter object.
    @org.junit.jupiter.api.BeforeEach
    void setUp() {
       clicker = new ClickCounter(9999);
    }

    @org.junit.jupiter.api.Test
    void increment() {
        clicker.increment();
        assertEquals(1,clicker.getCount());
    }

    @org.junit.jupiter.api.Test
    void undo() {
        clicker.increment();
        clicker.undo();
        assertEquals(0,clicker.getCount());
    }

    @org.junit.jupiter.api.Test
    void reset() {
        clicker.increment();
        clicker.reset();
        assertEquals(0,clicker.getCount());
    }
  }