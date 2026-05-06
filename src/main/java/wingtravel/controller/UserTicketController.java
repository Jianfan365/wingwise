package wingtravel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import wingtravel.pojo.PageBean;
import wingtravel.pojo.Result;
import wingtravel.pojo.Ticket;
import wingtravel.service.UserTicketService;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/user/ticket")
@Validated
@CrossOrigin
public class UserTicketController {

    @Autowired
    private UserTicketService userTicketService;

    //门票分页查询
    @GetMapping("/ticketPage")
    public Result<PageBean<Ticket>> GetTicketPage(
            Integer pageNum,
            Integer pageSize,
            @RequestParam(required = false) String ticketName
    ){
        //获取pageBean对象
        PageBean<Ticket> pageBean =userTicketService.GetTicketPage(pageNum,pageSize,ticketName);
        return Result.success(pageBean);
    }

    //查看门票详细信息
    @GetMapping("/ticketDetail")
    public Result GetTicketDetail(String ticketName){
        Ticket ticket = userTicketService.GetTicketDetail(ticketName);
        return Result.success(ticket);
    }
    
    //根据ID查看门票详细信息
    @GetMapping("/ticketDetailById")
    public Result GetTicketDetailById(Integer ticketId){
        Ticket ticket = userTicketService.getTicketById(ticketId);
        return Result.success(ticket);
    }

    //添加酒店
    @PostMapping("/addTicket")
    public Result addTicket(@RequestBody @Validated Ticket ticket){

        String ticketName = ticket.getTicketName();

        Ticket ticketDetail = userTicketService.GetTicketDetail(ticketName);
        if (ticketDetail==null){
            //设置更新和创建时间
            ticket.setCreateTime(LocalDateTime.now());
            ticket.setUpdateTime(LocalDateTime.now());
            userTicketService.addTicket(ticket);
            return Result.success();
        }
        else return Result.error("门票已存在");
    }

    //修改酒店信息
    @PutMapping("/update")
    public Result update(@RequestBody @Validated Ticket ticket){
        userTicketService.update(ticket);
        return Result.success();
    }

    //删除酒店
    @DeleteMapping("/delete")
    public Result delete(String ticketName){
        userTicketService.delete(ticketName);
        return Result.success();
    }

}
