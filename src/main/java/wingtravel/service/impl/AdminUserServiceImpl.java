package wingtravel.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wingtravel.mapper.AdminUserMapper;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.User;
import wingtravel.service.AdminUserService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AdminUserServiceImpl implements AdminUserService {

    @Autowired
    private AdminUserMapper adminMapper;

    @Override
    public List<User> GetAllUser() {
        return adminMapper.GetAllUser();
    }

    @Override
    public void update(User user) {
        user.setUpdateTime(LocalDateTime.now());
        adminMapper.update(user);
    }

    @Override
    public void UpdatePwd(String username) {
        adminMapper.updatePwd(username);
    }

    @Override
    public void delete(String username) {
        adminMapper.delete(username);
    }

    @Override
    public User userDetail(String username) {
        return adminMapper.userDetail(username);
    }

    @Override
    public User userSearch(String username) {
        return adminMapper.userSearch(username);
    }

    @Override
    public PageBean<User> GetUserPage(Integer pageNum, Integer pageSize, String username) {

        //创建一个pageBean对象
        PageBean<User> userPageBean = new PageBean<User>();

        //开启分页查询
        PageHelper.startPage(pageNum,pageSize);

        //调用接口
        Page<User> page = adminMapper.GetUserPage(pageNum, pageSize, username);

        userPageBean.setTotal(page.getTotal());
        userPageBean.setItems(page.getResult());
        return userPageBean;
    }

    @Override
    public void addUser(User user) {
        adminMapper.addUser(user);
    }

    @Override
    public String getUserById(Integer uid) {
        return  adminMapper.getUserById(uid);
    }
}
