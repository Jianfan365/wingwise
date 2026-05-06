package wingtravel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import wingtravel.pojo.AgeStats;
import wingtravel.pojo.GenderStats;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.Result;
import wingtravel.pojo.TicketOrder;
import wingtravel.service.UserTicketOrderService;
import wingtravel.utils.ThreadLocalUtil;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user/ticketorder")
@Validated
@CrossOrigin
public class UserTicketOrderController {

    @Autowired
    private UserTicketOrderService userTicketOrderService;

    // 创建门票订单
    @PostMapping("/create")
    public Result createTicketOrder(@RequestBody @Validated TicketOrder ticketOrder) {
        // 从线程中获取用户信息
        Map<String, Object> map = ThreadLocalUtil.get();
        Integer uid = (Integer) map.get("uid");
        
        // 设置用户ID
        ticketOrder.setUid(uid);
        
        // 调用服务创建订单
        userTicketOrderService.createTicketOrder(ticketOrder);
        
        return Result.success();
    }

    // 获取用户门票订单列表（分页）
    @GetMapping("/list")
    public Result<PageBean<TicketOrder>> getTicketOrderList(
            Integer pageNum,
            Integer pageSize,
            @RequestParam(required = false) String ticketName
    ) {
        // 从线程中获取用户信息
        Map<String, Object> map = ThreadLocalUtil.get();
        Integer uid = (Integer) map.get("uid");
        
        // 调用服务获取订单列表
        PageBean<TicketOrder> pageBean = userTicketOrderService.getTicketOrderList(pageNum, pageSize, uid, ticketName);
        
        return Result.success(pageBean);
    }

    // 获取门票订单详情
    @GetMapping("/detail")
    public Result<TicketOrder> getTicketOrderDetail(Integer toId) {
        // 调用服务获取订单详情
        TicketOrder ticketOrder = userTicketOrderService.getTicketOrderDetail(toId);
        
        return Result.success(ticketOrder);
    }

    // 取消门票订单
    @PutMapping("/cancel")
    public Result cancelTicketOrder(@RequestBody Map<String, Integer> request) {
        Integer toId = request.get("toId");
        
        // 从线程中获取用户信息
        Map<String, Object> map = ThreadLocalUtil.get();
        Integer uid = (Integer) map.get("uid");
        
        // 调用服务取消订单
        boolean success = userTicketOrderService.cancelTicketOrder(toId, uid);
        
        if (success) {
            return Result.success();
        } else {
            return Result.error("取消订单失败");
        }
    }
    
    // 获取购买特定门票的用户性别统计
    @GetMapping("/genderStats")
    public Result<List<GenderStats>> getTicketOrderUserGenderStats(@RequestParam Integer ticketId) {
        List<GenderStats> stats = userTicketOrderService.getTicketOrderUserGenderStats(ticketId);
        return Result.success(stats);
    }
    
    // 获取购买特定门票的用户年龄统计
    @GetMapping("/ageStats")
    public Result<List<AgeStats>> getTicketOrderUserAgeStats(@RequestParam Integer ticketId) {
        List<AgeStats> stats = userTicketOrderService.getTicketOrderUserAgeStats(ticketId);
        return Result.success(stats);
    }
}