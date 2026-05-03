package com.jcaa.usersmanagement.domain.valueobject;

import static org.junit.jupiter.api.Assertions.*;

import com.jcaa.usersmanagement.domain.exception.InvalidUserIdException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Pruebas unitarias para {@link UserId}.
 */
@DisplayName("UserId")
class UserIdTest {

  @ParameterizedTest
  @DisplayName("Constructor: crea un UserId con el valor normalizado (trimmed)")
  @ValueSource(strings = {" user123 ", "  user123  ", "user123\t"})
  void shouldCreateUserIdWithTrimmedValue(String input) {
    // Arrange
    final String expected = "user123";

    // Act
    final UserId userId = new UserId(input);

    // Assert
    assertEquals(expected, userId.value());
  }

  @Test
  @DisplayName("Constructor: lanza NullPointerException cuando el id es null")
  void shouldThrowNullPointerExceptionWhenUserIdIsNull() {
    // Act & Assert
    assertThrows(NullPointerException.class, () -> new UserId(null));
  }

  @ParameterizedTest
  @DisplayName("Constructor: lanza InvalidUserIdException cuando el id es vacío o solo espacios")
  @ValueSource(strings = {"", "   ", "\t", "\n", "\r", "\f", "\b"})
  void shouldThrowIllegalArgumentExceptionWhenUserIdIsEmpty(String input) {
    // Act & Assert
    assertThrows(InvalidUserIdException.class, () -> new UserId(input));
  }
}
