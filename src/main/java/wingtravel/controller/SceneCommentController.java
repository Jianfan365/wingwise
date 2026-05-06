package wingtravel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import wingtravel.pojo.Result;
import wingtravel.pojo.SceneComment;
import wingtravel.service.SceneCommentService;
import wingtravel.utils.ThreadLocalUtil;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/scene/comment")
@Validated
@CrossOrigin
public class SceneCommentController {

    @Autowired
    private SceneCommentService sceneCommentService;

    // 添加评论
    @PostMapping("/add")
    public Result addComment(@RequestBody @Validated SceneComment sceneComment) {
        // 从ThreadLocal中获取用户信息
        Map<String, Object> claims = ThreadLocalUtil.get();
        Integer uid = (Integer) claims.get("uid");
        
        // 设置用户ID
        sceneComment.setUid(uid);
        
        sceneCommentService.addComment(sceneComment);
        return Result.success();
    }

    // 根据景点ID获取评论列表
    @GetMapping("/list")
    public Result<List<SceneComment>> getCommentsBySceneId(@RequestParam Integer sceneId) {
        List<SceneComment> comments = sceneCommentService.getCommentsBySceneId(sceneId);
        return Result.success(comments);
    }

    // 删除评论
    @DeleteMapping("/delete")
    public Result deleteComment(@RequestParam Integer uid) {
        sceneCommentService.deleteComment(uid);
        return Result.success();
    }
}