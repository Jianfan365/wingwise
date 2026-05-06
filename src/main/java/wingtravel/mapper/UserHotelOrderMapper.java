package wingtravel.mapper;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.*;
import wingtravel.pojo.AgeStats;
import wingtravel.pojo.GenderStats;
import wingtravel.pojo.HotelOrder;

import java.util.List;

@Mapper
public interface UserHotelOrderMapper {
    
    // 创建酒店订单
    @Insert("insert into hotelorder (hotel_id, uid, order_time, checkin_date, checkout_date, room_count, guest_count, total_price, status, create_time, update_time) " +
            "values (#{hotelId}, #{uid}, #{orderTime}, #{checkinDate}, #{checkoutDate}, #{roomCount}, #{guestCount}, #{totalPrice}, #{status}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "hoId")
    void createHotelOrder(HotelOrder hotelOrder);
    
    // 根据订单ID查询订单详情
    @Select("select ho.*, h.hotel_name, u.username from hotelorder ho " +
            "left join hotel h on ho.hotel_id = h.hotel_id " +
            "left join user u on ho.uid = u.uid " +
            "where ho.ho_id = #{hoId}")
    HotelOrder getHotelOrderDetail(Integer hoId);
    
    // 取消酒店订单
    @Update("update hotelorder set status = 3, update_time = now() where ho_id = #{hoId} and (status = 0 or status = 1)")
    int cancelHotelOrder(Integer hoId);
    
    // 查询用户所有酒店订单
    @Select({"<script>",
            "select ho.*, h.hotel_name, u.username from hotelorder ho ",
            "left join hotel h on ho.hotel_id = h.hotel_id ",
            "left join user u on ho.uid = u.uid ",
            "<if test=\"uid != null\">where ho.uid = #{uid}</if>",
            "<if test=\"uid == null\">where 1=1</if>",
            "<if test=\"hotelName != null and hotelName != ''\"> and h.hotel_name like CONCAT('%', #{hotelName}, '%')</if>",
            " order by ho.create_time desc",
            "</script>"})
    Page<HotelOrder> getAllHotelOrdersByUserId(Integer uid, String hotelName);
    
    // 获取预订特定酒店的用户性别统计
    @Select("<script>" +
            "SELECT " +
            "CASE u.sex " +
            "WHEN 0 THEN 0 " +
            "WHEN 1 THEN 1 " +
            "ELSE 2 " +
            "END as gender, " +
            "COUNT(*) as count " +
            "FROM hotelorder ho " +
            "JOIN user u ON ho.uid = u.uid " +
            "JOIN hotel h ON ho.hotel_id = h.hotel_id " +
            "WHERE h.hotel_id = #{hotelId} " +
            "AND u.sex IS NOT NULL " +
            "GROUP BY u.sex " +
            "ORDER BY u.sex " +
            "</script>")
    List<GenderStats> getHotelOrderUserGenderStats(Integer hotelId);
    
    // 获取预订特定酒店的用户年龄统计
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
            "FROM hotelorder ho " +
            "JOIN user u ON ho.uid = u.uid " +
            "JOIN hotel h ON ho.hotel_id = h.hotel_id " +
            "WHERE h.hotel_id = #{hotelId} " +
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
    List<AgeStats> getHotelOrderUserAgeStats(Integer hotelId);
    
    // 支付酒店订单
    @Update("update hotelorder set status = 0, update_time = now() where ho_id = #{hoId} and status = 1")
    int payHotelOrder(Integer hoId);
    
    // 删除酒店订单
    @Delete("delete from hotelorder where ho_id = #{hoId}")
    int deleteHotelOrder(Integer hoId);

    // 通过用户id删除酒店订单
    @Delete("delete from hotelorder where uid = #{uid}")
    int deleteHotelOrderByUid(Integer uid);
}