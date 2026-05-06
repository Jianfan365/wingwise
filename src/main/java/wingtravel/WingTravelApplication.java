package wingtravel;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("wingtravel.mapper")
public class WingTravelApplication {

	public static void main(String[] args) {
		SpringApplication.run(WingTravelApplication.class, args);
	}

}
