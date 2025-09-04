package cn.dino.other;

import cn.dino.test.model.User;

import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/**
 * @author Dino
 * @version 1.0
 * @date 2025/9/4 20:37
 * 根据实体中的字段进行排序，支持升序、降序
 */
public class EntityMapConverter {

    public static void main(String[] args) {
        User user = new User("Alice", 30, "alice@example.com");

        // 按字段名升序排序 (默认)
        System.out.println("--- 字段名升序排序 ---");
        Map<String, Object> ascendingMap = EntityMapConverter.convertToTreeMap(user, true);
        ascendingMap.forEach((key, value) -> System.out.println(key + ": " + value));
        /*
          输出:
          --- 字段名升序排序 ---
          age: 30
          email: alice@example.com
          name: Alice
        */

        System.out.println("\n--- 字段名降序排序 ---");
        // 按字段名降序排序
        Map<String, Object> descendingMap = EntityMapConverter.convertToTreeMap(user, false);
        descendingMap.forEach((key, value) -> System.out.println(key + ": " + value));
        /*
          输出:
          --- 字段名降序排序 ---
          name: Alice
          email: alice@example.com
          age: 30
        */
    }

    /**
     * 将实体类的字段名和字段值转换为 TreeMap，并支持按字段名进行排序。
     *
     * @param <T>       实体类类型
     * @param entity    要转换的实体类对象
     * @param ascending true 表示按字段名升序排序，false 表示按字段名降序排序
     * @return 包含字段名和字段值的 TreeMap
     */
    public static <T> TreeMap<String, Object> convertToTreeMap(T entity, boolean ascending) {
        if (entity == null) {
            return new TreeMap<>();
        }

        // 使用自定义的比较器来控制 TreeMap 的排序
        // 默认的自然顺序与逆序
        Comparator<String> comparator = ascending ? Comparator.naturalOrder() : Collections.reverseOrder();
        TreeMap<String, Object> treeMap = new TreeMap<>(comparator);

        // 获取实体类的所有字段
        Field[] fields = entity.getClass().getDeclaredFields();

        for (Field field : fields) {
            try {
                // 设置可访问性，以便访问私有字段
                field.setAccessible(true);
                // 获取字段名和字段值
                String fieldName = field.getName();
                Object fieldValue = field.get(entity);

                // 将字段名和字段值存入 TreeMap
                treeMap.put(fieldName, fieldValue);
            } catch (IllegalAccessException e) {
                // 处理访问异常，例如记录日志
                System.err.println("无法访问字段 " + field.getName() + " 的值: " + e.getMessage());
            }
        }
        return treeMap;
    }

}
