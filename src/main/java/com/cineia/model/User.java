package com.cineia.model;

public class User {
    private String id;
    private String name;
    private String email;
    private String password;

    public User() {}

    public User(String id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public boolean verifyPassword(String password) {
        return this.password != null && this.password.equals(password);
    }
    
    @Override
    public String toString(){
        return "ID: "+id+"\n"+
                "Name: "+name+"\n"+
                "Email: "+email+"\n";
    }
}
