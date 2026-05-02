package com.jcaa.usersmanagement;

import com.jcaa.usersmanagement.infrastructure.config.DependencyContainer;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.UserManagementCli;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.io.ConsoleIO;
import java.util.Scanner;
import lombok.extern.java.Log;

@Log
public final class Main {

  public static void main(final String[] args) {
    log.info("Starting Users Management System...");

    final DependencyContainer container = buildContainer();
    final ConsoleIO consoleIO = buildConsole();

    runCli(container, consoleIO);
  }

  private static DependencyContainer buildContainer() {
    return new DependencyContainer();
  }

  private static ConsoleIO buildConsole() {
    return new ConsoleIO(new Scanner(System.in), System.out);
  }

  private static void runCli(final DependencyContainer container, final ConsoleIO consoleIO) {
    new UserManagementCli(container.userController(), consoleIO).start();
  }
}