package wingtravel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import wingtravel.pojo.HotelComment;
import wingtravel.pojo.Result;
import wingtravel.service.HotelCommentService;
import wingtravel.utils.ThreadLocalUtil;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/hotel/comment")
@Validated
@CrossOrigin
public class HotelCommentController {

    @Autowired
    private HotelCommentService hotelCommentService;

    // 添加评论
    @PostMapping("/add")
    public Result addComment(@RequestBody @Validated HotelComment hotelComment) {
        // 从ThreadLocal中获取用户信息
        Map<String, Object> claims = ThreadLocalUtil.get();
        Integer uid = (Integer) claims.get("uid");
        
        // 设置用户ID
        hotelComment.setUid(uid);
        
        hotelCommentService.addComment(hotelComment);
        return Result.success();
    }

    // 根据酒店ID获取评论列表
    @GetMapping("/list")
    public Result<List<HotelComment>> getCommentsByHotelId(@RequestParam Integer hotelId) {
        List<HotelComment> comments = hotelCommentService.getCommentsByHotelId(hotelId);
        return Result.success(comments);
    }

    // 删除评论
    @DeleteMapping("/delete")
    public Result deleteComment(@RequestParam Integer uid) {
        // 这里可以添加权限检查，确保只有评论者或管理员可以删除评论
        hotelCommentService.deleteComment(uid);
        return Result.success();
    }
}