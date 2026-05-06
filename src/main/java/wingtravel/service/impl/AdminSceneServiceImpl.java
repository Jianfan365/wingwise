package wingtravel.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wingtravel.mapper.AdminSceneMapper;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.Scene;
import wingtravel.service.AdminSceneService;

import java.util.List;

@Service
public class AdminSceneServiceImpl implements AdminSceneService {

    @Autowired
    private AdminSceneMapper adminSceneMapper;

    @Override
    public PageBean<Scene> GetInnerPage(Integer pageNum, Integer pageSize, String sceneName) {
        //创建一个pageBean对象
        PageBean<Scene> scenePageBean = new PageBean<Scene>();

        //开启分页查询
        PageHelper.startPage(pageNum,pageSize);

        //调用接口
        Page<Scene> page = adminSceneMapper.GetInnerPage(pageNum, pageSize, sceneName);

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
        Page<Scene> page = adminSceneMapper.GetOuterPage(pageNum, pageSize, sceneName);

        scenePageBean.setTotal(page.getTotal());
        scenePageBean.setItems(page.getResult());
        return scenePageBean;
    }

    @Override
    public Scene GetSceneDetail(String sceneName, Integer categoryId) {
        Scene sceneDetail = adminSceneMapper.GetSceneDetail(sceneName,categoryId);
//        System.out.println(sceneDetail.getSceneName());
        return sceneDetail;
    }

    @Override
    public void addScene(Scene scene) {
        adminSceneMapper.addScene(scene);
    }

    @Override
    public void update(Scene scene) {
        adminSceneMapper.update(scene);
    }

    @Override
    public void delete(Integer sceneId) {
        adminSceneMapper.delete(sceneId);
    }

    //通过id查找景区名称
    @Override
    public String GetSceneNameById(Integer sceneId) {
        return adminSceneMapper.GetSceneNameById(sceneId);
    }

    @Override
    public List<String> GetAllScene() {
        return adminSceneMapper.GetAllScene();
    }

    @Override
    public Integer GetSceneIdByName(String sceneName) {
        return adminSceneMapper.GetSceneIdByName(sceneName);
    }
}
