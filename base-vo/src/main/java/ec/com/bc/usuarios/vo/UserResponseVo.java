package ec.com.bc.usuarios.vo;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseVo {
    private String id;
    private Integer firstName;
    private Integer lastName;
    private Date createdAt;
}
