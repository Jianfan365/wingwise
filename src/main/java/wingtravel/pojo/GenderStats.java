package wingtravel.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GenderStats {
    private Integer gender;  // 性别：0表示女，1表示男
    private Long count;      // 对应性别的数量
}