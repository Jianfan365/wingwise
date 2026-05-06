package wingtravel.mapper;

import com.github.pagehelper.Page;

import java.util.List;

import org.apache.ibatis.annotations.*;
import wingtravel.pojo.Strategy;

@Mapper
public interface UserStrategyMapper {
    // 分页查询用户自己的攻略
    Page<Strategy> GetStrategyPageByUserId(Integer pageNum, Integer pageSize, String strategyName, Integer uid);

    // 根据攻略名和用户ID查询攻略详情
    @Select("select * from strategy where strategy_name=#{strategyName} and uid=#{uid}")
    Strategy GetStrategyDetailByUserId(String strategyName, Integer uid);

    // 添加攻略
    @Insert("insert into strategy (strategy_name,strategy_place,username,strategy_img,strategy_info,hot,uid,create_time,update_time) values (#{strategyName},#{strategyPlace},#{username},#{strategyImg},#{strategyInfo},0,#{uid},#{createTime},#{updateTime})")
    void addStrategy(Strategy strategy);

    // 更新用户自己的攻略
    @Update("update strategy set strategy_name=#{strategyName},strategy_place=#{strategyPlace},username=#{username},strategy_info=#{strategyInfo},strategy_img=#{strategyImg},update_time=now() where strategy_id=#{strategyId} and uid=#{uid}")
    void updateByUserId(Strategy strategy);

    // 删除用户自己的攻略
    @Delete("delete from strategy where strategy_name=#{strategyName} and uid=#{uid}")
    void deleteByUserId(String strategyName, Integer uid);
    
    // 根据攻略名查询攻略（用于检查攻略是否存在）
    @Select("select * from strategy where strategy_name=#{strategyName}")
    Strategy GetStrategyDetail(String strategyName);
    
    // 根据攻略地点获取攻略列表
    @Select("select * from strategy where strategy_place like CONCAT('%', #{place}, '%') limit 5")
    java.util.List<Strategy> getStrategiesByPlace(String place);

    //获取攻略热度前三
    @Select("select * from strategy order by hot desc limit 3")
    List<Strategy> GetHotStrategy();

    //点赞攻略
    @Update("update strategy set hot=hot+1 where strategy_id=#{strategyId}")
    void ClickStrategy(Integer strategyId);

    //取消点赞攻略
    @Update("update strategy set hot=hot-1 where strategy_id=#{strategyId}")
    void CancelClickStrategy(Integer strategyId);

    //查询是否点赞
    @Select("select count(*) from strategy_like where strategy_id=#{strategyId} and uid=#{uid}")
    Integer checkLike(Integer strategyId, Integer uid);
    
    //添加点赞记录
    @Insert("INSERT INTO strategy_like (strategy_id, uid, create_time) VALUES (#{strategyId}, #{uid}, NOW())")
    void addLike(Integer strategyId, Integer uid);
    
    //删除点赞记录
    @Delete("DELETE FROM strategy_like WHERE strategy_id=#{strategyId} AND uid=#{uid}")
    void deleteLike(Integer strategyId, Integer uid);

    //删除点赞记录
    @Delete("DELETE FROM strategy_like WHERE uid=#{uid}")
    void deleteLikeByUid( Integer uid);

}