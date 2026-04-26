package com.example.helloWorld.exception;

/**
 * Thrown when the {@code name} parameter fails validation — either because it's missing/blank, or because its first letter falls in the second half of the alphabet (N-Z).
 */
public class InvalidInputException extends RuntimeException {

  /**
   * Creates the exception with a simple String message
   */
  public InvalidInputException() {
    super("Invalid Input");
  }
}
