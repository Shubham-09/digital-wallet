package com.novus.digitalwallet.service;

import com.novus.digitalwallet.entity.AppUser;
import com.novus.digitalwallet.entity.Wallet;
import com.novus.digitalwallet.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.Optional;

@Service
public class WalletService {
    private final UserRepository userRepository;

    public WalletService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // 1. REGISTER USER
    public AppUser registerUser(AppUser user) {
        String generatedAddress = "0x" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Wallet newWallet = new Wallet();

        newWallet.setWalletAddress(generatedAddress);

        newWallet.setBalance(BigDecimal.ZERO);

        user.setWallet(newWallet);

        return userRepository.save(user);
    }

    // 2. ADD FUNDS
    @Transactional
    public String addFunds(Long userId, BigDecimal amount) {

        Optional<AppUser> userBox = userRepository.findById(userId);

        AppUser user = null;

        if (userBox.isPresent()) {
            user = userBox.get();
        } else {
            throw new RuntimeException("User not found!");
        }

        Wallet wallet = user.getWallet();

        BigDecimal newBalance = wallet.getBalance().add(amount);

        wallet.setBalance(newBalance);

        return "Success! Added $" + amount + ". New Balance: $" + newBalance;
    }

    // 3. DELETE USER
    public String deleteUser(Long id) {
        Optional<AppUser> user = userRepository.findById(id);
        if (user.isPresent()) {
            userRepository.delete(user.get());
            return "User and Wallet deleted successfully.";
        }
        return "User not found.";
    }

    // 4. GET ALL USERS
    public List<AppUser> getAllUsers() {
        return userRepository.findAll();
    }
}