package wingtravel.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wingtravel.mapper.SceneMapper;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.Scene;
import wingtravel.service.SceneService;

import java.util.List;

@Service
public class SceneServiceImpl implements SceneService {
    @Autowired
    private SceneMapper sceneMapper;


    @Override
    public List<Scene> GetInnerScene() {
        return sceneMapper.GetInnerScene();
    }

    @Override
    public List<Scene> GetOuterScene() {
        return sceneMapper.GetOuterScene();
    }

    @Override
    public PageBean<Scene> GetInnerPage(Integer pageNum, Integer pageSize, String sceneName) {

        //创建一个pageBean对象
        PageBean<Scene> scenePageBean = new PageBean<Scene>();

        //开启分页查询
        PageHelper.startPage(pageNum,pageSize);

        //调用接口
        Page<Scene> page = sceneMapper.GetInnerPage(pageNum, pageSize, sceneName);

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
        Page<Scene> page = sceneMapper.GetOuterPage(pageNum, pageSize, sceneName);

        scenePageBean.setTotal(page.getTotal());
        scenePageBean.setItems(page.getResult());
        return scenePageBean;
    }

    @Override
    public Scene detail(String sceneName) {
        return sceneMapper.detail(sceneName);
    }

    @Override
    public List<Scene> GetHotScene() {
       return sceneMapper.GetHotScene();
    }
}
