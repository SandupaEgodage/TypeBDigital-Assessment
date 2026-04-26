package com.example.helloWorld.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.helloWorld.exception.InvalidInputException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class HelloWorldServiceTest {

  private HelloWorldService service;

  @BeforeEach
  void setUp() {
    service = new HelloWorldService();
  }

  // --- Valid inputs (A-M) ---

  @Test
  void lowercase_a_returnsGreeting() {
    assertThat(service.greet("alice")).isEqualTo("Hello Alice");
  }

  @Test
  void uppercase_A_returnsGreeting() {
    assertThat(service.greet("Alice")).isEqualTo("Hello Alice");
  }

  @Test
  void boundaryLetter_m_returnsGreeting() {
    assertThat(service.greet("mark")).isEqualTo("Hello Mark");
  }

  @Test
  void uppercase_M_returnsGreeting() {
    assertThat(service.greet("Mark")).isEqualTo("Hello Mark");
  }

  @Test
  void singleLetter_a_returnsGreeting() {
    assertThat(service.greet("a")).isEqualTo("Hello A");
  }

  // --- Invalid inputs (N-Z) ---

  @Test
  void boundaryLetter_n_throwsException() {
    assertThatThrownBy(() -> service.greet("nina"))
        .isInstanceOf(InvalidInputException.class);
  }

  @Test
  void uppercase_N_throwsException() {
    assertThatThrownBy(() -> service.greet("Nancy"))
        .isInstanceOf(InvalidInputException.class);
  }

  @Test
  void letter_z_throwsException() {
    assertThatThrownBy(() -> service.greet("zebra"))
        .isInstanceOf(InvalidInputException.class);
  }

  @Test
  void uppercase_Z_throwsException() {
    assertThatThrownBy(() -> service.greet("Z"))
        .isInstanceOf(InvalidInputException.class);
  }

  // --- Name starting with a number ---

  @Test
  void nameStartingWithNumber_throwsException() {
    assertThatThrownBy(() -> service.greet("1lice"))
        .isInstanceOf(InvalidInputException.class);
  }

  // --- Missing / blank inputs ---

  @Test
  void nullName_throwsException() {
    assertThatThrownBy(() -> service.greet(null))
        .isInstanceOf(InvalidInputException.class);
  }

  @Test
  void emptyName_throwsException() {
    assertThatThrownBy(() -> service.greet(""))
        .isInstanceOf(InvalidInputException.class);
  }

  @Test
  void blankName_throwsException() {
    assertThatThrownBy(() -> service.greet("   "))
        .isInstanceOf(InvalidInputException.class);
  }
}
