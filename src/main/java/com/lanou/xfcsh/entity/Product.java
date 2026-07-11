package com.lanou.xfcsh.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.math.BigDecimal;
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
@TableName("t_product")
@Schema(name = "Product", description = "")
public class Product implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @Schema(description = "主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long userId;

    private Long categoryId;

    private String title;

    private String description;

    private BigDecimal price;

    private BigDecimal original;

    /**
     * 0-待审核 1-已上架 2-已下架 3-已售出
     */
    @Schema(description = "0-待审核 1-已上架 2-已下架 3-已售出")
    private Byte status;

    /**
     * 0-不推荐 1-推荐
     */
    @Schema(description = "0-不推荐 1-推荐")
    private Byte isRecommend;

    /**
     * 推荐权重
     */
    @Schema(description = "推荐权重")
    private Integer recommendWeight;

    /**
     * 点赞数
     */
    @Schema(description = "点赞数")
    private Integer viewCount;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
