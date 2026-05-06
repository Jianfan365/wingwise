package wingtravel.service;

import wingtravel.pojo.TicketComment;

import java.util.List;

public interface TicketCommentService {

    // 添加评论
    void addComment(TicketComment ticketComment);

    // 根据门票ID获取评论列表
    List<TicketComment> getCommentsByTicketId(Integer ticketId);

    // 删除评论
    void deleteComment(Integer uid);
}