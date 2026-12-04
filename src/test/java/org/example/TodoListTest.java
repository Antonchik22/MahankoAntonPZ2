package org.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TodoListTest {

    @Test
    void addAndList() {
        TodoList todoList = new TodoList();
        todoList.add("  task1  ");
        assertEquals(1, todoList.size());
        assertEquals("task1", todoList.getAll().get(0));
    }

    @Test
    void remove() {
        TodoList todoList = new TodoList();
        todoList.add("a");
        todoList.add("b");
        assertTrue(todoList.remove(0));
        assertEquals(1, todoList.size());
        assertFalse(todoList.remove(10));
    }

    @Test
    void addEmptyIgnored() {
        TodoList todoList = new TodoList();
        todoList.add("   ");
        assertEquals(0, todoList.size());
    }

    @Test
    void addNullIgnored() {
        TodoList todoList = new TodoList();
        todoList.add(null);
        assertEquals(0, todoList.size());
    }

    @Test
    void removeNegativeIndex() {
        TodoList todoList = new TodoList();
        todoList.add("a");
        assertFalse(todoList.remove(-1));
        assertEquals(1, todoList.size());
    }

    @Test
    void getAllReturnsCopy() {
        TodoList todoList = new TodoList();
        todoList.add("a");
        todoList.getAll().clear();
        assertEquals(1, todoList.size());
    }

    @Test
    void clearRemovesAll() {
        TodoList todoList = new TodoList();
        todoList.add("a");
        todoList.add("b");
        todoList.clear();
        assertEquals(0, todoList.size());
    }

    @Test
    void clearOnEmptyDoesNotFail() {
        TodoList todoList = new TodoList();
        todoList.clear();
        assertEquals(0, todoList.size());
    }

    @Test
    void markDoneValidIndex() {
        TodoList todoList = new TodoList();
        todoList.add("task1");
        assertTrue(todoList.markDone(0));
        assertTrue(todoList.getAllFormatted().get(0).contains("[x]"));
    }

    @Test
    void markDoneInvalidIndex() {
        TodoList todoList = new TodoList();
        todoList.add("task1");
        assertFalse(todoList.markDone(5));
        assertFalse(todoList.markDone(-1));
    }

    @Test
    void searchFindsBySubstring() {
        TodoList todoList = new TodoList();
        todoList.add("купить хлеб");
        todoList.add("помыть посуду");
        todoList.add("купить молоко");
        List<String> results = todoList.search("купить");
        assertEquals(2, results.size());
        assertTrue(results.contains("купить хлеб"));
        assertTrue(results.contains("купить молоко"));
    }

    @Test
    void searchCaseInsensitive() {
        TodoList todoList = new TodoList();
        todoList.add("Task One");
        List<String> results = todoList.search("task");
        assertEquals(1, results.size());
    }

    @Test
    void searchNoMatches() {
        TodoList todoList = new TodoList();
        todoList.add("hello");
        List<String> results = todoList.search("world");
        assertTrue(results.isEmpty());
    }

    @Test
    void searchEmptyQuery() {
        TodoList todoList = new TodoList();
        todoList.add("hello");
        List<String> results = todoList.search("   ");
        assertTrue(results.isEmpty());
    }
}