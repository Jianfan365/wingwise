package wingtravel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.Result;
import wingtravel.pojo.Strategy;
import wingtravel.service.AdminStrategyService;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/admin/strategy")
@Validated
@CrossOrigin
public class AdminStrategyController {

    @Autowired
    private AdminStrategyService adminStrategyService;

    //攻略分页查询
    @GetMapping("/strategyPage")
    public Result<PageBean<Strategy>> GetStrategyPage(
            Integer pageNum,
            Integer pageSize,
            @RequestParam(required = false) String strategyName
    ){
        //获取pageBean对象
        PageBean<Strategy> pageBean =adminStrategyService.GetStrategyPage(pageNum,pageSize,strategyName);
        return Result.success(pageBean);
    }

    //查看攻略详细信息
    @GetMapping("/strategyDetail")
    public Result GetstrategyDetail(String strategyName){
        Strategy strategy = adminStrategyService.GetStrategyDetail(strategyName);
        return Result.success(strategy);
    }

    //添加攻略
    @PostMapping("/addStrategy")
    public Result addStrategy(@RequestBody @Validated Strategy strategy){

        String strategyName = strategy.getStrategyName();

        Strategy strategyDetail = adminStrategyService.GetStrategyDetail(strategyName);
        if (strategyDetail==null){
            //设置更新和创建时间
            strategy.setCreateTime(LocalDateTime.now());
            strategy.setUpdateTime(LocalDateTime.now());
            adminStrategyService.addStrategy(strategy);
            return Result.success();
        }
        else return Result.error("攻略已存在");
    }

    //修改攻略信息
    @PutMapping("/update")
    public Result update(@RequestBody @Validated  Strategy strategy){
        adminStrategyService.update(strategy);
        return Result.success();
    }

    //删除攻略
    @DeleteMapping("/delete")
    public Result delete(String strategyName){
        adminStrategyService.delete(strategyName);
        return Result.success();
    }

     //通过uid删除攻略
    @DeleteMapping("/deleteByUid")
    public Result deleteByUid(Integer uid){
        adminStrategyService.deleteByUid(uid);
        return Result.success();
    }
}
