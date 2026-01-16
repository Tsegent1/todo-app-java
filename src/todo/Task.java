package todo;

/**
 * A simple task with an ID, title, and category.
 */
public class Task {
    private final int id;
    private final String title;
    private final String category;

    public Task(int id, String title, String category) {
        this.id = id;
        this.title = title;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return id + " | " + category + " | " + title;
    }
}
