package wingtravel.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wingtravel.mapper.TicketCommentMapper;
import wingtravel.pojo.TicketComment;
import wingtravel.service.TicketCommentService;

import java.util.List;

@Service
public class TicketCommentServiceImpl implements TicketCommentService {

    @Autowired
    private TicketCommentMapper ticketCommentMapper;

    @Override
    public void addComment(TicketComment ticketComment) {
        ticketCommentMapper.addComment(ticketComment);
    }

    @Override
    public List<TicketComment> getCommentsByTicketId(Integer ticketId) {
        return ticketCommentMapper.getCommentsByTicketId(ticketId);
    }

    @Override
    public void deleteComment(Integer uid) {
        ticketCommentMapper.deleteCommentById(uid);
    }
}