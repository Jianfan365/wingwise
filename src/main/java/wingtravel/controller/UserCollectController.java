package wingtravel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import wingtravel.pojo.AgeStats;
import wingtravel.pojo.Collect;
import wingtravel.pojo.GenderStats;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.Result;
import wingtravel.service.UserCollectService;
import wingtravel.utils.ThreadLocalUtil;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user/favorite")
@CrossOrigin
public class UserCollectController {
    
    @Autowired
    private UserCollectService userCollectService;
    
    // 添加收藏
    @PostMapping("/add")
    public Result addCollect(@RequestParam Integer uid ,@RequestParam Integer sceneId) {
        
        System.out.println("uid: " + uid + ", sceneId: " + sceneId);
        
        // 调用服务添加收藏
        userCollectService.addCollect(uid,sceneId);
        
        return Result.success();
    }
    
    // 取消收藏
    @DeleteMapping("/cancel")
    public Result cancelCollect(@RequestParam Integer collectId) {
        
        // 调用服务取消收藏
        boolean result = userCollectService.cancelCollect(collectId); 
        if (result) {
            return Result.success();
        } else {
            return Result.error("取消收藏失败");
        }
    }

    @DeleteMapping("/allcancel")
    public Result cancelAllCollect(@RequestParam Integer uid) {
        
        // 调用服务取消收藏
        boolean result = userCollectService.cancelAllCollect(uid); 
        if (result) {
            return Result.success();
        } else {
            return Result.error("删除该用户所有收藏失败");
        }
    }
    
    // 检查是否已收藏某个景点
    @GetMapping("/check")
    public Result<Boolean> checkCollect(@RequestParam Integer uid ,@RequestParam Integer sceneId) {
        // 调用服务检查是否已收藏
        boolean result = userCollectService.checkCollect(sceneId, uid);
        
        return Result.success(result);
    }
    
    // 获取用户收藏列表
    @GetMapping("/list")
    public Result<PageBean<Collect>> getCollectList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String sceneName) {
        
        // 从ThreadLocal中获取用户信息
        Map<String, Object> claims = ThreadLocalUtil.get();
        Integer uid = (Integer) claims.get("uid");
        
        // 调用服务获取收藏列表
        PageBean<Collect> pageBean = userCollectService.getCollectListByUserId(pageNum, pageSize, uid, sceneName);
        
        return Result.success(pageBean);
    }

    //根据用户ID和景点id获取收藏列表
    @GetMapping("/getCollectId")
    public Result<Collect> getCollectListByUserIdAndSceneId(@RequestParam Integer uid, @RequestParam Integer sceneId) {
        Collect collect = userCollectService.getCollectListByUserIdAndSceneId(uid, sceneId);
        return Result.success(collect);
    }
    
    // 获取收藏特定景点的用户性别统计
    @GetMapping("/genderStats")
    public Result<List<GenderStats>> getCollectUserGenderStats(@RequestParam Integer sceneId) {
        List<GenderStats> stats = userCollectService.getCollectUserGenderStats(sceneId);
        return Result.success(stats);
    }
    
    // 获取收藏特定景点的用户年龄统计
    @GetMapping("/ageStats")
    public Result<List<AgeStats>> getCollectUserAgeStats(@RequestParam Integer sceneId) {
        List<AgeStats> stats = userCollectService.getCollectUserAgeStats(sceneId);
        return Result.success(stats);
    }
}