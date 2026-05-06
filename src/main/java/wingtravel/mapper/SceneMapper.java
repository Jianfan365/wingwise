package wingtravel.mapper;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import wingtravel.pojo.Scene;

import java.util.List;

@Mapper
public interface SceneMapper {

    //获取国内景点信息
    @Select("select * from category as c,scene as s where c.category_id = s.category_id " +
            "AND c.category_id = 1")
    List<Scene> GetInnerScene();

    //获取国外景点信息
    @Select("select * from category as c,scene as s where c.category_id = s.category_id " +
            "AND c.category_id = 2")
    List<Scene> GetOuterScene();

    //获取国内分页列表
    Page<Scene> GetInnerPage(Integer pageNum, Integer pageSize, String sceneName);

    //获取国外分页列表
    Page<Scene> GetOuterPage(Integer pageNum, Integer pageSize, String sceneName);

    //根据景区名查询景区详细
    @Select("select * from scene where scene_name = #{sceneName}")
    Scene detail(String sceneName);

    //获取景点热度前三的景点
    @Select("select * from scene order by Hot desc limit 3")
    List<Scene> GetHotScene();
}
