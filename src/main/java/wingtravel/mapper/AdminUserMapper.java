package wingtravel.mapper;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.*;
import wingtravel.pojo.User;

import java.util.List;

@Mapper
public interface AdminUserMapper {

    //查找所有用户
    @Select("select * from user")
    List<User> GetAllUser();

    //修改用户信息
    @Update("update user set username=#{username},age=#{age},sex=#{sex},password=#{password},phone=#{phone},avatar=#{avatar},status=#{status},update_time=#{updateTime} where uid = #{uid}")
    void update(User user);

    //重置用户密码
    @Update("update user set password='123456',update_time=now() where username=#{username}")
    void updatePwd(String username);

    //删除用户
    @Delete("delete from user where username=#{username}")
    void delete(String username);

    //查找用户详细信息
    @Select("select * from user where username=#{username}")
    User userDetail(String username);

    //根据用户名查找特定用户
    @Select("select * from user where username = #{username}")
    User userSearch(String username);

    //分页查询用户
    Page<User> GetUserPage(Integer pageNum, Integer pageSize, String username);

    //新增用户
    @Insert("insert into user (username,password,age,sex,phone,status,create_time,update_time) values (#{username},#{password},#{age},#{sex},#{phone},#{status},#{createTime},#{updateTime})")
    void addUser(User user);

    //根据id查询用户名
    @Select("select username from user where uid = #{uid}")
    String getUserById(Integer uid);
}
