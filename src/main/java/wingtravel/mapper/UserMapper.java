package wingtravel.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import wingtravel.pojo.User;

@Mapper
public interface UserMapper {

    //注册用户
    @Insert("insert into user (username,password,status) values (#{username},#{password},#{status})")
    void register(String username, String password,Integer status);

    //根据username查询用户
    @Select("select * from user where username = #{username}")
    User GetByUsername(String username);

    //根据username修改用户密码
    @Update("update user set password = #{newPassword} where username = #{username}")
    void updatePassword(String newPassword,String username);
    
    //更新用户信息
    @Update("update user set age=#{age},sex=#{sex},phone=#{phone},password=#{password},avatar=#{avatar},update_time=now() where uid=#{uid}")
    void updateUserInfo(User user);
    
    //根据用户ID查询用户
    @Select("select * from user where uid = #{uid}")
    User GetUserById(Integer uid);
}