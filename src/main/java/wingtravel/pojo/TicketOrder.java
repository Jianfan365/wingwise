package wingtravel.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class TicketOrder {
    private Integer toId;           // 订单ID
    private Integer ticketId;        // 门票ID
    private Integer uid;            // 用户ID
    private String ticketName;       // 门票名称（用于前端显示）
    private String username;        // 用户名（用于前端显示）
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime orderTime; // 下单时间
    
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate visitDate;    // 游览日期
    
    private Integer quantity;       // 数量
    private BigDecimal totalPrice;  // 总价
    private Integer status;         // 订单状态：0-待使用, 1-已使用, 2-已取消
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}