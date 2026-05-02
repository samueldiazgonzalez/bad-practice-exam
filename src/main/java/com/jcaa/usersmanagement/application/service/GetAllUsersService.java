package com.jcaa.usersmanagement.application.service;

import com.jcaa.usersmanagement.application.port.in.GetAllUsersUseCase;
import com.jcaa.usersmanagement.application.port.out.GetAllUsersPort;
import com.jcaa.usersmanagement.domain.model.UserModel;
import lombok.RequiredArgsConstructor;

import java.util.Collections;
import java.util.List;

@RequiredArgsConstructor
public final class GetAllUsersService implements GetAllUsersUseCase {

  private final GetAllUsersPort getAllUsersPort;

  @Override
  public List<UserModel> execute() {
    final List<UserModel> users = getAllUsersPort.getAll();
    // Corrección Regla 5 (Reglas 1.md) y Regla 21 (Clean Code):
    // una consulta nunca retorna null para representar "sin resultados".
    // El contrato queda claro: si no hay usuarios, retorna una colección vacía.
    if (users.isEmpty()) {
      return Collections.emptyList();
    }
    return users;
  }
}
