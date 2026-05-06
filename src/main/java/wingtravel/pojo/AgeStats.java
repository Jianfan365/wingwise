package wingtravel.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AgeStats {
    private String ageRange;  // 年龄段：如'5-20', '21-50'等
    private Long count;       // 对应年龄段的数量
}