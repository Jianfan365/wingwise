package wingtravel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.Result;
import wingtravel.pojo.TicketOrder;
import wingtravel.service.UserTicketOrderService;

import java.util.Map;

@RestController
@RequestMapping("/admin/ticketorder")
@Validated
@CrossOrigin
public class AdminTicketOrderController {

    @Autowired
    private UserTicketOrderService userTicketOrderService;

    // 获取门票订单列表（分页）
    @GetMapping("/list")
    public Result<PageBean<TicketOrder>> getTicketOrderList(
            Integer pageNum,
            Integer pageSize,
            @RequestParam(required = false) String ticketName
    ) {
        // 管理员查询所有订单，uid传null表示查询所有用户订单
        PageBean<TicketOrder> pageBean = userTicketOrderService.getTicketOrderList(pageNum, pageSize, null, ticketName);
        
        return Result.success(pageBean);
    }

    // 支付门票订单
    @PutMapping("/pay")
    public Result payTicketOrder(@RequestBody Map<String, Integer> request) {
        Integer toId = request.get("toId");
        
        // 调用服务支付订单（将订单状态改为已支付/待使用状态）
        boolean success = userTicketOrderService.payTicketOrder(toId);
        
        if (success) {
            return Result.success();
        } else {
            return Result.error("支付订单失败");
        }
    }

    // 删除门票订单
    @DeleteMapping("/delete")
    public Result deleteTicketOrder(@RequestParam Integer toId) {
        // 调用服务删除订单
        boolean success = userTicketOrderService.deleteTicketOrder(toId);
        
        if (success) {
            return Result.success();
        } else {
            return Result.error("删除订单失败");
        }
    }
    // 通过用户id删除门票订单
    @DeleteMapping("/deleteByUid")
    public Result deleteTicketOrderByUid(@RequestParam Integer uid) {
        // 调用服务删除订单
        boolean success = userTicketOrderService.deleteTicketOrderByUid(uid);
        
        if (success) {
            return Result.success();
        } else {
            return Result.error("删除订单失败");
        }
    }
}