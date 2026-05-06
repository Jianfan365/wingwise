package wingtravel.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wingtravel.mapper.SceneCommentMapper;
import wingtravel.pojo.SceneComment;
import wingtravel.service.SceneCommentService;

import java.util.List;

@Service
public class SceneCommentServiceImpl implements SceneCommentService {

    @Autowired
    private SceneCommentMapper sceneCommentMapper;

    @Override
    public void addComment(SceneComment sceneComment) {
        sceneCommentMapper.addComment(sceneComment);
    }

    @Override
    public List<SceneComment> getCommentsBySceneId(Integer sceneId) {
        return sceneCommentMapper.getCommentsBySceneId(sceneId);
    }

    @Override
    public void deleteComment(Integer uid) {
        sceneCommentMapper.deleteCommentById(uid);
    }
}