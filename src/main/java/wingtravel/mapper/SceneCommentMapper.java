package wingtravel.mapper;

import org.apache.ibatis.annotations.*;
import wingtravel.pojo.SceneComment;

import java.util.List;

@Mapper
public interface SceneCommentMapper {

    // 添加评论
    @Insert("INSERT INTO scenecomment (scene_id, uid, scene_comment, create_time) VALUES (#{sceneId}, #{uid}, #{sceneComment}, NOW())")
    void addComment(SceneComment sceneComment);

    // 根据景点ID获取评论列表
    @Select("SELECT sc.sc_id, sc.scene_id, sc.uid, sc.scene_comment, sc.create_time, u.username, u.avatar " +
            "FROM scenecomment sc " +
            "LEFT JOIN user u ON sc.uid = u.uid " +
            "WHERE sc.scene_id = #{sceneId} " +
            "ORDER BY sc.create_time DESC")
    List<SceneComment> getCommentsBySceneId(Integer sceneId);

    // 根据评论ID删除评论
    @Delete("DELETE FROM scenecomment WHERE uid = #{uid}")
    void deleteCommentById(Integer uid);
}