package wingtravel.service;

import wingtravel.pojo.PageBean;
import wingtravel.pojo.Strategy;

public interface AdminStrategyService {
     Strategy GetStrategyDetail(String strategyName);

    PageBean<Strategy> GetStrategyPage(Integer pageNum, Integer pageSize, String strategyName);

    void addStrategy(Strategy strategy);

    void update(Strategy strategy);

    void delete(String strategyName);

    void deleteByUid(Integer uid);
}
