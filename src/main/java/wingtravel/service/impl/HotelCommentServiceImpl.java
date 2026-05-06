package wingtravel.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wingtravel.mapper.HotelCommentMapper;
import wingtravel.pojo.HotelComment;
import wingtravel.service.HotelCommentService;

import java.util.List;

@Service
public class HotelCommentServiceImpl implements HotelCommentService {

    @Autowired
    private HotelCommentMapper hotelCommentMapper;

    @Override
    public void addComment(HotelComment hotelComment) {
        hotelCommentMapper.addComment(hotelComment);
    }

    @Override
    public List<HotelComment> getCommentsByHotelId(Integer hotelId) {
        return hotelCommentMapper.getCommentsByHotelId(hotelId);
    }

    @Override
    public void deleteComment(Integer uid) {
        hotelCommentMapper.deleteCommentById(uid);
    }
}