package ec.com.bc.usuarios.service;

import ec.com.bc.usuarios.vo.UserResponseVo;
import ec.com.bc.usuarios.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.context.annotation.Lazy;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

/**
 * @author bryan
 */
@Service
@Lazy
public class UserService implements IUserService{

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<UserResponseVo> getUserByFirstName(String firstName) {
        return userRepository.getUserByFirstName(firstName);
    }

    @Override
    public List<UserResponseVo> getAllUsers() {
        return userRepository.getAllUsers();
    }
}
