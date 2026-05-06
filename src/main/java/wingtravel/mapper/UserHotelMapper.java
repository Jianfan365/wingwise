package wingtravel.mapper;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.*;
import wingtravel.pojo.Hotel;

import java.util.List;

@Mapper
public interface UserHotelMapper {

    //分页查询酒店
    Page<Hotel> GetHotelPage(Integer pageNum, Integer pageSize, String hotelName);

    //获取酒店详细信息
    @Select("select * from hotel where hotel_name=#{hotelName}")
    Hotel GetHotelDetail(String hotelName);

    //新增酒店
    @Insert("insert into hotel (hotel_name,hotel_place,hotel_img,hotel_info,create_time,update_time) values (#{hotelName},#{hotelPlace},#{hotelImg},#{hotelInfo},#{createTime},#{updateTime})")
    void addHotel(Hotel hotel);

    //更新酒店信息
    @Update("update hotel set hotel_name=#{hotelName},hotel_place=#{hotelPlace},hotel_info=#{hotelInfo},hotel_img=#{hotelImg},update_time=now() where hotel_id=#{hotelId}")
    void update(Hotel hotel);

    //删除酒店
    @Delete("delete from hotel where hotel_id=#{hotelId}")
    void delete(Integer hotelId);
    
    // 根据位置查询酒店
    @Select("SELECT * FROM hotel WHERE hotel_place LIKE CONCAT('%', #{place}, '%') LIMIT 4")
    List<Hotel> getHotelsByPlace(String place);
    
    // 根据ID查询酒店
    @Select("SELECT * FROM hotel WHERE hotel_id = #{hotelId}")
    Hotel getHotelById(Integer hotelId);
}
