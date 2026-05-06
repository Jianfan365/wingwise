package wingtravel.service;

import wingtravel.pojo.PageBean;
import wingtravel.pojo.User;

import java.util.List;

public interface AdminUserService {
    //查找所有用户
    List<User> GetAllUser();

    //修改用户信息
    void update(User user);

    //重置用户密码
    void UpdatePwd(String username);

    //删除用户
    void delete(String username);

    //查询用户详细信息
    User userDetail(String username);

    //根据用户名查找用户
    User userSearch(String username);

    //分页查询用户
    PageBean<User> GetUserPage(Integer pageNum, Integer pageSize, String username);

    //新增用户
    void addUser(User user);

    //根据用户id查询用户名
    String getUserById(Integer uid);
}
