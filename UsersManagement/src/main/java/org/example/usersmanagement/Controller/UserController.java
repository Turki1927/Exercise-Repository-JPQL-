package org.example.usersmanagement.Controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.usersmanagement.Api.ApiResponse;
import org.example.usersmanagement.Model.User;
import org.example.usersmanagement.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vi/user")
@AllArgsConstructor

public class UserController {
   private final UserService userService;

   @GetMapping("/get")
   public ResponseEntity getAllUser(){
       return ResponseEntity.status(200).body(userService.getAllUser());
   }

   @PostMapping("/add")
   public  ResponseEntity addUser (@Valid @RequestBody User user , Errors errors){
       if(errors.hasErrors()){
           String  message = errors.getFieldError().getDefaultMessage();
           return  ResponseEntity.status(400).body(message);
       }

       userService.addUser(user);
       return  ResponseEntity.status(200).body(new ApiResponse("user is added successfully"));

   }

   @PutMapping("/update/{userId}")
   public  ResponseEntity updateUser (@PathVariable Integer userId, @Valid @RequestBody User user, Errors errors){
       if(errors.hasErrors()){
           String message = errors.getFieldError().getDefaultMessage();
           return ResponseEntity.status(400).body(message);
       }

       Boolean isUpdate = userService.updateUser(userId, user);
       if(isUpdate){
           return ResponseEntity.status(200).body(new ApiResponse("user is updated successfully"));
       }else {
           return ResponseEntity.status(400).body(new ApiResponse("User not found"));
       }
   }

   @DeleteMapping("/delete/{userId}")
   public  ResponseEntity deleteUser(@PathVariable Integer userId){
       Boolean isDelete= userService.deleteUser(userId);

       if(isDelete){
           return ResponseEntity.status(200).body(new ApiResponse("user is deleted successfully"));

       }else {
           return ResponseEntity.status(400).body(new ApiResponse("User not found"));

       }

    }


    @GetMapping("/log-in/{userName}/{password}")
    public ResponseEntity logIn(@PathVariable String userName, @PathVariable String password){

        User userToCheck = userService.logIn(userName,password);
        if ( userToCheck == null){
            return ResponseEntity.status(400).body(new ApiResponse("user name or password not correct"));

        }

        return ResponseEntity.status(200).body(new ApiResponse("You log in Successfully" + userToCheck ));
    }




    @GetMapping("/get-email/{email}")
    public ResponseEntity getByEmail(@PathVariable String email){

        User userToCheckEmail = userService.getByEmail(email);
        if ( userToCheckEmail == null){
            return ResponseEntity.status(400).body(new ApiResponse("user with this email not found"));
        }

        return ResponseEntity.status(200).body(userToCheckEmail);
    }


    @GetMapping("/get-role/{role}")
    public ResponseEntity getByRole(@PathVariable String role){

        List<User> userToCheckRole = userService.getByRole(role);
        if (userToCheckRole.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("there is no user with this role"));
        }

        return ResponseEntity.status(200).body(userToCheckRole);
    }



    @GetMapping("/get-age/{age}")
    public ResponseEntity getByRole(@PathVariable Integer age){

        List<User> userToCheckAge = userService.getByAge(age);
        if (userToCheckAge.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("There is no user with this age or above"));
        }

        return ResponseEntity.status(200).body(userToCheckAge);
    }








}
