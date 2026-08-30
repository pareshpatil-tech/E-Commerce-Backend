public class user {
    private int user_id;
    private String username;
    private String gender;
    private String email;

    public user(String username, String gender, String email) {
        this.username = username;
        this.gender = gender;
        this.email = email;
    }

    public user(int user_id, String username, String gender, String email) {
        this.user_id = user_id;
        this.username = username;
        this.gender = gender;
        this.email = email;
    }

    public int getuser_id() {
        return user_id;
    }

    public String getUsername() {
        return username;
    }

    public String getGender() {
        return gender;
    }

    public String getEmail() {
        return email;
    }

    public String toString() {
        return "user_id: " + user_id +
                "|   Username: " + username +
                "|   Gender: " + gender +
                "|   Email: " + email;
    }
}
