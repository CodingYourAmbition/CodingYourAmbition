package com.example.dto;

import com.example.entity.UserEntity;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 方法四：DTO转换方式
 * 在DTO层处理日期时间格式转换
 */
public class UserDTO {
    
    private Long id;
    private String username;
    private String createTime;  // 使用String类型存储格式化后的时间
    private String updateTime;
    private String birthDate;

    // 日期时间格式化器
    private static final DateTimeFormatter DATE_TIME_FORMATTER = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final DateTimeFormatter DATE_FORMATTER = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd");

    // 构造函数
    public UserDTO() {}

    /**
     * 从Entity转换为DTO的构造函数
     * 在这里进行日期时间格式化
     */
    public UserDTO(UserEntity entity) {
        this.id = entity.getId();
        this.username = entity.getUsername();
        
        // 格式化LocalDateTime为String，去掉T分隔符
        if (entity.getCreateTime() != null) {
            this.createTime = entity.getCreateTime().format(DATE_TIME_FORMATTER);
        }
        
        if (entity.getUpdateTime() != null) {
            this.updateTime = entity.getUpdateTime().format(DATE_TIME_FORMATTER);
        }
        
        if (entity.getBirthDate() != null) {
            this.birthDate = entity.getBirthDate().format(DATE_FORMATTER);
        }
    }

    /**
     * 静态工厂方法：从Entity创建DTO
     */
    public static UserDTO fromEntity(UserEntity entity) {
        return new UserDTO(entity);
    }

    /**
     * 转换为Entity
     * 如果需要将DTO转换回Entity
     */
    public UserEntity toEntity() {
        UserEntity entity = new UserEntity();
        entity.setId(this.id);
        entity.setUsername(this.username);
        
        // 将String转换回LocalDateTime
        if (this.createTime != null && !this.createTime.isEmpty()) {
            entity.setCreateTime(LocalDateTime.parse(this.createTime, DATE_TIME_FORMATTER));
        }
        
        if (this.updateTime != null && !this.updateTime.isEmpty()) {
            entity.setUpdateTime(LocalDateTime.parse(this.updateTime, DATE_TIME_FORMATTER));
        }
        
        if (this.birthDate != null && !this.birthDate.isEmpty()) {
            entity.setBirthDate(LocalDateTime.parse(this.birthDate + " 00:00:00", DATE_TIME_FORMATTER));
        }
        
        return entity;
    }

    // Getter和Setter方法
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }
}