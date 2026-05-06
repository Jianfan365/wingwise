package wingtravel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import wingtravel.pojo.Result;
import wingtravel.pojo.TicketComment;
import wingtravel.service.TicketCommentService;
import wingtravel.utils.ThreadLocalUtil;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/ticket/comment")
@Validated
@CrossOrigin
public class TicketCommentController {

    @Autowired
    private TicketCommentService ticketCommentService;

    // 添加评论
    @PostMapping("/add")
    public Result addComment(@RequestBody @Validated TicketComment ticketComment) {
        // 从ThreadLocal中获取用户信息
        Map<String, Object> claims = ThreadLocalUtil.get();
        Integer uid = (Integer) claims.get("uid");
        
        // 设置用户ID
        ticketComment.setUid(uid);
        
        ticketCommentService.addComment(ticketComment);
        return Result.success();
    }

    // 根据门票ID获取评论列表
    @GetMapping("/list")
    public Result<List<TicketComment>> getCommentsByTicketId(@RequestParam Integer ticketId) {
        List<TicketComment> comments = ticketCommentService.getCommentsByTicketId(ticketId);
        return Result.success(comments);
    }

    // 删除评论
    @DeleteMapping("/delete")
    public Result deleteComment(@RequestParam Integer uid) {
        ticketCommentService.deleteComment(uid);
        return Result.success();
    }
}