package com.lanou.xfcsh;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.rules.DbColumnType;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;
import org.apache.ibatis.annotations.Mapper;

import java.sql.Types;
import java.util.Collections;

public class CodeGeneretor {
    private static final String URL = "jdbc:mysql:///db_xf_csh";
    private static final String USER = "root";
    private static final String PASSWORD = "000000";

    public static void main(String[] args) {

        FastAutoGenerator.create(URL, USER, PASSWORD)
                .globalConfig(builder -> {
                    builder.author("hangchenglanou") // 设置作者
                            .enableSpringdoc() // 开启 Springdoc 模式
                            .outputDir("src\\main\\java"); // 指定输出目录
                })
                .dataSourceConfig(builder ->
                        builder.typeConvertHandler((globalConfig, typeRegistry, metaInfo) -> {
                            int typeCode = metaInfo.getJdbcType().TYPE_CODE;
                            if (typeCode == Types.SMALLINT) {
                                // 自定义类型转换
                                return DbColumnType.INTEGER;
                            }
                            return typeRegistry.getColumnType(metaInfo);
                        })
                )
                .packageConfig(builder ->
                        builder.parent("com.lanou.xfcsh") // 设置父包名
                                //.moduleName("system") // 设置父包模块名
                                .pathInfo(Collections.singletonMap(OutputFile.xml, "src\\main\\resources\\mapper"))
                        // 设置mapperXml生成路径
                )
                .strategyConfig(builder ->
                        builder.addInclude("t_banner", "t_category", "t_favorite", "t_product", "t_product_image", "t_user") // 设置需要生成的表名
                                .addTablePrefix("t_", "c_") // 设置过滤表前缀
                                .entityBuilder().enableLombok() // 生成实体类的策略
                                .controllerBuilder().enableRestStyle() // 生成controller的策略，需要使用RestController
                                .serviceBuilder().convertServiceFileName(entityName -> entityName + "Service") // 生成服务层接口的文件名
                                .mapperBuilder().mapperAnnotation(Mapper.class) // 生成mapper的策略
                )
                .templateEngine(new FreemarkerTemplateEngine()) // 使用Freemarker引擎模板，默认的是Velocity引擎模板
                .execute();
    }
}
