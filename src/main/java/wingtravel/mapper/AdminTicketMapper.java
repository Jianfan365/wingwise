package wingtravel.mapper;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.*;
import wingtravel.pojo.Ticket;

@Mapper
public interface AdminTicketMapper {

    Page<Ticket> GetTicketPage(Integer pageNum, Integer pageSize, String ticketName);

    @Select("select * from ticket where ticket_name=#{ticketName}")
    Ticket GetTicketDetail(String ticketName);

    @Insert("insert into ticket (ticket_name,ticket_price,ticket_img,ticket_info,scene_id,create_time,update_time) values (#{ticketName},#{ticketPrice},#{ticketImg},#{ticketInfo},#{sceneId},#{createTime},#{updateTime})")
    void addTicket(Ticket ticket);

    @Update("update ticket set ticket_name=#{ticketName},ticket_price=#{ticketPrice},ticket_info=#{ticketInfo},ticket_img=#{ticketImg},scene_id=#{sceneId},update_time=now() where ticket_id=#{ticketId}")
    void update(Ticket ticket);

    @Delete("delete from ticket where ticket_name=#{ticketName}")
    void delete(String ticketName);
}
