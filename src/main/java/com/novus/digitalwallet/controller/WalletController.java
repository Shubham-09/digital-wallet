package com.novus.digitalwallet.controller;

import com.novus.digitalwallet.entity.AppUser;
import com.novus.digitalwallet.service.WalletService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

// TODO: Mark this class as a REST Controller
// TODO: Define the base URL for all endpoints ("/api")
@RestController
@RequestMapping("/api")
public class WalletController {

    // TODO: Define the WalletService variable (should be final)
    private final WalletService walletService;

            // TODO: Inject the WalletService using Constructor Injection
    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    // 1. POST: Register User
    // TODO: Map this method to the URL "/register"
    // Challenge: Use @RequestBody to map the JSON input to the AppUser object
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AppUser user) {
        try {
            // TODO: Call the service to register the user
            // Wrap the result in ResponseEntity and return it
            return ResponseEntity.ok(walletService.registerUser(user));
        } catch (Exception e) {
            // TODO: In case of error, return a bad request with the error message using e.getMessage()
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // 2. PUT: Add Money
    // TODO: Map this method to the URL "/add-money/{userId}"
    // Challenge 1: Use @PathVariable to extract "userId" from the URL
    // Challenge 2: Use @RequestParam to extract "amount" from the query string (e.g., ?amount=50)
    @PutMapping("/add-money/{userId}")
    public ResponseEntity<String> addMoney(@PathVariable Long userId, @RequestParam BigDecimal amount) {
        try {
            // TODO: Call the service to add funds
            return ResponseEntity.ok(walletService.addFunds(userId, amount));
        } catch (Exception e) {
            // TODO: In case of error, return a bad request with the error message using e.getMessage()
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 3. DELETE: Delete Account
    // TODO: Map this to "/delete/{id}"
    // Challenge: Extract the "id" from the URL using @PathVariable
    @DeleteMapping("/delete/{id}")
    public String deleteAccount(@PathVariable Long id) {
        // TODO: Call the service to delete the user
        return walletService.deleteUser(id);
    }

    // 4. GET: View All Users
    // TODO: Map this method to the URL "/users"
    @GetMapping("/users")
    public List<AppUser> getAll() {
        // TODO: Return all users
        return walletService.getAllUsers();
    }
}