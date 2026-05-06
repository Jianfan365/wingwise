package wingtravel.mapper;

import org.apache.ibatis.annotations.*;
import wingtravel.pojo.HotelComment;

import java.util.List;

@Mapper
public interface HotelCommentMapper {

    // 添加评论
    @Insert("INSERT INTO hotelcomment (hotel_id, uid, hotel_comment, create_time) VALUES (#{hotelId}, #{uid}, #{hotelComment}, NOW())")
    void addComment(HotelComment hotelComment);

    // 根据酒店ID获取评论列表
    @Select("SELECT hc.hc_id, hc.hotel_id, hc.uid, hc.hotel_comment, hc.create_time, u.username, u.avatar " +
            "FROM hotelcomment hc " +
            "LEFT JOIN user u ON hc.uid = u.uid " +
            "WHERE hc.hotel_id = #{hotelId} " +
            "ORDER BY hc.create_time DESC")
    List<HotelComment> getCommentsByHotelId(Integer hotelId);

    // 根据评论ID删除评论
    @Delete("DELETE FROM hotelcomment WHERE uid = #{uid}")
    void deleteCommentById(Integer uid);
}