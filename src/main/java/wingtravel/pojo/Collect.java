package wingtravel.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Collect {
    private Integer collectId;      // 收藏ID
    private Integer sceneId;        // 景点ID
    private Integer uid;            // 用户ID
    private String sceneName;       // 景点名称（用于前端显示）
    private String scenePlace;      // 景点位置（用于前端显示）
    private String sceneImg;        // 景点图片（用于前端显示）
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime; // 收藏时间
}