package com.example.handicraft.controller;

import com.example.handicraft.model.User;
import com.example.handicraft.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class authController {

    @Autowired
private UserRepository userRepository;




@PostMapping("/signup")
public ResponseEntity<Map<String,Object>>  Signup(@RequestBody User user){
    Map<String, Object> response = new HashMap<>();
if(userRepository.findByEmail(user.getEmail())!=null){

    response.put("status", "error"); // <-- use 'error' instead of false
    response.put("message", "Invalid email or password");
    return ResponseEntity.status(400).body(response);

}
    System.out.println(user.getEmail());
    System.out.println(user.getUserName());
    System.out.println(user.getPassword());
userRepository.save(user);
    response.put("success", true);
    response.put("message", "Login successful");
    return ResponseEntity.ok(response);
}


@PostMapping("/login")
    public ResponseEntity<Map<String,Object>> Login(@RequestBody User user){
    Map<String, Object> response = new HashMap<>();
    User existingUser=userRepository.findByEmail(user.getEmail());
    if(existingUser!= null && existingUser.getPassword().equals(user.getPassword())){
        response.put("success", true);
        response.put("message", "Login successful");
        response.put("id",existingUser.getId());
        response.put("userName",existingUser.getUserName());
        response.put("email",existingUser.getEmail());
        return ResponseEntity.ok(response);
    }
    else {
        response.put("status", "error"); // <-- use 'error' instead of false
        response.put("message", "Invalid email or password");
        return ResponseEntity.status(401).body(response);
    }


}

    @GetMapping("/user/{email}")
    public ResponseEntity<User> getUserByEmail(@PathVariable String email) {
        User user = userRepository.findByEmail(email);
        if (user != null) {
            return ResponseEntity.ok(user);  // returns full User object
        } else {
            return ResponseEntity.notFound().build(); // 404 if not found
        }
    }
}
