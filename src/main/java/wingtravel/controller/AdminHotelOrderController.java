package wingtravel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.Result;
import wingtravel.pojo.HotelOrder;
import wingtravel.service.UserHotelOrderService;

import java.util.Map;

@RestController
@RequestMapping("/admin/hotelorder")
@Validated
@CrossOrigin
public class AdminHotelOrderController {

    @Autowired
    private UserHotelOrderService userHotelOrderService;

    // 获取酒店订单列表（分页）
    @GetMapping("/list")
    public Result<PageBean<HotelOrder>> getHotelOrderList(
            Integer pageNum,
            Integer pageSize,
            @RequestParam(required = false) String hotelName
    ) {
        // 管理员查询所有订单，uid传null表示查询所有用户订单
        PageBean<HotelOrder> pageBean = userHotelOrderService.getHotelOrderList(pageNum, pageSize, null, hotelName);
        
        return Result.success(pageBean);
    }

    // 支付酒店订单
    @PutMapping("/pay")
    public Result payHotelOrder(@RequestBody Map<String, Integer> request) {
        Integer hoId = request.get("hoId");
        
        // 调用服务支付订单（将订单状态改为已支付/待入住状态）
        boolean success = userHotelOrderService.payHotelOrder(hoId);
        
        if (success) {
            return Result.success();
        } else {
            return Result.error("支付订单失败");
        }
    }

    // 删除酒店订单
    @DeleteMapping("/delete")
    public Result deleteHotelOrder(@RequestParam Integer hoId) {
        // 调用服务删除订单
        boolean success = userHotelOrderService.deleteHotelOrder(hoId);
        
        if (success) {
            return Result.success();
        } else {
            return Result.error("删除订单失败");
        }
    }

    // 通过用户id删除酒店订单
    @DeleteMapping("/deleteByUid")
    public Result deleteHotelOrderByUid(@RequestParam Integer uid) {
        // 调用服务删除订单
        boolean success = userHotelOrderService.deleteHotelOrderByUid(uid);
        
        if (success) {
            return Result.success();
        } else {
            return Result.error("删除订单失败");
        }
    }
}