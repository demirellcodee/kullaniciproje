package com.example.fileapproval.service;

import com.example.fileapproval.entity.User;
import com.example.fileapproval.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User saveUser(User user) {

        String email = user.getEmail().trim().toLowerCase();

        user.setEmail(email);

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                    "Bu e-posta adresi zaten kullanılıyor."
            );
        }

        return userRepository.save(user);
    }

    public User findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Kullanıcı bulunamadı."));
    }

    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    public User findUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("Kullanıcı bulunamadı."));
    }

    public List<User> findUsersByCompanyId(Long companyId) {
        return userRepository.findByCompanyId(companyId);
    }

    public User updateUser(Long id, User updatedUser) {

        User existingUser = findUserById(id);

        String email = updatedUser.getEmail().trim().toLowerCase();

        if (userRepository.existsByEmailAndIdNot(email, id)) {
            throw new IllegalArgumentException(
                    "Bu e-posta adresi başka bir kullanıcı tarafından kullanılıyor."
            );
        }

        existingUser.setFullName(updatedUser.getFullName());
        existingUser.setEmail(email);

        return userRepository.save(existingUser);
    }

    public void deleteUser(Long id) {
        User user = findUserById(id);
        userRepository.delete(user);
    }

    public User changeUserStatus(Long id, Boolean isActive) {
        User user = findUserById(id);

        user.setIsActive(isActive);

        return userRepository.save(user);
    }
}
