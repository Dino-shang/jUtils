package cn.dino.test.model;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @author Dino
 * @version 1.0
 * @date 2025/9/4 20:38
 */
@Data
@AllArgsConstructor
public class User {
    private String name;
    private int age;
    private String email;
}
