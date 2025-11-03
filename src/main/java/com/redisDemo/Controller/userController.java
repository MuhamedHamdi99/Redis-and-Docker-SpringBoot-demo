package com.redisDemo.Controller;
import com.redisDemo.Entity.User;
import com.redisDemo.Service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class userController {
	
	@Autowired
    private userService userService;
	
	 @GetMapping("/{id}")
	    public ResponseEntity<User> getUserById(@PathVariable Long id) {
	        User user = userService.getUserById(id);
	        return user != null ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
	    }

	    @PostMapping
	    public ResponseEntity<User> createUser(@RequestBody User user) {
	        User savedUser = userService.saveUser(user);
	        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
	        userService.deleteUser(id);
	        return ResponseEntity.noContent().build();
	    }
	
	

}
