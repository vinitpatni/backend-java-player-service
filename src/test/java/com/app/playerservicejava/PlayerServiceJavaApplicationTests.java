package com.app.playerservicejava;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class PlayerServiceJavaApplicationTests {

    @Test
    void contextLoads() {

//        docker run --name mysql-local \
//          -e MYSQL_ROOT_PASSWORD=root \
//          -e MYSQL_DATABASE=player_db \
//          -p 3307:3306 \
//          -d mysql/mysql-server:latest

//        -- 1. Create the root user that can connect from any host (including your Spring Boot app)
//        CREATE USER 'root'@'%' IDENTIFIED BY 'root';
//
//        -- 2. Give it full privileges
//        GRANT ALL PRIVILEGES ON *.* TO 'root'@'%' WITH GRANT OPTION;
//
//        -- 3. Apply the changes
//        FLUSH PRIVILEGES;
//
//        -- 4. Verify
//        SELECT user, host FROM mysql.user WHERE user = 'root';
    }

}
