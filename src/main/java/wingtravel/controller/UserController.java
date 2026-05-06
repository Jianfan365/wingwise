package wingtravel.controller;

import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import wingtravel.pojo.Result;
import wingtravel.pojo.User;
import wingtravel.service.UserService;
import wingtravel.utils.JwtUtil;
import wingtravel.utils.ThreadLocalUtil;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
@Validated
@CrossOrigin
public class UserController {

    @Autowired
    private UserService userService;

    //注册
    @PostMapping("/register")
    public Result register(@Pattern(regexp = "^\\S{5,16}$") String username, @Pattern(regexp = "^\\S{5,16}$") String password, String status){
        //首先判断该用户是否注册过
        //利用username查询用户是否存在
        User user = userService.GetByUsername(username);
        //如果没有注册，则调用接口
        if (user == null){
            //如果选择管理员创建则status返回1，为普通用户返回2，为旅行社返回3
            if (status.equals("管理员")) userService.register(username,password,0);
            if (status.equals("普通用户")) userService.register(username,password,1);
            return Result.success();
        }
        //如果注册过返回 失败
        else return Result.error("该用户已存在");
    }

    //登录
    @PostMapping("/login")
    public Result login(@Pattern(regexp = "^\\S{5,16}$")String username,@Pattern(regexp = "^\\S{5,16}$")String password){

        //判断是否存在该用户
        //调用username查询用户
        User user = userService.GetByUsername(username);
        //如果无此用户
        if(user == null){
            return Result.error("用户名或密码不正确");
        }
        //如果存在该用户则判断对应的密码是否正确
        else {
            String userPassword = user.getPassword();
            if (password.equals(userPassword)){
                //设置jwt令牌
                Map<String,Object> claims = new HashMap<>();
                claims.put("uid",user.getUid());
                claims.put("username",user.getUsername());
                //获取token
                String token = JwtUtil.genToken(claims);
                //当密码相匹配时则登录成功
                return Result.success(token);
            }
            //否则不匹配则登录失败
            return Result.error("用户名或密码不正确");
        }
    }

    //找回密码
    @PostMapping("/findPassword")
    public Result findPassword(String username,String newPassword,String rePassword){
        //通过输入的用户名查找用户
        User user = userService.GetByUsername(username);
        //判断用户是否存在
        if(user == null){
            return Result.error("请输入正确的用户名");
        }else{
            //判断输入的密码与确认的密码是否一致
            if(!newPassword.equals(rePassword)){
                return Result.error("请输入两次密码输入不匹配");
            }
            //进行密码的修改
            userService.UpdatePassword(newPassword,username);
            return Result.success();
        }
    }

    //展示用户详细信息接口
    @GetMapping("/userDetail")
    public Result UserDetail(){
        //从线程中获取信息
        Map<String,Object> map = ThreadLocalUtil.get();

        //获取用户名
        String username = (String) map.get("username");

        //通过用户名返回用户信息
        User user = userService.GetByUsername(username);

        //返回用户信息
        return Result.success(user);
    }
    
    //更新用户信息接口
    @PutMapping("/updateUserInfo")
    public Result updateUserInfo(@RequestBody User user){
        //从线程中获取信息
        Map<String,Object> map = ThreadLocalUtil.get();
        
        //获取用户ID
        Integer uid = (Integer) map.get("uid");
        
        //设置用户ID
        user.setUid(uid);
        
        //更新用户信息
        userService.UpdateUserInfo(user);
        
        return Result.success();
    }
    
    // 登出
    @PostMapping("/logout")
    public Result logout(){
        // 在实际应用中，可以在这里实现token黑名单机制
        // 但当前实现中，前端清除token就足够了
        // 这里返回成功表示登出操作完成
        return Result.success("登出成功");
    }
}