package de.htwsaar.pr3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SimpleCalculatorTest {
  private SimpleCalculator calculator;

  @BeforeEach
  void setUp() {
    calculator = new SimpleCalculator();
  }

  @Test
  void addReturnsSum() {
    assertEquals(5, calculator.add(2, 3));
  }

  @Test
  void subtractReturnsDifference() {
    assertEquals(-1, calculator.subtract(2, 3));
  }

  @Test
  void divideReturnsQuotient() {
    assertEquals(2, calculator.divide(6, 3));
  }

  @Test
  void divideByZeroThrowsException() {
    assertThrows(IllegalArgumentException.class, () -> calculator.divide(6, 0));
  }

  @Test
  void divideZeroByThreeReturnsZero() {
    assertEquals(0, calculator.divide(0, 3));
  }
}
