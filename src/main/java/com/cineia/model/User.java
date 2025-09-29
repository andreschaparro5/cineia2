package com.cineia.model;

/**
 * The User class represents a user in the application, encapsulating 
 * the user's details such as ID, name, email, and password. 
 * It provides methods to access and modify these attributes, 
 * as well as to verify the user's password.
 */
public class User {
    private String id; // The unique identifier for the user
    private String name; // The name of the user
    private String email; // The email address of the user
    private String password; // The password for the user account

    /**
     * Default constructor for the User class.
     */
    public User() {}

    /**
     * Constructs a User with the specified ID, name, email, and password.
     * 
     * @param id The unique identifier for the user.
     * @param name The name of the user.
     * @param email The email address of the user.
     * @param password The password for the user account.
     */
    public User(String id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    /**
     * Returns the unique identifier of the user.
     * 
     * @return The user's ID.
     */
    public String getId() { return id; }

    /**
     * Sets the unique identifier of the user.
     * 
     * @param id The new ID for the user.
     */
    public void setId(String id) { this.id = id; }

    /**
     * Returns the name of the user.
     * 
     * @return The user's name.
     */
    public String getName() { return name; }

    /**
     * Sets the name of the user.
     * 
     * @param name The new name for the user.
     */
    public void setName(String name) { this.name = name; }

    /**
     * Returns the email address of the user.
     * 
     * @return The user's email address.
     */
    public String getEmail() { return email; }

    /**
     * Sets the email address of the user.
     * 
     * @param email The new email address for the user.
     */
    public void setEmail(String email) { this.email = email; }

    /**
     * Returns the password of the user.
     * 
     * @return The user's password.
     */
    public String getPassword() { return password; }

    /**
     * Sets the password for the user.
     * 
     * @param password The new password for the user.
     */
    public void setPassword(String password) { this.password = password; }

    /**
     * Verifies if the provided password matches the user's password.
     * 
     * @param password The password to verify.
     * @return True if the provided password matches, false otherwise.
     */
    public boolean verifyPassword(String password) {
        return this.password != null && this.password.equals(password);
    }
    
    /**
     * Returns a string representation of the user, including ID, name, and email.
     * 
     * @return A string containing the user's details.
     */
    @Override
    public String toString(){
        return "ID: "+id+"\n"+
                "Name: "+name+"\n"+
                "Email: "+email+"\n";
    }
}
