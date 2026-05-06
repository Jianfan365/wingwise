package wingtravel.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wingtravel.mapper.UserHotelMapper;
import wingtravel.pojo.Hotel;
import wingtravel.pojo.PageBean;
import wingtravel.service.UserHotelService;

@Service
public class UserHotelServiceImpl implements UserHotelService {

    @Autowired
    private UserHotelMapper userHotelMapper;

    @Override
    public PageBean<Hotel> GetHotelPage(Integer pageNum, Integer pageSize, String hotelName) {
        //创建一个pageBean对象
        PageBean<Hotel> hotelPageBean = new PageBean<Hotel>();

        //开启分页查询
        PageHelper.startPage(pageNum,pageSize);

        //调用接口
        Page<Hotel> page = userHotelMapper.GetHotelPage(pageNum, pageSize, hotelName);

        hotelPageBean.setTotal(page.getTotal());
        hotelPageBean.setItems(page.getResult());
        return hotelPageBean;
    }

    @Override
    public Hotel GetHotelDetail(String hotelName) {
        return userHotelMapper.GetHotelDetail(hotelName);
    }

    @Override
    public void addHotel(Hotel hotel) {
        userHotelMapper.addHotel(hotel);
    }

    @Override
    public void update(Hotel hotel) {
        userHotelMapper.update(hotel);
    }

    @Override
    public void delete(Integer hotelId) {
        userHotelMapper.delete(hotelId);
    }
    
    @Override
    public java.util.List<Hotel> getHotelsByPlace(String place) {
        return userHotelMapper.getHotelsByPlace(place);
    }
    
    @Override
    public Hotel getHotelById(Integer hotelId) {
        return userHotelMapper.getHotelById(hotelId);
    }
}
