package wingtravel.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wingtravel.mapper.UserTicketOrderMapper;
import wingtravel.pojo.AgeStats;
import wingtravel.pojo.GenderStats;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.TicketOrder;
import wingtravel.service.UserTicketOrderService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserTicketOrderServiceImpl implements UserTicketOrderService {
    
    @Autowired
    private UserTicketOrderMapper userTicketOrderMapper;
    
    @Override
    public void createTicketOrder(TicketOrder ticketOrder) {
        // 设置创建时间和更新时间
        ticketOrder.setCreateTime(LocalDateTime.now());
        ticketOrder.setUpdateTime(LocalDateTime.now());
        // 设置订单时间为当前时间
        ticketOrder.setOrderTime(LocalDateTime.now());
        // 默认订单状态为1（未支付）
        ticketOrder.setStatus(1);
        
        userTicketOrderMapper.createTicketOrder(ticketOrder);
    }
    
    @Override
    public PageBean<TicketOrder> getTicketOrderList(Integer pageNum, Integer pageSize, Integer uid, String ticketName) {
        // 开启分页
        PageHelper.startPage(pageNum, pageSize);
        
        // 调用mapper查询数据
        Page<TicketOrder> page = userTicketOrderMapper.getAllTicketOrdersByUserId(uid, ticketName);
        
        // 封装PageBean对象
        PageBean<TicketOrder> pageBean = new PageBean<>();
        pageBean.setTotal(page.getTotal());
        pageBean.setItems(page.getResult());
        
        return pageBean;
    }
    
    @Override
    public TicketOrder getTicketOrderDetail(Integer toId) {
        return userTicketOrderMapper.getTicketOrderDetail(toId);
    }
    
    @Override
    public boolean cancelTicketOrder(Integer toId, Integer uid) {
        // 这里可以添加权限验证，确保用户只能取消自己的订单
        // 在实际实现中，可能需要先查询订单确认属于该用户
        
        // 执行取消操作，返回影响的行数
        int rows = userTicketOrderMapper.cancelTicketOrder(toId);
        
        // 如果影响行数大于0，说明取消成功
        return rows > 0;
    }
    
    @Override
    public List<GenderStats> getTicketOrderUserGenderStats(Integer ticketId) {
        return userTicketOrderMapper.getTicketOrderUserGenderStats(ticketId);
    }
    
    @Override
    public List<AgeStats> getTicketOrderUserAgeStats(Integer ticketId) {
        return userTicketOrderMapper.getTicketOrderUserAgeStats(ticketId);
    }
    
    @Override
    public boolean payTicketOrder(Integer toId) {
        // 支付订单，将状态改为1（已使用）或0（待使用），根据业务逻辑调整
        // 这里假设支付后订单状态变为0（待使用）
        int rows = userTicketOrderMapper.payTicketOrder(toId);
        return rows > 0;
    }
    
    @Override
    public boolean deleteTicketOrder(Integer toId) {
        // 删除订单
        int rows = userTicketOrderMapper.deleteTicketOrder(toId);
        return rows > 0;
    }

    @Override
    public boolean deleteTicketOrderByUid(Integer uid) {
        // 删除订单
        int rows = userTicketOrderMapper.deleteTicketOrderByUid(uid);
        return rows >= 0;
    }
}