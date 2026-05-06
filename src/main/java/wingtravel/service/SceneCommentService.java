package wingtravel.service;

import wingtravel.pojo.SceneComment;

import java.util.List;

public interface SceneCommentService {

    // 添加评论
    void addComment(SceneComment sceneComment);

    // 根据景点ID获取评论列表
    List<SceneComment> getCommentsBySceneId(Integer sceneId);

    // 删除评论
    void deleteComment(Integer uid);
}