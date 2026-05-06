package wingtravel.mapper;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.*;
import wingtravel.pojo.Strategy;

@Mapper
public interface AdminStrategyMapper {
    Page<Strategy> GetStrategyPage(Integer pageNum, Integer pageSize, String strategyName);

    @Select("select * from strategy where strategy_name=#{strategyName}")
    Strategy GetStrategyDetail(String strategyName);

    @Insert("insert into strategy (strategy_name,username,strategy_place,strategy_img,strategy_info,hot,uid,create_time,update_time) values (#{strategyName},#{username},#{strategyPlace},#{strategyImg},#{strategyInfo},0,#{uid},#{createTime},#{updateTime})")
    void addStrategy(Strategy strategy);

    @Update("update strategy set strategy_name=#{strategyName} ,strategy_info=#{strategyInfo},strategy_img=#{strategyImg},strategy_place=#{strategyPlace},uid=#{uid},username=#{username},update_time=now() where strategy_id=#{strategyId}")
    void update(Strategy strategy);

    @Delete("delete from strategy where strategy_name=#{strategyName}")
    void delete(String strategyName);

    @Delete("delete from strategy where uid=#{uid}")
    void deleteByUid(Integer uid);
}
