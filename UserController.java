package com.example.controller;

import com.example.dto.UserDTO;
import com.example.entity.UserEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 用户控制器示例
 * 展示不同的日期时间格式化方法在实际应用中的使用
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    /**
     * 方法一：直接返回Entity（需要配置全局ObjectMapper）
     * 适用于整个项目统一格式化的场景
     */
    @GetMapping("/entity/{id}")
    public UserEntity getUserEntity(@PathVariable Long id) {
        // 模拟从数据库获取用户
        UserEntity user = new UserEntity("张三", LocalDateTime.now());
        user.setId(id);
        user.setBirthDate(LocalDateTime.of(1990, 5, 15, 0, 0));
        return user; // 会自动应用全局配置的格式化
    }

    /**
     * 方法二：返回DTO（推荐方式）
     * 适用于需要灵活控制返回数据格式的场景
     */
    @GetMapping("/dto/{id}")
    public UserDTO getUserDTO(@PathVariable Long id) {
        // 模拟从数据库获取用户
        UserEntity user = new UserEntity("李四", LocalDateTime.now());
        user.setId(id);
        user.setBirthDate(LocalDateTime.of(1992, 8, 20, 0, 0));
        
        // 转换为DTO，自动格式化日期时间
        return UserDTO.fromEntity(user);
    }

    /**
     * 批量获取用户列表
     */
    @GetMapping("/list")
    public List<UserDTO> getUserList() {
        List<UserEntity> entities = new ArrayList<>();
        
        // 模拟数据
        for (int i = 1; i <= 3; i++) {
            UserEntity user = new UserEntity("用户" + i, LocalDateTime.now().minusDays(i));
            user.setId((long) i);
            user.setBirthDate(LocalDateTime.of(1990 + i, i * 2, i * 5, 0, 0));
            entities.add(user);
        }
        
        // 转换为DTO列表
        List<UserDTO> dtoList = new ArrayList<>();
        for (UserEntity entity : entities) {
            dtoList.add(UserDTO.fromEntity(entity));
        }
        
        return dtoList;
    }

    /**
     * 创建用户
     * 接收前端传来的日期时间字符串
     */
    @PostMapping("/create")
    public UserDTO createUser(@RequestBody UserDTO userDTO) {
        // 将DTO转换为Entity
        UserEntity entity = userDTO.toEntity();
        entity.setCreateTime(LocalDateTime.now());
        entity.setUpdateTime(LocalDateTime.now());
        
        // 模拟保存到数据库后返回ID
        entity.setId(System.currentTimeMillis());
        
        // 返回格式化后的DTO
        return UserDTO.fromEntity(entity);
    }
}