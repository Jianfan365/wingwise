package wingtravel.service;

import wingtravel.pojo.PageBean;
import wingtravel.pojo.Scene;

import java.util.List;

public interface UserSceneService {

    //分页查询国内景点
    PageBean<Scene> GetInnerPage(Integer pageNum, Integer pageSize, String sceneName);

    //分页查询国外景点
    PageBean<Scene> GetOuterPage(Integer pageNum, Integer pageSize, String sceneName);

    //获取景点详细信息
    Scene GetSceneDetail(String sceneName, Integer categoryId);

    //新增景点
    void addScene(Scene scene);

    //修改景点信息
    void update(Scene scene);

    //删除景点
    void delete(Integer sceneId);

    //通过id查找景区名
    String GetSceneNameById(Integer sceneId);

    //查询所有景点
    List<String> GetAllScene();

    //根据景点名查询id
    Integer GetSceneIdByName(String sceneName);

    //根据酒店位置获取推荐景点
    java.util.List<Scene> getScenesByPlace(String place);
    
    // 获取热度前三的景点
    java.util.List<Scene> getTop3HotScenes();
}
