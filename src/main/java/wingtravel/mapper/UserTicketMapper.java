package wingtravel.mapper;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.*;
import wingtravel.pojo.Ticket;

import java.util.List;

@Mapper
public interface UserTicketMapper {

    //分页查询门票
    Page<Ticket> GetTicketPage(Integer pageNum, Integer pageSize, String ticketName);

    //获取门票详细信息
    @Select("select * from ticket where ticket_name=#{ticketName}")
    Ticket GetTicketDetail(String ticketName);

    //新增门票
    @Insert("insert into ticket (ticket_name,ticket_price,ticket_info,ticket_img,scene_id,create_time,update_time) values (#{ticketName},#{ticketPrice},#{ticketInfo},#{ticketImg},#{sceneId},#{createTime},#{updateTime})")
    void addTicket(Ticket ticket);

    //更新门票信息
    @Update("update ticket set ticket_name=#{ticketName},ticket_price=#{ticketPrice},ticket_info=#{ticketInfo},ticket_img=#{ticketImg},scene_id=#{sceneId},update_time=now() where ticket_id=#{ticketId}")
    void update(Ticket ticket);

    //删除门票
    @Delete("delete from ticket where ticket_name=#{ticketName}")
    void delete(String ticketName);
    
    // 根据景点ID查询门票
    @Select("SELECT * FROM ticket WHERE scene_id = #{sceneId} LIMIT 4")
    List<Ticket> getTicketsBySceneId(Integer sceneId);
    
    // 根据ID查询门票
    @Select("SELECT * FROM ticket WHERE ticket_id = #{ticketId}")
    Ticket getTicketById(Integer ticketId);
}