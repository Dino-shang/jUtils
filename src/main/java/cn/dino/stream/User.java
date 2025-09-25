package cn.dino.stream;

import lombok.Data;

/**
 * @Author Dino
 * @Date 2025/9/24 08:02
 */
@Data
public class User {
    private String name;
    private Integer age;
    private String sex;
    private String address;
    private String phone;
    private String email;
    private String idCard;
    private String hobby;
    private String remark;
    private String createTime;
    private String updateTime;

    public User(String name, Integer age, String sex) {
        this.name = name;
        this.age = age;
        this.sex = sex;
    }
}
