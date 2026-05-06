package wingtravel.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wingtravel.mapper.UserMapper;
import wingtravel.pojo.User;
import wingtravel.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;


    @Override
    public void register(String username, String password,Integer status) {

       userMapper.register(username,password,status);

    }

    @Override
    public User GetByUsername(String username) {
        return userMapper.GetByUsername(username);
    }
    
    @Override
    public void UpdateUserInfo(User user) {
        userMapper.updateUserInfo(user);
    }
    
    @Override
    public User GetUserById(Integer uid) {
        return userMapper.GetUserById(uid);
    }

    @Override
    public void UpdatePassword(String newPassword, String username) {
        userMapper.updatePassword(newPassword,username);
    }
}