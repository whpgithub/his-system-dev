package nsu.edu.his;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("nsu.edu.his.mapper") // 扫描Mapper接口所在的包)
public class HisApplication {
    public static void main(String[] args) {
        SpringApplication.run(HisApplication.class, args);
        System.out.println("HisApplication started successfully");
    }
}
