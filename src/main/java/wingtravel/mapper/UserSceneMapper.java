package wingtravel.mapper;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.*;
import wingtravel.pojo.Scene;

import java.util.List;

@Mapper
public interface UserSceneMapper {

    //分页查询国内景点
    Page<Scene> GetInnerPage(Integer pageNum, Integer pageSize, String sceneName);

    //分页查询国外景点
    Page<Scene> GetOuterPage(Integer pageNum, Integer pageSize, String sceneName);

    //获取景点详细信息
    @Select("select * from scene where scene_name=#{sceneName} and category_id=#{categoryId}")
    Scene GetSceneDetail(String sceneName, Integer categoryId);

    //新增景点
    @Insert("insert into scene (scene_name,scene_place,scene_info,scene_img,category_id,hot,create_time,update_time) values (#{sceneName},#{scenePlace},#{sceneInfo},#{sceneImg},#{categoryId},0,#{createTime},#{updateTime})")
    void addScene(Scene scene);

    //更新景点信息
    @Update("update scene set scene_place=#{scenePlace},scene_info=#{sceneInfo},scene_img=#{sceneImg},category_id=#{categoryId},hot=#{hot},update_time=now() where scene_name=#{sceneName}")
    void update(Scene scene);

    //删除景点
    @Delete("delete from scene where scene_id=#{sceneId}")
    void delete(Integer sceneId);

    //根据id查找景区名称
    @Select("select scene_name from scene where scene_id=#{sceneId}")
    String GetSceneNameById(Integer sceneId);

    //查询所有的景区名称
    @Select("select scene_name from scene ")
    List<String> GetAllScene();

    //根据景点名查询id
    @Select("select scene_id from scene where scene_name = #{sceneName}")
    Integer GetSceneIdByName(String sceneName);

    //根据酒店位置获取推荐景点
    @Select("select * from scene where scene_place like CONCAT('%', #{place}, '%') limit 5")
    List<Scene> getScenesByPlace(String place);
    
    // 获取热度前三的景点
    @Select("select * from scene where hot > 0 order by hot desc limit 3")
    List<Scene> getTop3HotScenes();


    //点赞攻略
    @Update("update scene set hot=hot+1 where scene_id=#{sceneId}")
    void ClickScene(Integer sceneId);

    //取消点赞攻略
    @Update("update scene set hot=hot-1 where scene_id=#{sceneId}")
    void CancelClickScene(Integer sceneId);

    //查询是否点赞
    @Select("select count(*) from scene_like where scene_id=#{sceneId} and uid=#{uid}")
    Integer checkLike(Integer sceneId, Integer uid);
    
    //添加点赞记录
    @Insert("INSERT INTO scene_like (scene_id, uid, create_time) VALUES (#{sceneId}, #{uid}, NOW())")
    void addLike(Integer sceneId, Integer uid);
    
    //删除点赞记录
    @Delete("DELETE FROM scene_like WHERE scene_id=#{sceneId} AND uid=#{uid}")
    void deleteLike(Integer sceneId, Integer uid);

}
