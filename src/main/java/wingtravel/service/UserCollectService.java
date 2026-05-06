package wingtravel.service;

import wingtravel.pojo.Collect;
import wingtravel.pojo.GenderStats;
import wingtravel.pojo.AgeStats;
import wingtravel.pojo.PageBean;

import java.util.List;

public interface UserCollectService {
    
    // 添加收藏
    void addCollect(Integer uid, Integer sceneId);
    
    // 取消收藏
    boolean cancelCollect(Integer collectId);

    // 取消用户所有收藏
    boolean cancelAllCollect(Integer uid);
    
    // 检查是否已收藏某个景点
    boolean checkCollect(Integer sceneId, Integer uid);
    
    // 获取用户收藏列表（分页）
    PageBean<Collect> getCollectListByUserId(Integer pageNum, Integer pageSize, Integer uid, String sceneName);

    // 根据用户ID和景点ID获取收藏记录
    Collect getCollectListByUserIdAndSceneId(Integer userId, Integer sceneId);
    
    // 获取收藏特定景点的用户性别统计
    List<GenderStats> getCollectUserGenderStats(Integer sceneId);
    
    // 获取收藏特定景点的用户年龄统计
    List<AgeStats> getCollectUserAgeStats(Integer sceneId);
}