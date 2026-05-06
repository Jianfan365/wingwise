package wingtravel.service;

import wingtravel.pojo.Hotel;
import wingtravel.pojo.PageBean;

public interface UserHotelService {

    //分页查询酒店
    PageBean<Hotel> GetHotelPage(Integer pageNum, Integer pageSize, String hotelName);

    //获取酒店详细信息
    Hotel GetHotelDetail(String hotelName);

    //新增酒店
    void addHotel(Hotel hotel);

    //更新酒店信息
    void update(Hotel hotel);

    //删除酒店
    void delete(Integer hotelId);
    
    // 根据位置获取酒店
    java.util.List<Hotel> getHotelsByPlace(String place);
    
    // 根据ID获取酒店
    Hotel getHotelById(Integer hotelId);
}
