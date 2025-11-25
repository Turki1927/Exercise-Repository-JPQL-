package org.example.usersmanagement.Service;

import lombok.AllArgsConstructor;
import org.example.usersmanagement.Model.User;
import org.example.usersmanagement.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UserService {
    private  final UserRepository userRepository;
    public List<User> getAllUser(){
    return userRepository.findAll();

    }


    public  void  addUser(User user){
        userRepository.save(user);
    }


    public  Boolean updateUser (Integer id , User user){
        User oldUser = userRepository.getUserById(id);
        if(oldUser == null){
            return  false;
        }

        oldUser.setAge(user.getAge());
        oldUser.setRole(user.getRole());
        oldUser.setEmail(user.getEmail());
        oldUser.setName(user.getName());
        oldUser.setPassword(user.getPassword());
        oldUser.setUsername(user.getUsername());
        userRepository.save(oldUser);
        return true;
    }




    public  Boolean deleteUser(Integer id){
        User user = userRepository.getUserById(id);
        if(user==null){
            return  false;
        }
        userRepository.delete(user);
        return  true;
    }




    public User logIn(String userName, String password){
        return userRepository.loginUser(userName,password);
    }


    public User getByEmail(String email){
        return userRepository.takeUserByEmail(email);
    }


    public List<User> getByRole(String role){
        return userRepository.getUserByRole(role);
    }

    public List<User> getByAge(Integer age){
        return userRepository.takeUserAgeOrAbove(age);
    }


}
