package wingtravel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.Result;
import wingtravel.pojo.User;
import wingtravel.service.AdminUserService;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/admin/user")
@Validated
@CrossOrigin
public class AdminUserController {

    @Autowired
    private AdminUserService adminService;

    //根据用户id查询用户名
    @GetMapping("/getUserById")
    public Result<String> getUserById(Integer uid){
        return Result.success(adminService.getUserById(uid));
    }



    //查找所有用户
    @GetMapping("/allUser")
    public Result allUser(){
        //如果查询结果不为空则返回结果
        List<User> userList = adminService.GetAllUser();
        if (userList != null) return Result.success(userList);
        else return Result.error("暂无用户");
    }

    //用户的分页查询
    @GetMapping("/userPage")
    public Result<PageBean<User>> GetInnerPage(
            Integer pageNum,
            Integer pageSize,
            @RequestParam(required = false) String username
    ){
        //获取pageBean对象
        PageBean<User> pageBean = adminService.GetUserPage(pageNum,pageSize,username);
        return Result.success(pageBean);
    }


    //根据用户名查找用户
    @GetMapping("/userSearch")
    public Result userSearch(String username){
        User user = adminService.userSearch(username);
        if (user != null) return Result.success(user);
        else return Result.error("暂无此用户");
    }

    //查看用户详细信息
    @GetMapping("/userDetail")
    public Result userDetail(String username){
        User user = adminService.userDetail(username);
        return Result.success(user);
    }

    //添加用户
    @PostMapping("/addUser")
    public Result addUser(@RequestBody @Validated User user){

        //首先判断所添加的用户是否已经存在于数据库中
        //如果不存在则添加成功，反之给出提示信息添加失败
        String username = user.getUsername();
//        System.out.println(username);
        User userDetail = adminService.userDetail(username);
        if (userDetail==null){
            //设置更新和创建时间
            user.setCreateTime(LocalDateTime.now());
            user.setUpdateTime(LocalDateTime.now());
            adminService.addUser(user);
            return Result.success();
        }
        else return Result.error("用户已存在");
    }

    //修改用户信息
    @PutMapping("/update")
    public Result update(@RequestBody @Validated User user){
          adminService.update(user);
          return Result.success();
    }

    //重置用户密码
    @PatchMapping("/updatePwd")
    public Result updatePwd(String username){
            //进行密码的修改
            adminService.UpdatePwd(username);
            return Result.success();
    }

    //删除用户
    @DeleteMapping("/delete")
    public Result delete(String username){
        adminService.delete(username);
        return Result.success();
    }
}
