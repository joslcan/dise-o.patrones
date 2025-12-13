package model;

public class User {
    private String id;
    private String role; // "ANALISTA" o "USUARIO"

    public User(String id, String role) {
        this.id = id;
        this.role = role;
    }

    public String getId() { return id; }
    public String getRole() { return role; }

    public boolean isAnalyst() { return "ANALISTA".equalsIgnoreCase(role); }
    public boolean isViewer() { return "USUARIO".equalsIgnoreCase(role); }
}
