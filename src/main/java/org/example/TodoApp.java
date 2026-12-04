package org.example;

import java.util.List;
import java.util.Scanner;

public class TodoApp {
    private static final String COMMANDS_HINT =
            "Commands: add <task>, remove <index>, done <index>, clear, search <query>, list, exit";

    public static void main(String[] args) {
        TodoList todoList = new TodoList();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Simple Todo CLI. " + COMMANDS_HINT);

        while (true) {
            System.out.print("> ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }

            String[] parts = line.split("\\s+", 2);
            String command = parts[0].toLowerCase();

            switch (command) {
                case "add":
                    if (parts.length > 1) {
                        todoList.add(parts[1]);
                        System.out.println("Added.");
                    } else {
                        System.out.println("Usage: add <task>");
                    }
                    break;
                case "remove":
                    if (parts.length > 1) {
                        try {
                            int index = Integer.parseInt(parts[1].trim());
                            if (todoList.remove(index)) {
                                System.out.println("Removed.");
                            } else {
                                System.out.println("Index out of range.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid index.");
                        }
                    } else {
                        System.out.println("Usage: remove <index>");
                    }
                    break;
                case "done":
                    if (parts.length > 1) {
                        try {
                            int index = Integer.parseInt(parts[1].trim());
                            if (todoList.markDone(index)) {
                                System.out.println("Marked as done.");
                            } else {
                                System.out.println("Index out of range.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid index.");
                        }
                    } else {
                        System.out.println("Usage: done <index>");
                    }
                    break;
                case "clear":
                    todoList.clear();
                    System.out.println("All tasks cleared.");
                    break;
                case "search":
                    if (parts.length > 1) {
                        List<String> results = todoList.search(parts[1]);
                        if (results.isEmpty()) {
                            System.out.println("No matches found.");
                        } else {
                            for (String r : results) {
                                System.out.println("- " + r);
                            }
                        }
                    } else {
                        System.out.println("Usage: search <query>");
                    }
                    break;
                case "list":
                    List<String> allItems = todoList.getAllFormatted();
                    if (allItems.isEmpty()) {
                        System.out.println("(empty)");
                    }
                    for (int i = 0; i < allItems.size(); i++) {
                        System.out.printf("%d: %s%n", i, allItems.get(i));
                    }
                    break;
                case "exit":
                    System.out.println("Bye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Unknown command. " + COMMANDS_HINT);
            }
        }
        scanner.close();
    }
}