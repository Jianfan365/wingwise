package wingtravel.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wingtravel.mapper.UserHotelOrderMapper;
import wingtravel.pojo.AgeStats;
import wingtravel.pojo.GenderStats;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.HotelOrder;
import wingtravel.service.UserHotelOrderService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserHotelOrderServiceImpl implements UserHotelOrderService {
    
    @Autowired
    private UserHotelOrderMapper userHotelOrderMapper;
    
    @Override
    public void createHotelOrder(HotelOrder hotelOrder) {
        // 设置创建时间和更新时间
        hotelOrder.setCreateTime(LocalDateTime.now());
        hotelOrder.setUpdateTime(LocalDateTime.now());
        // 设置订单时间为当前时间
        hotelOrder.setOrderTime(LocalDateTime.now());
        // 默认订单状态为1（未支付）
        hotelOrder.setStatus(1);
        
        userHotelOrderMapper.createHotelOrder(hotelOrder);
    }
    
    @Override
    public PageBean<HotelOrder> getHotelOrderList(Integer pageNum, Integer pageSize, Integer uid, String hotelName) {
        // 开启分页
        PageHelper.startPage(pageNum, pageSize);
        
        // 调用mapper查询数据
        Page<HotelOrder> page = userHotelOrderMapper.getAllHotelOrdersByUserId(uid, hotelName);
        
        // 封装PageBean对象
        PageBean<HotelOrder> pageBean = new PageBean<>();
        pageBean.setTotal(page.getTotal());
        pageBean.setItems(page.getResult());
        
        return pageBean;
    }
    
    @Override
    public HotelOrder getHotelOrderDetail(Integer hoId) {
        return userHotelOrderMapper.getHotelOrderDetail(hoId);
    }
    
    @Override
    public boolean cancelHotelOrder(Integer hoId, Integer uid) {
        // 这里可以添加权限验证，确保用户只能取消自己的订单
        // 在实际实现中，可能需要先查询订单确认属于该用户
        
        // 执行取消操作，返回影响的行数
        int rows = userHotelOrderMapper.cancelHotelOrder(hoId);
        
        // 如果影响行数大于0，说明取消成功
        return rows > 0;
    }
    
    @Override
    public List<GenderStats> getHotelOrderUserGenderStats(Integer hotelId) {
        return userHotelOrderMapper.getHotelOrderUserGenderStats(hotelId);
    }
    
    @Override
    public List<AgeStats> getHotelOrderUserAgeStats(Integer hotelId) {
        return userHotelOrderMapper.getHotelOrderUserAgeStats(hotelId);
    }
    
    @Override
    public boolean payHotelOrder(Integer hoId) {
        // 支付订单，将状态改为1（已入住）或0（待入住），根据业务逻辑调整
        // 这里假设支付后订单状态变为0（待入住）
        int rows = userHotelOrderMapper.payHotelOrder(hoId);
        return rows > 0;
    }
    
    @Override
    public boolean deleteHotelOrder(Integer hoId) {
        // 删除订单
        int rows = userHotelOrderMapper.deleteHotelOrder(hoId);
        return rows > 0;
    }

     @Override
    public boolean deleteHotelOrderByUid(Integer uid) {
        // 删除订单
        int rows = userHotelOrderMapper.deleteHotelOrderByUid(uid);
        return rows >= 0;
    }
}