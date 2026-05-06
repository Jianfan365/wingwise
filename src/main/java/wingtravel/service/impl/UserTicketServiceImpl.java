package wingtravel.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wingtravel.mapper.UserTicketMapper;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.Ticket;
import wingtravel.service.UserTicketService;

@Service
public class UserTicketServiceImpl implements UserTicketService {

    @Autowired
    private UserTicketMapper userTicketMapper;

    @Override
    public PageBean<Ticket> GetTicketPage(Integer pageNum, Integer pageSize, String ticketName) {
        //创建一个pageBean对象
        PageBean<Ticket> ticketPageBean = new PageBean<Ticket>();

        //开启分页查询
        PageHelper.startPage(pageNum,pageSize);

        //调用接口
        Page<Ticket> page = userTicketMapper.GetTicketPage(pageNum, pageSize, ticketName);

        ticketPageBean.setTotal(page.getTotal());
        ticketPageBean.setItems(page.getResult());
        return ticketPageBean;
    }

    @Override
    public Ticket GetTicketDetail(String ticketName) {
        return userTicketMapper.GetTicketDetail(ticketName);
    }

    @Override
    public void addTicket(Ticket ticket) {
        userTicketMapper.addTicket(ticket);
    }

    @Override
    public void update(Ticket ticket) {
        userTicketMapper.update(ticket);
    }

    @Override
    public void delete(String ticketName) {
        userTicketMapper.delete(ticketName);
    }
    
    @Override
    public java.util.List<Ticket> getTicketsBySceneId(Integer sceneId) {
        return userTicketMapper.getTicketsBySceneId(sceneId);
    }
    
    @Override
    public Ticket getTicketById(Integer ticketId) {
        return userTicketMapper.getTicketById(ticketId);
    }
}
