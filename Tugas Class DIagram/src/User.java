public abstract class User {
    protected int id;
    protected String email;
    protected String password;

    public User(int id, String email, String password) {
        this.id = id;
        this.email = email;
        this.password = password;
    }

    public abstract void displayRole();
}
