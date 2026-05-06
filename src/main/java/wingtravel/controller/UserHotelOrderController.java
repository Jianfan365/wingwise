package wingtravel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import wingtravel.pojo.AgeStats;
import wingtravel.pojo.GenderStats;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.Result;
import wingtravel.pojo.HotelOrder;
import wingtravel.service.UserHotelOrderService;
import wingtravel.utils.ThreadLocalUtil;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user/hotelorder")
@Validated
@CrossOrigin
public class UserHotelOrderController {

    @Autowired
    private UserHotelOrderService userHotelOrderService;

    // 创建酒店订单
    @PostMapping("/create")
    public Result createHotelOrder(@RequestBody @Validated HotelOrder hotelOrder) {
        // 从线程中获取用户信息
        Map<String, Object> map = ThreadLocalUtil.get();
        Integer uid = (Integer) map.get("uid");
        
        // 设置用户ID
        hotelOrder.setUid(uid);
        
        // 调用服务创建订单
        userHotelOrderService.createHotelOrder(hotelOrder);
        
        return Result.success();
    }

    // 获取用户酒店订单列表（分页）
    @GetMapping("/list")
    public Result<PageBean<HotelOrder>> getHotelOrderList(
            Integer pageNum,
            Integer pageSize,
            @RequestParam(required = false) String hotelName
    ) {
        // 从线程中获取用户信息
        Map<String, Object> map = ThreadLocalUtil.get();
        Integer uid = (Integer) map.get("uid");
        
        // 调用服务获取订单列表
        PageBean<HotelOrder> pageBean = userHotelOrderService.getHotelOrderList(pageNum, pageSize, uid, hotelName);
        
        return Result.success(pageBean);
    }

    // 获取酒店订单详情
    @GetMapping("/detail")
    public Result<HotelOrder> getHotelOrderDetail(Integer hoId) {
        // 调用服务获取订单详情
        HotelOrder hotelOrder = userHotelOrderService.getHotelOrderDetail(hoId);
        
        return Result.success(hotelOrder);
    }

    // 取消酒店订单
    @PutMapping("/cancel")
    public Result cancelHotelOrder(@RequestBody Map<String, Integer> request) {
        Integer hoId = request.get("hoId");
        
        // 从线程中获取用户信息
        Map<String, Object> map = ThreadLocalUtil.get();
        Integer uid = (Integer) map.get("uid");
        
        // 调用服务取消订单
        boolean success = userHotelOrderService.cancelHotelOrder(hoId, uid);
        
        if (success) {
            return Result.success();
        } else {
            return Result.error("取消订单失败");
        }
    }
    
    // 获取预订特定酒店的用户性别统计
    @GetMapping("/genderStats")
    public Result<List<GenderStats>> getHotelOrderUserGenderStats(@RequestParam Integer hotelId) {
        List<GenderStats> stats = userHotelOrderService.getHotelOrderUserGenderStats(hotelId);
        return Result.success(stats);
    }
    
    // 获取预订特定酒店的用户年龄统计
    @GetMapping("/ageStats")
    public Result<List<AgeStats>> getHotelOrderUserAgeStats(@RequestParam Integer hotelId) {
        List<AgeStats> stats = userHotelOrderService.getHotelOrderUserAgeStats(hotelId);
        return Result.success(stats);
    }
}