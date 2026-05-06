package wingtravel.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wingtravel.mapper.UserSceneMapper;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.Scene;
import wingtravel.service.UserSceneService;

import java.util.List;

@Service
public class UserSceneServiceImpl implements UserSceneService {

    @Autowired
    private UserSceneMapper userSceneMapper;

    @Override
    public PageBean<Scene> GetInnerPage(Integer pageNum, Integer pageSize, String sceneName) {
        //创建一个pageBean对象
        PageBean<Scene> scenePageBean = new PageBean<Scene>();

        //开启分页查询
        PageHelper.startPage(pageNum,pageSize);

        //调用接口
        Page<Scene> page = userSceneMapper.GetInnerPage(pageNum, pageSize, sceneName);

        scenePageBean.setTotal(page.getTotal());
        scenePageBean.setItems(page.getResult());
        return scenePageBean;
    }

    @Override
    public PageBean<Scene> GetOuterPage(Integer pageNum, Integer pageSize, String sceneName) {
        //创建一个pageBean对象
        PageBean<Scene> scenePageBean = new PageBean<Scene>();

        //开启分页查询
        PageHelper.startPage(pageNum,pageSize);

        //调用接口
        Page<Scene> page = userSceneMapper.GetOuterPage(pageNum, pageSize, sceneName);

        scenePageBean.setTotal(page.getTotal());
        scenePageBean.setItems(page.getResult());
        return scenePageBean;
    }

    @Override
    public Scene GetSceneDetail(String sceneName, Integer categoryId) {
        Scene sceneDetail = userSceneMapper.GetSceneDetail(sceneName,categoryId);
//        System.out.println(sceneDetail.getSceneName());
        return sceneDetail;
    }

    @Override
    public void addScene(Scene scene) {
        userSceneMapper.addScene(scene);
    }

    @Override
    public void update(Scene scene) {
        userSceneMapper.update(scene);
    }

    @Override
    public void delete(Integer sceneId) {
        userSceneMapper.delete(sceneId);
    }

    //通过id查找景区名称
    @Override
    public String GetSceneNameById(Integer sceneId) {
        return userSceneMapper.GetSceneNameById(sceneId);
    }

    @Override
    public List<String> GetAllScene() {
        return userSceneMapper.GetAllScene();
    }

    @Override
    public Integer GetSceneIdByName(String sceneName) {
        return userSceneMapper.GetSceneIdByName(sceneName);
    }

    @Override
    public List<Scene> getScenesByPlace(String place) {
        return userSceneMapper.getScenesByPlace(place);
    }
    
    @Override
    public List<Scene> getTop3HotScenes() {
        return userSceneMapper.getTop3HotScenes();
    }
}
