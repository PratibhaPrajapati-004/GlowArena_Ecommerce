/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

/**
 *
 * @author PRATIBHA
 */
public class User {
    private int user_id;
    private String user_name;
    private String email;
    private String phone_no;
    private String password;
    private String status;
    private String security_question;
    private String security_answer;

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public String getUser_name() {
        return user_name;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone_no() {
        return phone_no;
    }

    public void setPhone_no(String phone_no) {
        this.phone_no = phone_no;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getSecurity_question() { 
        return security_question; 
    }
    
    public void setSecurity_question(String security_question) { 
        this.security_question = security_question; 
    }
    
    public String getSecurity_answer() { 
        return security_answer; 
    }
    
    public void setSecurity_answer(String security_answer) { 
        this.security_answer = security_answer; 
    }
    
    
}
