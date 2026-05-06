package wingtravel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.Result;
import wingtravel.pojo.Scene;
import wingtravel.service.SceneService;

import java.util.List;

@RestController
@RequestMapping("/scene")
public class SceneController {

    @Autowired
    private SceneService sceneService;

    //获取景点热度前三的景点
    @GetMapping("/hotScene")
    public Result<List<Scene>> GetHotScene(){
        List<Scene> hotScenes = sceneService.GetHotScene();
        return Result.success(hotScenes);
    }


    //获取国内景点详细信息（待改）
    @GetMapping("/innerScene")
    public Result<List<Scene>> GetInnerScene(){
        List<Scene> innerScenes = sceneService.GetInnerScene();
        return Result.success(innerScenes);
    }

    //获取国外景点详细信息（待改）
    @GetMapping("/outerScene")
    public Result<List<Scene>> GetOuterScene(){
        List<Scene> outerScenes = sceneService.GetOuterScene();
        return Result.success(outerScenes);
    }

    //国内旅游分页查询
    @GetMapping("/innerPage")
    public Result<PageBean<Scene>> GetInnerPage(
          Integer pageNum,
          Integer pageSize,
          @RequestParam(required = false) String sceneName
    ){
        //获取pageBean对象
        PageBean<Scene> pageBean = sceneService.GetInnerPage(pageNum,pageSize,sceneName);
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
        PageBean<Scene> pageBean = sceneService.GetOuterPage(pageNum,pageSize,sceneName);
        return Result.success(pageBean);
    }

    //根据景区名查询景区详细信息
    @GetMapping("/detail")
    public Result<Scene> detail(String sceneName){
        //调用接口
        Scene scene = sceneService.detail(sceneName);
        return Result.success(scene);
    }


}
