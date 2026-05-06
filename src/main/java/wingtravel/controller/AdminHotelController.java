package wingtravel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import wingtravel.pojo.Hotel;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.Result;
import wingtravel.service.AdminHotelService;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/admin/hotel")
@Validated
@CrossOrigin
public class AdminHotelController {
    @Autowired
    private AdminHotelService adminHotelService;

    //酒店分页查询
    @GetMapping("/hotelPage")
    public Result<PageBean<Hotel>> GetHotelPage(
            Integer pageNum,
            Integer pageSize,
            @RequestParam(required = false) String hotelName
    ){
        //获取pageBean对象
        PageBean<Hotel> pageBean =adminHotelService.GetHotelPage(pageNum,pageSize,hotelName);
        return Result.success(pageBean);
    }

    //查看酒店详细信息
    @GetMapping("/hotelDetail")
    public Result GetHotelDetail(String hotelName){
        Hotel hotel = adminHotelService.GetHotelDetail(hotelName);
        return Result.success(hotel);
    }

    //添加酒店
    @PostMapping("/addHotel")
    public Result addHotel(@RequestBody @Validated Hotel hotel){

        String hotelName = hotel.getHotelName();

        Hotel hotelDetail = adminHotelService.GetHotelDetail(hotelName);
        if (hotelDetail==null){
            //设置更新和创建时间
            hotel.setCreateTime(LocalDateTime.now());
            hotel.setUpdateTime(LocalDateTime.now());
            adminHotelService.addHotel(hotel);
            return Result.success();
        }
        else return Result.error("酒店已存在");
    }

    //修改酒店信息
    @PutMapping("/update")
    public Result update(@RequestBody @Validated Hotel hotel){
        adminHotelService.update(hotel);
        return Result.success();
    }

    //删除酒店
    @DeleteMapping("/delete")
    public Result delete(Integer hotelId){
        adminHotelService.delete(hotelId);
        return Result.success();
    }
}
