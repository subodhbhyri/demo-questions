package test;

import java.util.*;

public class CategoryTree {
    private Map<String, List<String>> children = new HashMap<>();

    public void build(List<Category> categories) {
        for (Category category : categories) {
            // BUG 1: never maps parent -> child relationship
            children.put(category.categoryId, new ArrayList<>());
        }
    }

    public Set<String> getDescendants(String rootId) {
        Set<String> result = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        queue.add(rootId);
        while (!queue.isEmpty()) {
            String current = queue.poll();
            result.add(current);
            List<String> kids = children.getOrDefault(current, new ArrayList<>());
            queue.addAll(kids);
        }
        return result;
    }
}