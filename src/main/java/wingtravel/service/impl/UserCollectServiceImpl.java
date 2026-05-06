package wingtravel.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wingtravel.mapper.UserCollectMapper;
import wingtravel.pojo.Collect;
import wingtravel.pojo.AgeStats;
import wingtravel.pojo.GenderStats;
import wingtravel.pojo.PageBean;
import wingtravel.service.UserCollectService;

import java.util.List;

@Service
public class UserCollectServiceImpl implements UserCollectService {
    
    @Autowired
    private UserCollectMapper userCollectMapper;
    
    @Override
    public void addCollect(Integer uid, Integer sceneId) {
        userCollectMapper.addCollect(uid, sceneId);
    }
    
    @Override
    public boolean cancelCollect(Integer collectId) {
        int rows = userCollectMapper.cancelCollect(collectId);
        return rows > 0;
    }

    @Override
    public boolean cancelAllCollect(Integer uid) {
        int rows = userCollectMapper.cancelAllCollect(uid);
        return rows >= 0;
    }
    
    @Override
    public boolean checkCollect(Integer sceneId, Integer uid) {
        int count = userCollectMapper.checkCollect(sceneId, uid);
        return count > 0 ? true : false;
    }
    
    @Override
    public PageBean<Collect> getCollectListByUserId(Integer pageNum, Integer pageSize, Integer uid, String sceneName) {
        // 开启分页
        PageHelper.startPage(pageNum, pageSize);
        
        // 调用mapper查询数据
        Page<Collect> page = userCollectMapper.getCollectListByUserId(uid, sceneName);
        
        // 封装PageBean对象
        PageBean<Collect> pageBean = new PageBean<>();
        pageBean.setTotal(page.getTotal());
        pageBean.setItems(page.getResult());
        
        return pageBean;
    }
    
    @Override
    public Collect getCollectListByUserIdAndSceneId(Integer userId, Integer sceneId) {
        return userCollectMapper.getCollectListByUserIdAndSceneId(userId, sceneId);
    }

    @Override
    public List<GenderStats> getCollectUserGenderStats(Integer sceneId) {
        return userCollectMapper.getCollectUserGenderStats(sceneId);
    }
    
    @Override
    public List<AgeStats> getCollectUserAgeStats(Integer sceneId) {
        return userCollectMapper.getCollectUserAgeStats(sceneId);
    }
}