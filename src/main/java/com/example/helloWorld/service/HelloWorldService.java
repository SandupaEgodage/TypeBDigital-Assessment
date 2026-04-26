package com.example.helloWorld.service;

import com.example.helloWorld.exception.InvalidInputException;
import org.springframework.stereotype.Service;

/**
 * Core business logic for the hello-world endpoint.
 */
@Service
public class HelloWorldService {

  /**
   * The last letter of the valid first half of the alphabet (inclusive). Valid range - A-M; Invalid range - N-Z.
   */
  private static final char FIRST_HALF_END = 'm';

  /**
   * Validates {@code name} and returns a greeting if it passes, otherwise throws.
   *
   * <p>Validation rules in order:
   * <ol>
   *   <li>Null, blank, not a letter → Rejected.</li>
   *   <li>First character lowercased must be a letter between {@code 'a'} and {@code 'm'} (inclusive).</li>
   * </ol>
   *
   * @param name the raw value from the {@code name} query parameter
   * @return a greeting string like {@code "Hello Alice"}
   * @throws InvalidInputException if {@code name} if the validation criteria is not met
   */
  public String greet(String name) {
    if (name == null || name.isBlank()) {
      throw new InvalidInputException();
    }

    char firstLetter = Character.toLowerCase(name.charAt(0));

    if (firstLetter < 'a' || firstLetter > FIRST_HALF_END) {
      throw new InvalidInputException();
    }

    String capitalized = Character.toUpperCase(name.charAt(0)) + name.substring(1);
    return "Hello " + capitalized;
  }
}
