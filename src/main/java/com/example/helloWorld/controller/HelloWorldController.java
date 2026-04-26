package com.example.helloWorld.controller;

import com.example.helloWorld.dto.HelloWorldResponse;
import com.example.helloWorld.exception.InvalidInputException;
import com.example.helloWorld.service.HelloWorldService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Exposes the single {@code GET /hello-world} endpoint.
 */
@RestController
public class HelloWorldController {

  private final HelloWorldService helloWorldService;

  /**
   * HelloWorldController Constructor.
   *
   * @param helloWorldService the service that validates the name and builds the greeting
   */
  public HelloWorldController(HelloWorldService helloWorldService) {
    this.helloWorldService = helloWorldService;
  }

  /**
   * Handles {@code GET /hello-world?name={name}}.
   *
   * <ul>
   *   <li>If the name starts with A-M: {@code 200 OK} with {@code {"message":"Hello {name}"}}</li>
   *   <li>If the name starts with N-Z, is missing, is a number, or is blank:{@code 400 Bad Request} with {@code {"error":"Invalid Input"}}</li>
   * </ul>
   *
   * @param name the value of the {@code name} query parameter; may be {@code null} if omitted
   * @return a {@link ResponseEntity} wrapping a {@link HelloWorldResponse}
   */
  @GetMapping("/hello-world")
  public ResponseEntity<HelloWorldResponse> hello(@RequestParam(required = false) String name) {
    try {
      String message = helloWorldService.greet(name);

      return ResponseEntity.ok(new HelloWorldResponse(message, null));
    } catch (InvalidInputException e) {

      return ResponseEntity.badRequest().body(new HelloWorldResponse(null, e.getMessage()));
    }
  }
}
