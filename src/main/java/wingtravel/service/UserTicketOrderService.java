package wingtravel.service;

import wingtravel.pojo.AgeStats;
import wingtravel.pojo.GenderStats;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.TicketOrder;

import java.util.List;

public interface UserTicketOrderService {
    
    // 创建门票订单
    void createTicketOrder(TicketOrder ticketOrder);
    
    // 获取用户门票订单列表（分页）
    PageBean<TicketOrder> getTicketOrderList(Integer pageNum, Integer pageSize, Integer uid, String ticketName);
    
    // 获取门票订单详情
    TicketOrder getTicketOrderDetail(Integer toId);
    
    // 取消门票订单
    boolean cancelTicketOrder(Integer toId, Integer uid);
    
    // 获取购买特定门票的用户性别统计
    List<GenderStats> getTicketOrderUserGenderStats(Integer ticketId);
    
    // 获取购买特定门票的用户年龄统计
    List<AgeStats> getTicketOrderUserAgeStats(Integer ticketId);
    
    // 支付门票订单
    boolean payTicketOrder(Integer toId);
    
    // 删除门票订单
    boolean deleteTicketOrder(Integer toId);

     // 删除门票订单
    boolean deleteTicketOrderByUid(Integer uid);
}