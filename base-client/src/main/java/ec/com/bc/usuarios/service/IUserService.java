package ec.com.bc.usuarios.service;

import ec.com.bc.usuarios.vo.UserResponseVo;
import java.util.List;

public interface IUserService {


    List<UserResponseVo> getUserByFirstName(String firstName);

    List<UserResponseVo> getAllUsers();
}
