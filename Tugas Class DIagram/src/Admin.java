public class Admin extends User{
    private String adminName;
    private String accountStatus;

    public Admin(int id, String email, String password, String adminName, String accountStatus){
        super(id,email,password);
        this.adminName = adminName;
        this.accountStatus = accountStatus;
    }

    @Override
    public void displayRole() {
        System.out.println("Logged in as Admin: " + adminName + " (" + accountStatus + ")");
    }
}
