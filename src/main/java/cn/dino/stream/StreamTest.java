package cn.dino.stream;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/**
 * @Author Dino
 * @Date 2025/9/24 08:02
 */
public class StreamTest {

    public static void main(String[] args) {
        // 创建测试数据
        List<User> users = Arrays.asList(
                new User("张三", 25, "男"),
                new User("李四", 30, "女"),
                new User("王五", 20, "男"),
                new User("赵六", 35, "女"),
                new User("钱七", 28, "男"),
                new User("孙八", 22, "女")
        );

        Stream<User> userStream = users.stream(); // 创建普通流
        Stream<User> parallelStream = users.parallelStream(); // 创建并行流
//        userStream.forEach(System.out::println);
//        parallelStream.forEach(System.out::println);
//        userStream.filter(name-> name.getAge() > 25).forEach(System.out::println);

//        users.stream().filter(user -> user.getAge() > 20).forEach(System.out::println);

        Stream<User> generateStream = Stream.generate(() -> new User("随机用户", 30, "男")).limit(10_000_000);
        generateStream.forEach(System.out::println);
    }

}
