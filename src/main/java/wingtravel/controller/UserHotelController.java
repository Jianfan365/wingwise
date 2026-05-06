package wingtravel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import wingtravel.pojo.Hotel;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.Result;
import wingtravel.service.UserHotelService;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/User/hotel")
@Validated
@CrossOrigin
public class UserHotelController {

    @Autowired
    private UserHotelService userHotelService;

    //酒店分页查询
    @GetMapping("/hotelPage")
    public Result<PageBean<Hotel>> GetHotelPage(
            Integer pageNum,
            Integer pageSize,
            @RequestParam(required = false) String hotelName
    ){
        //获取pageBean对象
        PageBean<Hotel> pageBean = userHotelService.GetHotelPage(pageNum,pageSize,hotelName);
        return Result.success(pageBean);
    }

    //查看酒店详细信息
    @GetMapping("/hotelDetail")
    public Result GetHotelDetail(String hotelName){
        Hotel hotel = userHotelService.GetHotelDetail(hotelName);
        return Result.success(hotel);
    }
    
    //根据ID查看酒店详细信息
    @GetMapping("/hotelDetailById")
    public Result GetHotelDetailById(Integer hotelId){
        Hotel hotel = userHotelService.getHotelById(hotelId);
        return Result.success(hotel);
    }

    //添加酒店
    @PostMapping("/addHotel")
    public Result addHotel(@RequestBody @Validated Hotel hotel){

        String hotelName = hotel.getHotelName();

        Hotel hotelDetail = userHotelService.GetHotelDetail(hotelName);
        if (hotelDetail==null){
            //设置更新和创建时间
            hotel.setCreateTime(LocalDateTime.now());
            hotel.setUpdateTime(LocalDateTime.now());
            userHotelService.addHotel(hotel);
            return Result.success();
        }
        else return Result.error("酒店已存在");
    }

    //修改酒店信息
    @PutMapping("/update")
    public Result update(@RequestBody @Validated Hotel hotel){
        userHotelService.update(hotel);
        return Result.success();
    }

    //删除酒店
    @DeleteMapping("/delete")
    public Result delete(Integer hotelId){
        userHotelService.delete(hotelId);
        return Result.success();
    }
}
