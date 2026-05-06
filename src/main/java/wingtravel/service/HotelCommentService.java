package wingtravel.service;

import wingtravel.pojo.HotelComment;

import java.util.List;

public interface HotelCommentService {

    // 添加评论
    void addComment(HotelComment hotelComment);

    // 根据酒店ID获取评论列表
    List<HotelComment> getCommentsByHotelId(Integer hotelId);

    // 删除评论
    void deleteComment(Integer uid);
}   