package wingtravel.service;

import wingtravel.pojo.User;

public interface UserService {

    //注册用户
    void register(String username, String password,Integer status);

    //查询用户
    User GetByUsername(String username);

    //修改用户密码
    void UpdatePassword(String newPassword,String username);
    
    //更新用户信息
    void UpdateUserInfo(User user);
    
    //根据用户ID查询用户
    User GetUserById(Integer uid);
}