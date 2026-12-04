package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TodoList {
    private final List<Task> items = new ArrayList<>();

    public void add(String item) {
        if (item != null) {
            String normalizedItem = item.trim();
            if (!normalizedItem.isEmpty()) {
                items.add(new Task(normalizedItem));
            }
        }
    }

    public boolean remove(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
            return true;
        }
        return false;
    }

    public void clear() {
        items.clear();
    }

    public boolean markDone(int index) {
        if (index >= 0 && index < items.size()) {
            items.get(index).markDone();
            return true;
        }
        return false;
    }

    public List<String> search(String query) {
        if (query == null || query.trim().isEmpty()) {
            return new ArrayList<>();
        }
        String lowerQuery = query.trim().toLowerCase();
        return items.stream()
                .filter(t -> t.getTitle().toLowerCase().contains(lowerQuery))
                .map(Task::getTitle)
                .collect(Collectors.toList());
    }

    public List<String> getAll() {
        return items.stream()
                .map(Task::getTitle)
                .collect(Collectors.toList());
    }

    public List<String> getAllFormatted() {
        return items.stream()
                .map(Task::toString)
                .collect(Collectors.toList());
    }

    public int size() {
        return items.size();
    }
}