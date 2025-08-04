package com.example.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.example.serializer.CustomLocalDateTimeSerializer;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 方法三：使用注解方式格式化LocalDateTime
 * 可以针对特定字段进行格式化
 */
@Entity
@Table(name = "user")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    /**
     * 方式3.1：使用@JsonFormat注解
     * 指定日期时间格式，去掉T分隔符
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Column(name = "create_time")
    private LocalDateTime createTime;

    /**
     * 方式3.2：使用自定义序列化器
     */
    @JsonSerialize(using = CustomLocalDateTimeSerializer.class)
    @Column(name = "update_time")
    private LocalDateTime updateTime;

    /**
     * 方式3.3：如果只需要日期部分
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Column(name = "birth_date")
    private LocalDateTime birthDate;

    // 构造函数
    public UserEntity() {}

    public UserEntity(String username, LocalDateTime createTime) {
        this.username = username;
        this.createTime = createTime;
        this.updateTime = LocalDateTime.now();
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

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    public LocalDateTime getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDateTime birthDate) {
        this.birthDate = birthDate;
    }
}