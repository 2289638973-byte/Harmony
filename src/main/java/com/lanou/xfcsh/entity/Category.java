package com.lanou.xfcsh.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 
 * </p>
 *
 * @author hangchenglanou
 * @since 2026-07-10
 */
@Getter
@Setter
@ToString
@TableName("t_category")
@Schema(name = "Category", description = "")
public class Category implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @Schema(description = "主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 分类名称
     */
    @Schema(description = "分类名称")
    private String name;

    /**
     * 父分类ID 0 表示一级分类
     */
    @Schema(description = "父分类ID 0 表示一级分类")
    private Long parentId;

    /**
     * 分类层级 1-一级分类 2-二级分类 3-三级分类
     */
    @Schema(description = "分类层级 1-一级分类 2-二级分类 3-三级分类")
    private Byte level;

    /**
     * 排序字段，数字越大排序越靠前
     */
    @Schema(description = "排序字段，数字越大排序越靠前")
    private Integer sort;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
