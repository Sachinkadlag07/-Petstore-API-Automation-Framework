package API.PayLoad;

public class User {

    int userid ;
    String username ;
    String firstName ;
    String lastName ;
    String email ;
    String password ;
    String phone ;
    int userStatus =0;

    public int getUserid() {
        return userid;
    }

    public int getUserStatus() {
        return userStatus;
    }

    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getPhone() {
        return phone;
    }

    public String getUsername() {
        return username;
    }

    public void setUserid(int userid) {
        this.userid = userid;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setUserStatus(int userStatus) {
        this.userStatus = userStatus;
    }
}
