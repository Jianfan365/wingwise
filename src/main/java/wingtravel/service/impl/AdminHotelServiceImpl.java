package wingtravel.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wingtravel.mapper.AdminHotelMapper;
import wingtravel.pojo.Hotel;
import wingtravel.pojo.PageBean;
import wingtravel.service.AdminHotelService;

@Service
public class AdminHotelServiceImpl implements AdminHotelService {

    @Autowired
    private AdminHotelMapper adminHotelMapper;

    @Override
    public PageBean<Hotel> GetHotelPage(Integer pageNum, Integer pageSize, String hotelName) {
        //创建一个pageBean对象
        PageBean<Hotel> hotelPageBean = new PageBean<Hotel>();

        //开启分页查询
        PageHelper.startPage(pageNum,pageSize);

        //调用接口
        Page<Hotel> page = adminHotelMapper.GetHotelPage(pageNum, pageSize, hotelName);

        hotelPageBean.setTotal(page.getTotal());
        hotelPageBean.setItems(page.getResult());
        return hotelPageBean;
    }

    @Override
    public Hotel GetHotelDetail(String hotelName) {
        return adminHotelMapper.GetHotelDetail(hotelName);
    }

    @Override
    public void addHotel(Hotel hotel) {
        adminHotelMapper.addHotel(hotel);
    }

    @Override
    public void update(Hotel hotel) {
        adminHotelMapper.update(hotel);
    }

    @Override
    public void delete(Integer hotelId) {
        adminHotelMapper.delete(hotelId);
    }
}
