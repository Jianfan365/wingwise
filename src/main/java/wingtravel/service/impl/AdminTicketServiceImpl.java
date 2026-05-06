package wingtravel.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wingtravel.mapper.AdminTicketMapper;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.Ticket;
import wingtravel.service.AdminTicketService;

@Service
public class AdminTicketServiceImpl implements AdminTicketService {

    @Autowired
    private AdminTicketMapper adminTicketMapper;

    @Override
    public PageBean<Ticket> GetHotelPage(Integer pageNum, Integer pageSize, String ticketName) {
        //创建一个pageBean对象
        PageBean<Ticket> ticketPageBean = new PageBean<Ticket>();

        //开启分页查询
        PageHelper.startPage(pageNum,pageSize);

        //调用接口
        Page<Ticket> page = adminTicketMapper.GetTicketPage(pageNum, pageSize, ticketName);

        ticketPageBean.setTotal(page.getTotal());
        ticketPageBean.setItems(page.getResult());
        return ticketPageBean;
    }

    @Override
    public Ticket GetTicketDetail(String ticketName) {
        return adminTicketMapper.GetTicketDetail(ticketName);
    }

    @Override
    public void addTicket(Ticket ticket) {
          adminTicketMapper.addTicket(ticket);
    }

    @Override
    public void update(Ticket ticket) {
         adminTicketMapper.update(ticket);
    }

    @Override
    public void delete(String ticketName) {
         adminTicketMapper.delete(ticketName);
    }
}
