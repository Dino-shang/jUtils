package cn.dino.time;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

/**
 * @author Dino
 * @version 1.0
 * @date 2025/9/4 20:50
 */
public class UtcTimeUtils {

    // 默认UTC时间格式
    private static final DateTimeFormatter UTC_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneOffset.UTC);

    /**
     * 获取当前UTC时间
     *
     * @return 当前UTC时间字符串
     */
    public static String getCurrentUtcTime() {
        Instant now = Instant.now();
        return UTC_FORMATTER.format(now);
    }

    /**
     * 将本地时间转换为UTC时间字符串
     *
     * @param localDateTime 本地时间
     * @return UTC时间字符串
     */
    public static String toUtcString(LocalDateTime localDateTime) {
        Instant utcInstant = localDateTime.toInstant(ZoneOffset.UTC);
        return UTC_FORMATTER.format(utcInstant);
    }

    /**
     * 将UTC时间字符串转换为本地时间
     *
     * @param utcTimeStr UTC时间字符串
     * @return 本地时间LocalDateTime
     */
    public static LocalDateTime fromUtcString(String utcTimeStr) {
        Instant instant = Instant.from(UTC_FORMATTER.parse(utcTimeStr));
        return LocalDateTime.ofInstant(instant, ZoneOffset.systemDefault());
    }

    /**
     * 将UTC时间字符串转换为Instant
     *
     * @param utcTimeStr UTC时间字符串
     * @return Instant对象
     */
    public static Instant parseUtcInstant(String utcTimeStr) {
        return Instant.from(UTC_FORMATTER.parse(utcTimeStr));
    }

    /**
     * 将Instant转换为UTC时间字符串
     *
     * @param instant Instant对象
     * @return UTC时间字符串
     */
    public static String formatInstantToUtc(Instant instant) {
        return UTC_FORMATTER.format(instant);
    }
}
