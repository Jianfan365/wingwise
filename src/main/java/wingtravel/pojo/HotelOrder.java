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
public class HotelOrder {
    private Integer hoId;           // 订单ID
    private Integer hotelId;        // 酒店ID
    private Integer uid;            // 用户ID
    private String hotelName;       // 酒店名称（用于前端显示）
    private String username;        // 用户名（用于前端显示）
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime orderTime; // 下单时间
    
    @JsonFormat(pattern = "yyyy-MM-dd")
    @com.fasterxml.jackson.annotation.JsonProperty("checkinDate")
    private LocalDate checkinDate;   // 入住日期
    
    @JsonFormat(pattern = "yyyy-MM-dd")
    @com.fasterxml.jackson.annotation.JsonProperty("checkoutDate")
    private LocalDate checkoutDate;  // 离店日期
    
    private Integer roomCount;       // 房间数
    private Integer guestCount;      // 入住人数
    private BigDecimal totalPrice;   // 总价
    private Integer status;          // 订单状态：0-待入住, 1-已入住, 2-已完成, 3-已取消
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}