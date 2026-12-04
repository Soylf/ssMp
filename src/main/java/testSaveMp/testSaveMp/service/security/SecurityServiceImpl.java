package testSaveMp.testSaveMp.service.security;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import testSaveMp.testSaveMp.error.exception.BadRequestException;
import testSaveMp.testSaveMp.model.User;
import testSaveMp.testSaveMp.model.UserRole;
import testSaveMp.testSaveMp.repository.UserRepository;
import testSaveMp.testSaveMp.repository.UserRoleRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class SecurityServiceImpl{
    private final UserRepository userRepository;
    private final UserRoleRepository roleRepository;

    public void initialize(String name, String password, String role) {
        saveUser(name, password, role);
    }
    public List<User> initialize() {
        return getUsers();
    }


    private void saveUser(String name, String password, String role) {
        User newUser = new User();
        newUser.setName(name);
        newUser.setPassword(password);
        newUser.setRole(checkRole(role));
        try {
            userRepository.save(newUser);
        }catch (RuntimeException e) {
            throw new BadRequestException("Что-то пошло не так");
        }
    }

    private List<User> getUsers() {
        return new ArrayList<>(userRepository.findAll());
    }

    private UserRole checkRole(String role) {
        boolean checker = roleRepository.existsByRole(role);
        if(checker) {
            return new UserRole(role);
        }else {
            return saveRole(role);
        }
    }

    private UserRole saveRole(String role) {
        UserRole newRole = new UserRole();
        newRole.setRole(role);
        try {
            roleRepository.save(newRole);
            return newRole;
        }catch (RuntimeException e) {
            throw new BadRequestException("Что-то пошло не так");
        }
    }
}