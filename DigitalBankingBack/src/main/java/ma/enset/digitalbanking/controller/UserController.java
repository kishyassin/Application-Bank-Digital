package ma.enset.digitalbanking.controller;

import lombok.RequiredArgsConstructor;
import ma.enset.digitalbanking.dto.CustomerDTO;
import ma.enset.digitalbanking.dto.UserDTO;
import ma.enset.digitalbanking.mappers.CustomerMapper;
import ma.enset.digitalbanking.model.User;
import ma.enset.digitalbanking.repository.UserRepository;
import ma.enset.digitalbanking.service.CustomerService;
import ma.enset.digitalbanking.utils.JwtUtils;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);
    private final JwtUtils jwtUtils;
    private final CustomerService customerService;
    private final CustomerMapper customerMapper;

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody UserDTO userDTO) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(userDTO.getName(), userDTO.getPassword()));
            return jwtUtils.generateToken(authentication, userDTO.getName());
        } catch (AuthenticationException e) {
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/register/customer")
    public CustomerDTO register(@RequestBody CustomerDTO customerDTO) {
        return customerService.saveCustomer(customerDTO);
    }

    @PostMapping("/register/admin")
    public UserDTO register(@RequestBody UserDTO userDTO) {
        userDTO.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        userDTO.setRole("ADMIN");
        User user = userRepository.save(customerMapper.fromUserDTOToUser(userDTO));
        return customerMapper.fromUserToDTO(user);
    }
}
