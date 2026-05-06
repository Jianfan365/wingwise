package wingtravel.service;

import wingtravel.pojo.PageBean;
import wingtravel.pojo.Scene;

import java.util.List;

public interface SceneService {

    //获取国内景点信息
    List<Scene> GetInnerScene();

    //获取国外景点信息
    List<Scene> GetOuterScene();

    //获取国内分页列表
    PageBean<Scene> GetInnerPage(Integer pageNum, Integer pageSize, String sceneName);

    //获取国外分页列表
    PageBean<Scene> GetOuterPage(Integer pageNum, Integer pageSize, String sceneName);

    //根据景区名获取详细信息
    Scene detail(String sceneName);

    //获取热度前三的景点
    List<Scene> GetHotScene();
}
