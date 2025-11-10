package com.raylon.student_management_sys.config;

import io.swagger.v3.oas.models.*;
import io.swagger.v3.oas.models.info.*;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenAPIConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("學生管理系統 API")
                        .description("此 API 提供學生查詢與新增功能。")
                        .version("1.0.0")
                        .contact(null))
                .servers(List.of(
                        new Server().url("http://localhost:8080").description("本地開發伺服器")));
    }
}