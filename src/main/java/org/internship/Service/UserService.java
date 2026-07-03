package org.internship.Service;

import org.internship.Entity.User;
import org.internship.Repository.UserRepository;

import java.util.List;

public class UserService {

    UserRepository userRepository = new UserRepository();

    public User updateUser(User user){
        return userRepository.updateUser(user);
    }

    public User findById(int id){
        return userRepository.findUser(id);
    }

    public List<User> findAll(){
        return userRepository.findAllUsers();
    }

    public void deleteUser(int id){
        userRepository.deleteUser(id);
    }
}
