package com.example.homerental;

public class Users {
    String emailid,username,password,mobno;
    String id;

    public Users(String emailid, String username,String mobno,String id) {
        this.emailid = emailid;
        this.username = username;
        this.password = password;
        this.mobno = mobno;
        this.id=id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Users() {
    }

    public String getEmailid() {
        return emailid;
    }

    public void setEmailid(String emailid) {
        this.emailid = emailid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getMobno() {
        return mobno;
    }

    public void setMobno(String mobno) {
        this.mobno = mobno;
    }

    public Object getProfilepic() {
        return null;
    }
}
