public abstract class Person {
    private final String name;

    protected Person(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }

        String cleanedName = name.trim();
        if (cleanedName.contains("|") || cleanedName.contains("\n") || cleanedName.contains("\r")) {
            throw new IllegalArgumentException("Name cannot contain | or line breaks.");
        }

        this.name = cleanedName;
    }

    public String getName() {
        return name;
    }
}
