package wingtravel.mapper;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.*;
import wingtravel.pojo.Collect;
import wingtravel.pojo.AgeStats;
import wingtravel.pojo.GenderStats;
import java.util.List;

@Mapper
public interface UserCollectMapper {
    
    // 添加收藏
    @Insert("insert into collect (scene_id, uid, create_time) values (#{sceneId}, #{uid}, now())")
    void addCollect(Integer uid, Integer sceneId);
    
    // 取消收藏
    @Delete("delete from collect where collect_id = #{collectId}")
    int cancelCollect(Integer collectId);

    // 取消用户所有收藏
    @Delete("delete from collect where uid = #{uid}")
    int cancelAllCollect(Integer uid);
    
    // 检查是否已收藏某个景点
    @Select("select count(*) from collect where scene_id = #{sceneId} and uid = #{uid}")
    int checkCollect(Integer sceneId, Integer uid);
    
    // 获取用户收藏列表（分页）
    Page<Collect> getCollectListByUserId(Integer uid, String sceneName);

    // 根据用户ID和景点ID获取收藏记录
    @Select("select collect_id from collect where uid = #{uid} and scene_id = #{sceneId}")
    Collect getCollectListByUserIdAndSceneId(Integer uid, Integer sceneId);
    
    // 获取收藏特定景点的用户性别统计
    List<GenderStats> getCollectUserGenderStats(Integer sceneId);
    
    // 获取收藏特定景点的用户年龄统计
    @Select("<script>" +
            "SELECT " +
            "CASE " +
            "WHEN u.age BETWEEN 5 AND 20 THEN '5-20' " +
            "WHEN u.age BETWEEN 21 AND 50 THEN '21-50' " +
            "WHEN u.age BETWEEN 51 AND 70 THEN '51-70' " +
            "WHEN u.age BETWEEN 71 AND 100 THEN '71-100' " +
            "ELSE '未知' " +
            "END as ageRange, " +
            "COUNT(*) as count " +
            "FROM collect c " +
            "JOIN user u ON c.uid = u.uid " +
            "WHERE c.scene_id = #{sceneId} " +
            "AND u.age IS NOT NULL " +
            "GROUP BY " +
            "CASE " +
            "WHEN u.age BETWEEN 5 AND 20 THEN '5-20' " +
            "WHEN u.age BETWEEN 21 AND 50 THEN '21-50' " +
            "WHEN u.age BETWEEN 51 AND 70 THEN '51-70' " +
            "WHEN u.age BETWEEN 71 AND 100 THEN '71-100' " +
            "ELSE '未知' " +
            "END " +
            "ORDER BY " +
            "CASE " +
            "WHEN u.age BETWEEN 5 AND 20 THEN 1 " +
            "WHEN u.age BETWEEN 21 AND 50 THEN 2 " +
            "WHEN u.age BETWEEN 51 AND 70 THEN 3 " +
            "WHEN u.age BETWEEN 71 AND 100 THEN 4 " +
            "ELSE 5 " +
            "END " +
            "</script>")
    List<AgeStats> getCollectUserAgeStats(Integer sceneId);
}