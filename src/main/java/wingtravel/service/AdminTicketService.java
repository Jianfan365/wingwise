package wingtravel.service;

import wingtravel.pojo.PageBean;
import wingtravel.pojo.Ticket;

public interface AdminTicketService {
    PageBean<Ticket> GetHotelPage(Integer pageNum, Integer pageSize, String ticketName);

    Ticket GetTicketDetail(String ticketName);

    void addTicket(Ticket ticket);

    void update(Ticket ticket);

    void delete(String ticketName);
}
