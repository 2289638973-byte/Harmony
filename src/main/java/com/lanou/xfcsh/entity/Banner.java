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
@TableName("t_banner")
@Schema(name = "Banner", description = "")
public class Banner implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @Schema(description = "主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 轮播图标题
     */
    @Schema(description = "轮播图标题")
    private String title;

    /**
     * 图片地址
     */
    @Schema(description = "图片地址")
    private String image;

    /**
     * 点击轮播图跳转的链接地址
     */
    @Schema(description = "点击轮播图跳转的链接地址")
    private String url;

    /**
     * 排序的权重，数字越大排序越靠前
     */
    @Schema(description = "排序的权重，数字越大排序越靠前")
    private Integer sort;

    /**
     * 状态 0-禁用 1-启用
     */
    @Schema(description = "状态 0-禁用 1-启用")
    private Byte status;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
