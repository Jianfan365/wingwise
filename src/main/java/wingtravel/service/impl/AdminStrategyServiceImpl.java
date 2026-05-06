package wingtravel.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wingtravel.mapper.AdminStrategyMapper;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.Strategy;
import wingtravel.service.AdminStrategyService;

@Service
public class AdminStrategyServiceImpl implements AdminStrategyService {

    @Autowired
    private AdminStrategyMapper adminStrategyMapper;

    @Override
    public Strategy GetStrategyDetail(String strategyName) {
        return adminStrategyMapper.GetStrategyDetail(strategyName);
    }

    @Override
    public PageBean<Strategy> GetStrategyPage(Integer pageNum, Integer pageSize, String strategyName) {
        //创建一个pageBean对象
        PageBean<Strategy> strategyPageBean = new PageBean<Strategy>();

        //开启分页查询
        PageHelper.startPage(pageNum,pageSize);

        //调用接口
        Page<Strategy> page = adminStrategyMapper.GetStrategyPage(pageNum, pageSize, strategyName);

        strategyPageBean.setTotal(page.getTotal());
        strategyPageBean.setItems(page.getResult());
        return strategyPageBean;
    }

    @Override
    public void addStrategy(Strategy strategy) {
          adminStrategyMapper.addStrategy(strategy);
    }

    @Override
    public void update(Strategy strategy) {
         adminStrategyMapper.update(strategy);
    }

    @Override
    public void delete(String strategyName) {
        adminStrategyMapper.delete(strategyName);
    }

     @Override
    public void deleteByUid(Integer uid) {
        adminStrategyMapper.deleteByUid(uid);
    }
}
