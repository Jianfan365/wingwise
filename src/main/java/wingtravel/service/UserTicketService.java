package wingtravel.service;

import wingtravel.pojo.PageBean;
import wingtravel.pojo.Ticket;

public interface UserTicketService {
    PageBean<Ticket> GetTicketPage(Integer pageNum, Integer pageSize, String ticketName);

    Ticket GetTicketDetail(String ticketName);

    void addTicket(Ticket ticket);

    void update(Ticket ticket);

    void delete(String ticketName);
    
    // 根据景点ID获取门票
    java.util.List<Ticket> getTicketsBySceneId(Integer sceneId);
    
    // 根据ID获取门票
    Ticket getTicketById(Integer ticketId);
}
