package wingtravel.mapper;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.*;
import wingtravel.pojo.Hotel;

@Mapper
public interface AdminHotelMapper {

    //分页查询酒店
    Page<Hotel> GetHotelPage(Integer pageNum, Integer pageSize, String hotelName);

    //获取酒店详细信息
    @Select("select * from hotel where hotel_name=#{hotelName}")
    Hotel GetHotelDetail(String hotelName);

    //新增酒店
    @Insert("insert into hotel (hotel_name,hotel_place,hotel_img,hotel_info,hotel_price,create_time,update_time) values (#{hotelName},#{hotelPlace},#{hotelImg},#{hotelInfo},#{hotelPrice},#{createTime},#{updateTime})")
    void addHotel(Hotel hotel);

    //更新酒店信息
    @Update("update hotel set hotel_name=#{hotelName},hotel_place=#{hotelPlace},hotel_info=#{hotelInfo},hotel_img=#{hotelImg},hotel_price=#{hotelPrice},update_time=now() where hotel_id=#{hotelId}")
    void update(Hotel hotel);

    //删除酒店
    @Delete("delete from hotel where hotel_id=#{hotelId}")
    void delete(Integer hotelId);
}
