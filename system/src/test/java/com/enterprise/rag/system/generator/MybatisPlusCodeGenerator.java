package com.enterprise.rag.system.generator;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

/**
 * MyBatis-Plus code generator entrypoint.
 *
 * <p>Usage example:
 * <pre>
 * export MYSQL_HOST=localhost
 * export MYSQL_PORT=3306
 * export MYSQL_DB=rag_platform
 * export MYSQL_USER=root
 * export MYSQL_PASSWORD=root
 * mvn -pl system -Dtest=MybatisPlusCodeGenerator test
 * </pre>
 * </p>
 */
public class MybatisPlusCodeGenerator {

    public static void main(String[] args) {
        String host = env("MYSQL_HOST", "localhost");
        String port = env("MYSQL_PORT", "3306");
        String db = env("MYSQL_DB", "rag_platform");
        String user = env("MYSQL_USER", "root");
        String password = env("MYSQL_PASSWORD", "root");

        String url = "jdbc:mysql://" + host + ":" + port + "/" + db
                + "?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true";

        Path projectRoot = Path.of(System.getProperty("user.dir")).getParent();
        Path outputDir = projectRoot.resolve("system/src/main/java");

        Map<OutputFile, String> outputFiles = new HashMap<>();
        outputFiles.put(OutputFile.xml, projectRoot.resolve("system/src/main/resources/mapper").toString());

        FastAutoGenerator.create(url, user, password)
                .globalConfig(builder -> builder
                        .author("enterprise-rag-platform")
                        .outputDir(outputDir.toString())
                        .disableOpenDir()
                )
                .packageConfig(builder -> builder
                        .parent("com.enterprise.rag.system")
                        .pathInfo(outputFiles)
                )
                .strategyConfig(builder -> builder
                        .addInclude(
                                "sys_user",
                                "sys_role",
                                "sys_permission",
                                "sys_user_role",
                                "sys_role_permission",
                                "km_file",
                                "km_file_chunk",
                                "km_knowledge_base",
                                "km_document",
                                "km_vector_index",
                                "chat_history",
                                "task"
                        )
                        .entityBuilder().enableFileOverride().enableTableFieldAnnotation()
                        .mapperBuilder().enableFileOverride()
                        .serviceBuilder().enableFileOverride()
                        .controllerBuilder().enableFileOverride()
                )
                .templateEngine(new FreemarkerTemplateEngine())
                .execute();
    }

    private static String env(String key, String defaultValue) {
        String value = System.getenv(key);
        if (value == null || value.isBlank()) {
            return defaultValue;
        }
        return value;
    }
}
