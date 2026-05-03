package com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler;

import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.io.ConsoleIO;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.io.UserResponsePrinter;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.menu.MenuOption;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller.UserController;
import lombok.experimental.UtilityClass;

import java.util.Map;

@UtilityClass
public final class OperationHandlerFactory {

  public static Map<MenuOption, OperationHandler> buildHandlers(
      final UserController userController,
      final ConsoleIO console,
      final UserResponsePrinter printer) {
    return Map.of(
        MenuOption.LIST_USERS,  new ListUsersHandler(userController, printer),
        MenuOption.FIND_USER,   new FindUserByIdHandler(userController, console, printer),
        MenuOption.CREATE_USER, new CreateUserHandler(userController, console, printer),
        MenuOption.UPDATE_USER, new UpdateUserHandler(userController, console, printer),
        MenuOption.DELETE_USER, new DeleteUserHandler(userController, console),
        MenuOption.LOGIN,       new LoginHandler(userController, console, printer));
  }
}
