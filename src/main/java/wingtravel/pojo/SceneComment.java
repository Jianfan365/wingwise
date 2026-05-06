package wingtravel.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class SceneComment {
    private Integer scId; // 评论ID
    private Integer sceneId; // 景点ID
    private Integer uid; // 用户ID
    private String sceneComment; // 评论内容
    private LocalDateTime createTime; // 创建时间
    private String username; // 用户名（用于显示）
    private String avatar; // 用户头像（用于显示）
}