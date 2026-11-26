package data;

public class userData {
    private String usernameOrEmail;
    private String password;

    public userData(){}
    public userData(String username,String password){
        this.usernameOrEmail=username;
        this.password=password;
    }


    public String getUsernameOrEmail() {
        return usernameOrEmail;
    }

    public void setUsernameOrEmail(String usernameOrEmail) {
        this.usernameOrEmail = usernameOrEmail;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}