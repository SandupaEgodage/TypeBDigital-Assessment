package com.example.helloWorld.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;

/**
 * Represents the JSON body returned by the {@code GET /hello-world} endpoint.
 */
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class HelloWorldResponse {

  private final String message;
  private final String error;

  /**
   * Builds a response with whichever field is set.
   *
   * @param message the greeting text, or {@code null} for error responses
   * @param error   the error description, or {@code null} for success responses
   */
  public HelloWorldResponse(String message, String error) {
    this.message = message;
    this.error = error;
  }
}
