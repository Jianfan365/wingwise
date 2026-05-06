package wingtravel.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wingtravel.mapper.UserStrategyMapper;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.Strategy;
import wingtravel.service.UserStrategyService;

@Service
public class UserStrategyServiceImpl implements UserStrategyService {

    @Autowired
    private UserStrategyMapper userStrategyMapper;

    @Override
    public Strategy GetStrategyDetailByUserId(String strategyName, Integer uid) {
        return userStrategyMapper.GetStrategyDetailByUserId(strategyName, uid);
    }

    @Override
    public PageBean<Strategy> GetStrategyPageByUserId(Integer pageNum, Integer pageSize, String strategyName, Integer uid) {
        //创建一个pageBean对象
        PageBean<Strategy> strategyPageBean = new PageBean<Strategy>();

        //开启分页查询
        PageHelper.startPage(pageNum,pageSize);

        //调用接口
        Page<Strategy> page = userStrategyMapper.GetStrategyPageByUserId(pageNum, pageSize, strategyName, uid);

        strategyPageBean.setTotal(page.getTotal());
        strategyPageBean.setItems(page.getResult());
        return strategyPageBean;
    }

    @Override
    public void addStrategy(Strategy strategy) {
        userStrategyMapper.addStrategy(strategy);
    }

    @Override
    public void updateByUserId(Strategy strategy) {
        userStrategyMapper.updateByUserId(strategy);
    }

    @Override
    public void deleteByUserId(String strategyName, Integer uid) {
        userStrategyMapper.deleteByUserId(strategyName, uid);
    }
    
    @Override
    public Strategy GetStrategyDetail(String strategyName) {
        return userStrategyMapper.GetStrategyDetail(strategyName);
    }
    
    @Override
    public java.util.List<Strategy> getStrategiesByPlace(String place) {
        return userStrategyMapper.getStrategiesByPlace(place);
    }

    @Override
    public List<Strategy> GetHotStrategy() {
        return userStrategyMapper.GetHotStrategy();
    }

    @Override
    public void ClickStrategy(Integer strategyId) {
        // 这里可以保持原有逻辑，或根据需求调整
        userStrategyMapper.ClickStrategy(strategyId);
    }

    @Override
    public void CancelClickStrategy(Integer strategyId) {
       userStrategyMapper.CancelClickStrategy(strategyId);
    }
    
    @Override
    public void ClickStrategyWithUser(Integer strategyId, Integer uid) {
        // 检查是否已点赞
        if (!checkLike(strategyId, uid)) {
            // 如果未点赞，则添加点赞记录
            addLike(strategyId, uid);
            // 同时更新策略热度
            userStrategyMapper.ClickStrategy(strategyId);
        }
    }
    
    @Override
    public void CancelClickStrategyWithUser(Integer strategyId, Integer uid) {
        // 检查是否已点赞
        if (checkLike(strategyId, uid)) {
            // 如果已点赞，则删除点赞记录
            deleteLike(strategyId, uid);
            // 同时更新策略热度
            userStrategyMapper.CancelClickStrategy(strategyId);
        }
    }

    @Override
    public Boolean checkLike(Integer strategyId, Integer uid) {
         Integer count = userStrategyMapper.checkLike(strategyId, uid);
         return count != null && count > 0;
    }

    @Override
    public void addLike(Integer strategyId, Integer uid) {
        userStrategyMapper.addLike(strategyId, uid);
    }

    @Override
    public void deleteLike(Integer strategyId, Integer uid) {
        userStrategyMapper.deleteLike(strategyId, uid);
    }

    @Override
    public void deleteLikeByUid(Integer uid) {
        userStrategyMapper.deleteLikeByUid(uid);
    }
}