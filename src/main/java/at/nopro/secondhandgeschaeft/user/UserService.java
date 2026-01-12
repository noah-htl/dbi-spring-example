package at.nopro.secondhandgeschaeft.user;

import at.nopro.secondhandgeschaeft.list.ArticleListRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public Iterable<User> getUsers() {
        return userRepository.findAll();
    }

    public User createUser(CreateUserDTO userDTO) {
        User user = new User(
                userDTO.getPhoneNumber(),
                userDTO.getAddress(),
                userDTO.getEmail(),
                userDTO.getLastName(),
                userDTO.getFirstName()
        );
        userRepository.save(user);
        return user;
    }
}
