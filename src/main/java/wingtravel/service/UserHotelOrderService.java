package wingtravel.service;

import wingtravel.pojo.AgeStats;
import wingtravel.pojo.GenderStats;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.HotelOrder;

import java.util.List;

public interface UserHotelOrderService {
    
    // 创建酒店订单
    void createHotelOrder(HotelOrder hotelOrder);
    
    // 获取用户酒店订单列表（分页）
    PageBean<HotelOrder> getHotelOrderList(Integer pageNum, Integer pageSize, Integer uid, String hotelName);
    
    // 获取酒店订单详情
    HotelOrder getHotelOrderDetail(Integer hoId);
    
    // 取消酒店订单
    boolean cancelHotelOrder(Integer hoId, Integer uid);
    
    // 获取预订特定酒店的用户性别统计
    List<GenderStats> getHotelOrderUserGenderStats(Integer hotelId);
    
    // 获取预订特定酒店的用户年龄统计
    List<AgeStats> getHotelOrderUserAgeStats(Integer hotelId);
    
    // 支付酒店订单
    boolean payHotelOrder(Integer hoId);
    
    // 删除酒店订单
    boolean deleteHotelOrder(Integer hoId);

    // 删除酒店订单
    boolean deleteHotelOrderByUid(Integer uid);
}