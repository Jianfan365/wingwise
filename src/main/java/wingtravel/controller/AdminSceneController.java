package wingtravel.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.Result;
import wingtravel.pojo.Scene;
import wingtravel.service.AdminSceneService;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/admin/scene")
@Validated
@CrossOrigin
public class AdminSceneController {

    @Autowired
    private AdminSceneService adminSceneService;


    //查询所有的景点
    @GetMapping("/AllSceneList")
    public Result<List<String>> GetAllScene(){
       return Result.success(adminSceneService.GetAllScene());
    }

    //通过景点名查询id
    @GetMapping("/getSceneId")
    public Result<Integer> GetSceneIdByName(String sceneName){
        return Result.success(adminSceneService.GetSceneIdByName(sceneName));
    }

    //通过id查询景点名称
    @GetMapping("/getSceneName")
    public Result<String> GetSceneNameById(Integer sceneId){
        String sceneName =  adminSceneService.GetSceneNameById(sceneId);
        return Result.success(sceneName);
    }

    //国内旅游分页查询
    @GetMapping("/innerPage")
    public Result<PageBean<Scene>> GetInnerPage(
            Integer pageNum,
            Integer pageSize,
            @RequestParam(required = false) String sceneName
    ){
        //获取pageBean对象
        PageBean<Scene> pageBean = adminSceneService.GetInnerPage(pageNum,pageSize,sceneName);
        return Result.success(pageBean);
    }

    //国外旅游分类查询
    @GetMapping("/outerPage")
    public Result<PageBean<Scene>> GetOuterPage(
            Integer pageNum,
            Integer pageSize,
            @RequestParam(required = false) String sceneName
    ){
        //获取pageBean对象
        PageBean<Scene> pageBean = adminSceneService.GetOuterPage(pageNum,pageSize,sceneName);
        return Result.success(pageBean);
    }

    //查看景点详细信息
    @GetMapping("/SceneDetail")
    public Result GetSceneDetail(String sceneName,Integer categoryId){
        Scene scene = adminSceneService.GetSceneDetail(sceneName,categoryId);
        return Result.success(scene);
    }

    //添加景点
    @PostMapping("/addScene")
    public Result addScene(@RequestBody @Validated Scene scene){

        //首先判断所添加的景点是否已经存在于数据库中
        //如果不存在则添加成功，反之给出提示信息添加失败
        String sceneName = scene.getSceneName();
        Integer categoryId = scene.getCategoryId();

        Scene sceneDetail = adminSceneService.GetSceneDetail(sceneName, categoryId);
        if (sceneDetail==null){
            //设置更新和创建时间
            scene.setCreateTime(LocalDateTime.now());
            scene.setUpdateTime(LocalDateTime.now());
            adminSceneService.addScene(scene);
            return Result.success();
        }
        else return Result.error("景点已存在");
    }

    //修改景点信息
    @PutMapping("/update")
    public Result update(@RequestBody @Validated Scene scene){
        adminSceneService.update(scene);
        return Result.success();
    }

    //删除景点
    @DeleteMapping("/delete")
    public Result delete(Integer sceneId){
        adminSceneService.delete(sceneId);
        return Result.success();
    }

}
