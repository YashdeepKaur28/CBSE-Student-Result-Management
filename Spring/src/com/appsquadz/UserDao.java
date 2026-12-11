package com.appsquadz;

public interface UserDao {
    boolean validate(String username, String password);
    int register(String username, String password);  
}