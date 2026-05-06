package wingtravel.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.URL;
import wingtravel.annotation.Status;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class User {
    //用户id
    private Integer uid;
    //用户名
    @NotNull
    private String username;
    //用户密码
    private String password;
    //用户电话
    private String phone;
    //用户性别
    private String sex;
    //用户年龄
    private Integer age;
    //用户状态权限
    @Status
    private  Integer status;
    //创建时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    //更新时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
    //用户头像
    @URL
    private String avatar;

}
