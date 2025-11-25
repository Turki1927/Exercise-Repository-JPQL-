package org.example.usersmanagement.Repository;

import org.example.usersmanagement.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository  extends JpaRepository<User,Integer> {
    User getUserById(Integer id);
    @Query("select u from User u where u.username=?1 and u.password=?2")
    User loginUser(String username, String password);

    @Query("select u from User u where u.email=?1")
    User takeUserByEmail(String email);

    List<User> getUserByRole(String role);

    @Query("select u from User u where u.age>=?1")
    List<User> takeUserAgeOrAbove(Integer age);
}
