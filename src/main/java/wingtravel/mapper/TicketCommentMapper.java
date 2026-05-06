package wingtravel.mapper;

import org.apache.ibatis.annotations.*;
import wingtravel.pojo.TicketComment;

import java.util.List;

@Mapper
public interface TicketCommentMapper {

    // 添加评论
    @Insert("INSERT INTO ticketcomment (ticket_id, uid, ticket_comment, create_time) VALUES (#{ticketId}, #{uid}, #{ticketComment}, NOW())")
    void addComment(TicketComment ticketComment);

    // 根据门票ID获取评论列表
    @Select("SELECT tc.tc_id, tc.ticket_id, tc.uid, tc.ticket_comment, tc.create_time, u.username, u.avatar " +
            "FROM ticketcomment tc " +
            "LEFT JOIN user u ON tc.uid = u.uid " +
            "WHERE tc.ticket_id = #{ticketId} " +
            "ORDER BY tc.create_time DESC")
    List<TicketComment> getCommentsByTicketId(Integer ticketId);

    // 根据评论ID删除评论
    @Delete("DELETE FROM ticketcomment WHERE uid = #{uid}")
    void deleteCommentById(Integer uid);
}