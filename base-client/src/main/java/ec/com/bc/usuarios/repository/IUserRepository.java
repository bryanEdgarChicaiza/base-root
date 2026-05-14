package ec.com.bc.usuarios.repository;

import ec.com.bc.usuarios.vo.UserResponseVo;
import java.util.List;

public interface IUserRepository {
    
    List<UserResponseVo> getUserByFirstName(String firstName);
    
    List<UserResponseVo> getAllUsers();
}
