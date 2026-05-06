package wingtravel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.Result;
import wingtravel.pojo.Strategy;
import wingtravel.service.UserStrategyService;
import wingtravel.utils.ThreadLocalUtil;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user/strategy")
@Validated
@CrossOrigin
public class UserStrategyController {

    @Autowired
    private UserStrategyService userStrategyService;

    @GetMapping("/checkLike")
    public Result<Boolean> checkLike(Integer strategyId){
        try{
        // 从ThreadLocal中获取用户信息
        Map<String, Object> claims = ThreadLocalUtil.get();
        Integer uid = (Integer) claims.get("uid");
        
        if (uid == null) {
            return Result.success(false); // 用户未登录则默认未点赞
        }
        
        Boolean isLike = userStrategyService.checkLike(strategyId, uid);
        return Result.success(isLike);
        }catch (Exception e){
            return Result.error("检查失败");
        } 
    }

    @PutMapping("/ClickStrategy")
    public Result ClickStrategy(Integer strategyId){
        try{
        // 从ThreadLocal中获取用户信息
        Map<String, Object> claims = ThreadLocalUtil.get();
        Integer uid = (Integer) claims.get("uid");
        
        if (uid == null) {
            return Result.error("用户未登录");
        }
        
        userStrategyService.ClickStrategyWithUser(strategyId, uid);
        return Result.success("点赞成功");
        }catch (Exception e){
            return Result.error("点赞失败");
        } 
    }


    @DeleteMapping("/deleteLikeByUid")
    public Result deleteLikeByUid(Integer uid){
        try{
            userStrategyService.deleteLikeByUid(uid);
            return Result.success("删除成功");
        }catch (Exception e){
            return Result.error("删除失败");
        }
        
    }

    @PutMapping("/CancelClickStrategy")
    public Result CancelClickStrategy(Integer strategyId){
        try{
        // 从ThreadLocal中获取用户信息
        Map<String, Object> claims = ThreadLocalUtil.get();
        Integer uid = (Integer) claims.get("uid");
        
        if (uid == null) {
            return Result.error("用户未登录");
        }
        
        userStrategyService.CancelClickStrategyWithUser(strategyId, uid);
        return Result.success("取消点赞成功");
        }catch (Exception e){
            return Result.error("取消点赞失败");
        } 
    }


    @GetMapping("/HotStrategy")
    public Result<List<Strategy>> GetHotStrategy() {
        List<Strategy> hotStrategy = userStrategyService.GetHotStrategy();
        return Result.success(hotStrategy);
    }

    // 攻略分页查询（只查询用户自己的攻略）
    @GetMapping("/strategyPage")
    public Result<PageBean<Strategy>> GetStrategyPage(
            Integer pageNum,
            Integer pageSize,
            @RequestParam(required = false) String strategyName) {
        // 从ThreadLocal中获取用户信息
        Map<String, Object> claims = ThreadLocalUtil.get();
        Integer uid = (Integer) claims.get("uid");

        // 获取pageBean对象
        PageBean<Strategy> pageBean = userStrategyService.GetStrategyPageByUserId(pageNum, pageSize, strategyName, uid);
        return Result.success(pageBean);
    }

    // 查看攻略详细信息（只能查看自己的攻略）
    @GetMapping("/strategyDetail")
    public Result GetStrategyDetail(String strategyName) {
        // 从ThreadLocal中获取用户信息
        Map<String, Object> claims = ThreadLocalUtil.get();
        Integer uid = (Integer) claims.get("uid");

        Strategy strategy = userStrategyService.GetStrategyDetailByUserId(strategyName, uid);
        return Result.success(strategy);
    }

    // 添加攻略
    @PostMapping("/addStrategy")
    public Result addStrategy(@RequestBody @Validated Strategy strategy) {
        // 从ThreadLocal中获取用户信息
        Map<String, Object> claims = ThreadLocalUtil.get();
        Integer uid = (Integer) claims.get("uid");

        // 设置用户ID
        strategy.setUid(uid);

        String strategyName = strategy.getStrategyName();

        Strategy strategyDetail = userStrategyService.GetStrategyDetail(strategyName);
        if (strategyDetail == null) {
            // 设置更新和创建时间
            strategy.setCreateTime(LocalDateTime.now());
            strategy.setUpdateTime(LocalDateTime.now());
            userStrategyService.addStrategy(strategy);
            return Result.success();
        } else
            return Result.error("攻略已存在");
    }

    // 修改攻略信息（只能修改自己的攻略）
    @PutMapping("/update")
    public Result update(@RequestBody @Validated Strategy strategy) {
        // 从ThreadLocal中获取用户信息
        Map<String, Object> claims = ThreadLocalUtil.get();
        Integer uid = (Integer) claims.get("uid");

        // 设置用户ID
        strategy.setUid(uid);

        userStrategyService.updateByUserId(strategy);
        return Result.success();
    }

    // 删除攻略（只能删除自己的攻略）
    @DeleteMapping("/delete")
    public Result delete(String strategyName) {
        // 从ThreadLocal中获取用户信息
        Map<String, Object> claims = ThreadLocalUtil.get();
        Integer uid = (Integer) claims.get("uid");

        userStrategyService.deleteByUserId(strategyName, uid);
        return Result.success();
    }

}