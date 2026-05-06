package wingtravel.service;

import java.util.List;

import wingtravel.pojo.PageBean;
import wingtravel.pojo.Strategy;

public interface UserStrategyService {
    // 根据攻略名和用户ID获取攻略详情
    Strategy GetStrategyDetailByUserId(String strategyName, Integer uid);

    // 分页查询用户自己的攻略
    PageBean<Strategy> GetStrategyPageByUserId(Integer pageNum, Integer pageSize, String strategyName, Integer uid);

    // 添加攻略
    void addStrategy(Strategy strategy);

    // 更新用户自己的攻略
    void updateByUserId(Strategy strategy);

    // 删除用户自己的攻略
    void deleteByUserId(String strategyName, Integer uid);
    
    // 根据攻略名查询攻略（用于检查攻略是否存在）
    Strategy GetStrategyDetail(String strategyName);
    
    // 根据攻略地点获取攻略列表
    java.util.List<Strategy> getStrategiesByPlace(String place);

    //获取攻略热度前三
    List<Strategy> GetHotStrategy();

    //点赞攻略
    void ClickStrategy(Integer strategyId);

    //取消点赞攻略
    void CancelClickStrategy(Integer strategyId);

    //检查是否已经点赞
    Boolean checkLike(Integer strategyId, Integer uid);
    
    //添加点赞记录
    void addLike(Integer strategyId, Integer uid);
    
    //删除点赞记录
    void deleteLike(Integer strategyId, Integer uid);

    //删除点赞记录
    void deleteLikeByUid(Integer uid);
    
    //带用户信息的点赞方法
    void ClickStrategyWithUser(Integer strategyId, Integer uid);
    
    //带用户信息的取消点赞方法
    void CancelClickStrategyWithUser(Integer strategyId, Integer uid);
}