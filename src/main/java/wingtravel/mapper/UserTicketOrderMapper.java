package wingtravel.mapper;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.*;
import wingtravel.pojo.AgeStats;
import wingtravel.pojo.GenderStats;
import wingtravel.pojo.TicketOrder;

import java.util.List;

@Mapper
public interface UserTicketOrderMapper {
    
    // 创建门票订单
    @Insert("insert into ticketorder (ticket_id, uid, order_time, visit_date, quantity, total_price, status, create_time, update_time) " +
            "values (#{ticketId}, #{uid}, #{orderTime}, #{visitDate}, #{quantity}, #{totalPrice}, #{status}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "toId")
    void createTicketOrder(TicketOrder ticketOrder);
    
    // 根据订单ID查询订单详情
    @Select("select tto.*, t.ticket_name, u.username from ticketorder tto " +
            "left join ticket t on tto.ticket_id = t.ticket_id " +
            "left join user u on tto.uid = u.uid " +
            "where tto.to_id = #{toId}")
    TicketOrder getTicketOrderDetail(Integer toId);
    
    // 取消门票订单
    @Update("update ticketorder set status = 2, update_time = now() where to_id = #{toId} and (status = 0 or status = 1)")
    int cancelTicketOrder(Integer toId);
    
    // 查询用户所有门票订单
    @Select({"<script>",
            "select tto.*, t.ticket_name, u.username from ticketorder tto ",
            "left join ticket t on tto.ticket_id = t.ticket_id ",
            "left join user u on tto.uid = u.uid ",
            "<if test=\"uid != null\">where tto.uid = #{uid}</if>",
            "<if test=\"uid == null\">where 1=1</if>",
            "<if test=\"ticketName != null and ticketName != ''\"> and t.ticket_name like CONCAT('%', #{ticketName}, '%')</if>",
            " order by tto.create_time desc",
            "</script>"})
    Page<TicketOrder> getAllTicketOrdersByUserId(Integer uid, String ticketName);
    
    // 获取购买特定门票的用户性别统计
    @Select("<script>" +
            "SELECT " +
            "CASE u.sex " +
            "WHEN 0 THEN 0 " +
            "WHEN 1 THEN 1 " +
            "ELSE 2 " +
            "END as gender, " +
            "COUNT(*) as count " +
            "FROM ticketorder tto " +
            "JOIN user u ON tto.uid = u.uid " +
            "JOIN ticket t ON tto.ticket_id = t.ticket_id " +
            "WHERE t.ticket_id = #{ticketId} " +
            "AND u.sex IS NOT NULL " +
            "GROUP BY u.sex " +
            "ORDER BY u.sex " +
            "</script>")
    List<GenderStats> getTicketOrderUserGenderStats(Integer ticketId);
    
    // 获取购买特定门票的用户年龄统计
    @Select("<script>" +
            "SELECT " +
            "CASE " +
            "WHEN u.age BETWEEN 5 AND 20 THEN '5-20' " +
            "WHEN u.age BETWEEN 21 AND 50 THEN '21-50' " +
            "WHEN u.age BETWEEN 51 AND 70 THEN '51-70' " +
            "WHEN u.age > 70 THEN '71+' " +
            "ELSE '未知' " +
            "END as ageRange, " +
            "COUNT(*) as count " +
            "FROM ticketorder tto " +
            "JOIN user u ON tto.uid = u.uid " +
            "JOIN ticket t ON tto.ticket_id = t.ticket_id " +
            "WHERE t.ticket_id = #{ticketId} " +
            "AND u.age IS NOT NULL " +
            "GROUP BY " +
            "CASE " +
            "WHEN u.age BETWEEN 5 AND 20 THEN '5-20' " +
            "WHEN u.age BETWEEN 21 AND 50 THEN '21-50' " +
            "WHEN u.age BETWEEN 51 AND 70 THEN '51-70' " +
            "WHEN u.age > 70 THEN '71+' " +
            "ELSE '未知' " +
            "END " +
            "ORDER BY " +
            "CASE " +
            "WHEN u.age BETWEEN 5 AND 20 THEN 1 " +
            "WHEN u.age BETWEEN 21 AND 50 THEN 2 " +
            "WHEN u.age BETWEEN 51 AND 70 THEN 3 " +
            "WHEN u.age > 70 THEN 4 " +
            "ELSE 5 " +
            "END " +
            "</script>")
    List<AgeStats> getTicketOrderUserAgeStats(Integer ticketId);
    
    // 支付门票订单
    @Update("update ticketorder set status = 0, update_time = now() where to_id = #{toId} and status = 1")
    int payTicketOrder(Integer toId);
    
    // 删除门票订单
    @Delete("delete from ticketorder where to_id = #{toId}")
    int deleteTicketOrder(Integer toId);

    // 删除门票订单
    @Delete("delete from ticketorder where uid = #{uid}")
    int deleteTicketOrderByUid(Integer uid);
}