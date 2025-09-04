package cn.dino.time;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Dino
 * @version 1.0
 * @date 2025/9/4 20:46
 */
public class TimeUtils {
    // 常用时间格式
    public static final String PATTERN_DEFAULT = "yyyy-MM-dd HH:mm:ss";
    public static final String PATTERN_DATE = "yyyy-MM-dd";
    public static final String PATTERN_TIME = "HH:mm:ss";
    public static final String PATTERN_SHORT_TIME = "HH:mm";
    public static final String PATTERN_CHINESE_DATE = "yyyy年MM月dd日";
    public static final String PATTERN_CHINESE_DATETIME = "yyyy年MM月dd日 HH时mm分ss秒";
    public static final String PATTERN_COMPACT = "yyyyMMddHHmmss";
    public static final String PATTERN_COMPACT_DATE = "yyyyMMdd";
    public static final String PATTERN_ISO = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";

    private static final Map<String, DateTimeFormatter> FORMATTER_CACHE = new HashMap<>();

    static {
        // 预初始化常用格式器
        FORMATTER_CACHE.put(PATTERN_DEFAULT, DateTimeFormatter.ofPattern(PATTERN_DEFAULT));
        FORMATTER_CACHE.put(PATTERN_DATE, DateTimeFormatter.ofPattern(PATTERN_DATE));
        FORMATTER_CACHE.put(PATTERN_TIME, DateTimeFormatter.ofPattern(PATTERN_TIME));
        FORMATTER_CACHE.put(PATTERN_CHINESE_DATE, DateTimeFormatter.ofPattern(PATTERN_CHINESE_DATE));
        FORMATTER_CACHE.put(PATTERN_CHINESE_DATETIME, DateTimeFormatter.ofPattern(PATTERN_CHINESE_DATETIME));
        FORMATTER_CACHE.put(PATTERN_COMPACT, DateTimeFormatter.ofPattern(PATTERN_COMPACT));
        FORMATTER_CACHE.put(PATTERN_COMPACT_DATE, DateTimeFormatter.ofPattern(PATTERN_COMPACT_DATE));
        FORMATTER_CACHE.put(PATTERN_ISO, DateTimeFormatter.ofPattern(PATTERN_ISO));
    }

    /**
     * 获取当前时间
     *
     * @return LocalDateTime 当前时间
     */
    public static LocalDateTime now() {
        return LocalDateTime.now();
    }

    /**
     * 获取当前日期
     *
     * @return LocalDate 当前日期
     */
    public static LocalDate today() {
        return LocalDate.now();
    }

    /**
     * 获取当前时间戳（毫秒）
     *
     * @return 当前时间戳
     */
    public static long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    /**
     * 获取当前时间戳（秒）
     *
     * @return 当前时间戳（秒）
     */
    public static long currentTimeSeconds() {
        return Instant.now().getEpochSecond();
    }

    /**
     * 格式化时间为字符串
     *
     * @param time    时间
     * @param pattern 格式模式
     * @return 格式化后的字符串
     */
    public static String format(LocalDateTime time, String pattern) {
        if (time == null) {
            return null;
        }
        DateTimeFormatter formatter = FORMATTER_CACHE.computeIfAbsent(pattern, DateTimeFormatter::ofPattern);
        return time.format(formatter);
    }

    /**
     * 格式化日期为字符串
     *
     * @param date    日期
     * @param pattern 格式模式
     * @return 格式化后的字符串
     */
    public static String format(LocalDate date, String pattern) {
        if (date == null) {
            return null;
        }
        DateTimeFormatter formatter = FORMATTER_CACHE.computeIfAbsent(pattern, DateTimeFormatter::ofPattern);
        return date.format(formatter);
    }

    /**
     * 解析字符串为时间
     *
     * @param timeStr 时间字符串
     * @param pattern 格式模式
     * @return LocalDateTime 时间对象
     */
    public static LocalDateTime parseDateTime(String timeStr, String pattern) {
        if (timeStr == null || timeStr.trim().isEmpty()) {
            return null;
        }
        DateTimeFormatter formatter = FORMATTER_CACHE.computeIfAbsent(pattern, DateTimeFormatter::ofPattern);
        return LocalDateTime.parse(timeStr, formatter);
    }

    /**
     * 解析字符串为日期
     *
     * @param dateStr 日期字符串
     * @param pattern 格式模式
     * @return LocalDate 日期对象
     */
    public static LocalDate parseDate(String dateStr, String pattern) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        DateTimeFormatter formatter = FORMATTER_CACHE.computeIfAbsent(pattern, DateTimeFormatter::ofPattern);
        return LocalDate.parse(dateStr, formatter);
    }

    /**
     * 时间戳转LocalDateTime
     *
     * @param timestamp 时间戳（毫秒）
     * @return LocalDateTime
     */
    public static LocalDateTime ofTimestamp(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault());
    }

    /**
     * LocalDateTime转时间戳
     *
     * @param time 时间
     * @return 时间戳（毫秒）
     */
    public static long toTimestamp(LocalDateTime time) {
        return time.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    /**
     * Date转LocalDateTime
     *
     * @param date Date对象
     * @return LocalDateTime
     */
    public static LocalDateTime toLocalDateTime(Date date) {
        return LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
    }

    /**
     * LocalDateTime转Date
     *
     * @param time LocalDateTime对象
     * @return Date
     */
    public static Date toDate(LocalDateTime time) {
        return Date.from(time.atZone(ZoneId.systemDefault()).toInstant());
    }

    /**
     * 获取指定时间的开始时间（00:00:00）
     *
     * @param time 时间
     * @return 当天的开始时间
     */
    public static LocalDateTime atStartOfDay(LocalDateTime time) {
        return time.toLocalDate().atStartOfDay();
    }

    /**
     * 获取指定时间的结束时间（23:59:59.999999999）
     *
     * @param time 时间
     * @return 当天的结束时间
     */
    public static LocalDateTime atEndOfDay(LocalDateTime time) {
        return time.toLocalDate().atTime(LocalTime.MAX);
    }

    /**
     * 获取指定日期的开始时间（00:00:00）
     *
     * @param date 日期
     * @return 当天的开始时间
     */
    public static LocalDateTime atStartOfDay(LocalDate date) {
        return date.atStartOfDay();
    }

    /**
     * 获取指定日期的结束时间（23:59:59.999999999）
     *
     * @param date 日期
     * @return 当天的结束时间
     */
    public static LocalDateTime atEndOfDay(LocalDate date) {
        return date.atTime(LocalTime.MAX);
    }

    /**
     * 获取本周的第一天（周一）
     *
     * @param time 时间
     * @return 本周的第一天
     */
    public static LocalDateTime atStartOfWeek(LocalDateTime time) {
        return time.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
                .toLocalDate().atStartOfDay();
    }

    /**
     * 获取本周的最后一天（周日）
     *
     * @param time 时间
     * @return 本周的最后一天
     */
    public static LocalDateTime atEndOfWeek(LocalDateTime time) {
        return time.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY))
                .toLocalDate().atTime(LocalTime.MAX);
    }

    /**
     * 获取本月的第一天
     *
     * @param time 时间
     * @return 本月的第一天
     */
    public static LocalDateTime atStartOfMonth(LocalDateTime time) {
        return time.with(TemporalAdjusters.firstDayOfMonth())
                .toLocalDate().atStartOfDay();
    }

    /**
     * 获取本月的最后一天
     *
     * @param time 时间
     * @return 本月的最后一天
     */
    public static LocalDateTime atEndOfMonth(LocalDateTime time) {
        return time.with(TemporalAdjusters.lastDayOfMonth())
                .toLocalDate().atTime(LocalTime.MAX);
    }

    /**
     * 获取本年的第一天
     *
     * @param time 时间
     * @return 本年的第一天
     */
    public static LocalDateTime atStartOfYear(LocalDateTime time) {
        return time.with(TemporalAdjusters.firstDayOfYear())
                .toLocalDate().atStartOfDay();
    }

    /**
     * 获取本年的最后一天
     *
     * @param time 时间
     * @return 本年的最后一天
     */
    public static LocalDateTime atEndOfYear(LocalDateTime time) {
        return time.with(TemporalAdjusters.lastDayOfYear())
                .toLocalDate().atTime(LocalTime.MAX);
    }

    /**
     * 时间增加
     *
     * @param time   时间
     * @param amount 数量
     * @param unit   单位（ChronoUnit中的常量）
     * @return 增加后的时间
     */
    public static LocalDateTime plus(LocalDateTime time, long amount, java.time.temporal.ChronoUnit unit) {
        return time.plus(amount, unit);
    }

    /**
     * 时间减少
     *
     * @param time   时间
     * @param amount 数量
     * @param unit   单位（ChronoUnit中的常量）
     * @return 减少后的时间
     */
    public static LocalDateTime minus(LocalDateTime time, long amount, java.time.temporal.ChronoUnit unit) {
        return time.minus(amount, unit);
    }

    /**
     * 计算两个时间之间的差值
     *
     * @param start 开始时间
     * @param end   结束时间
     * @param unit  单位（ChronoUnit中的常量）
     * @return 差值
     */
    public static long between(LocalDateTime start, LocalDateTime end, java.time.temporal.ChronoUnit unit) {
        return unit.between(start, end);
    }

    /**
     * 计算两个时间之间的天数差
     *
     * @param start 开始时间
     * @param end   结束时间
     * @return 天数差
     */
    public static long daysBetween(LocalDateTime start, LocalDateTime end) {
        return between(start, end, java.time.temporal.ChronoUnit.DAYS);
    }

    /**
     * 计算两个时间之间的小时差
     *
     * @param start 开始时间
     * @param end   结束时间
     * @return 小时差
     */
    public static long hoursBetween(LocalDateTime start, LocalDateTime end) {
        return between(start, end, java.time.temporal.ChronoUnit.HOURS);
    }

    /**
     * 计算两个时间之间的分钟差
     *
     * @param start 开始时间
     * @param end   结束时间
     * @return 分钟差
     */
    public static long minutesBetween(LocalDateTime start, LocalDateTime end) {
        return between(start, end, java.time.temporal.ChronoUnit.MINUTES);
    }

    /**
     * 计算两个时间之间的秒数差
     *
     * @param start 开始时间
     * @param end   结束时间
     * @return 秒数差
     */
    public static long secondsBetween(LocalDateTime start, LocalDateTime end) {
        return between(start, end, java.time.temporal.ChronoUnit.SECONDS);
    }

    /**
     * 判断是否为闰年
     *
     * @param year 年份
     * @return 是否为闰年
     */
    public static boolean isLeapYear(int year) {
        return Year.of(year).isLeap();
    }

    /**
     * 获取指定年份和月份的天数
     *
     * @param year  年份
     * @param month 月份
     * @return 天数
     */
    public static int getDaysInMonth(int year, int month) {
        YearMonth yearMonth = YearMonth.of(year, month);
        return yearMonth.lengthOfMonth();
    }

    /**
     * 获取星期几（中文）
     *
     * @param time 时间
     * @return 星期几
     */
    public static String getDayOfWeekChinese(LocalDateTime time) {
        DayOfWeek dayOfWeek = time.getDayOfWeek();
        switch (dayOfWeek) {
            case MONDAY:
                return "星期一";
            case TUESDAY:
                return "星期二";
            case WEDNESDAY:
                return "星期三";
            case THURSDAY:
                return "星期四";
            case FRIDAY:
                return "星期五";
            case SATURDAY:
                return "星期六";
            case SUNDAY:
                return "星期日";
            default:
                return "";
        }
    }

    /**
     * 获取星期几（英文缩写）
     *
     * @param time 时间
     * @return 星期几
     */
    public static String getDayOfWeekShort(LocalDateTime time) {
        return time.getDayOfWeek().toString().substring(0, 3);
    }

    /**
     * 判断时间是否在某个时间范围内
     *
     * @param time  时间
     * @param start 开始时间
     * @param end   结束时间
     * @return 是否在范围内
     */
    public static boolean isBetween(LocalDateTime time, LocalDateTime start, LocalDateTime end) {
        return !time.isBefore(start) && !time.isAfter(end);
    }

    /**
     * 获取年龄
     *
     * @param birthDate 出生日期
     * @return 年龄
     */
    public static int getAge(LocalDate birthDate) {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    /**
     * 获取时间段的友好显示
     *
     * @param time 时间
     * @return 友好显示字符串
     */
    public static String getFriendlyTime(LocalDateTime time) {
        LocalDateTime now = LocalDateTime.now();
        long seconds = between(time, now, java.time.temporal.ChronoUnit.SECONDS);

        if (seconds < 60) {
            return "刚刚";
        } else if (seconds < 3600) {
            return (seconds / 60) + "分钟前";
        } else if (seconds < 86400) {
            return (seconds / 3600) + "小时前";
        } else if (seconds < 2592000) { // 30天
            return (seconds / 86400) + "天前";
        } else if (seconds < 31536000) { // 365天
            return (seconds / 2592000) + "个月前";
        } else {
            return (seconds / 31536000) + "年前";
        }
    }

    /**
     * 测试方法
     */
    public static void main(String[] args) {
        // 获取当前时间
        LocalDateTime now = now();
        System.out.println("当前时间: " + format(now, PATTERN_DEFAULT));

        // 格式化时间
        System.out.println("中文格式: " + format(now, PATTERN_CHINESE_DATETIME));

        // 解析时间
        String timeStr = "2023-05-15 14:30:00";
        LocalDateTime parsedTime = parseDateTime(timeStr, PATTERN_DEFAULT);
        System.out.println("解析时间: " + format(parsedTime, PATTERN_CHINESE_DATETIME));

        // 时间戳转换
        long timestamp = currentTimeMillis();
        System.out.println("当前时间戳: " + timestamp);
        System.out.println("时间戳转时间: " + format(ofTimestamp(timestamp), PATTERN_DEFAULT));

        // 获取开始和结束时间
        System.out.println("今天开始时间: " + format(atStartOfDay(now), PATTERN_DEFAULT));
        System.out.println("今天结束时间: " + format(atEndOfDay(now), PATTERN_DEFAULT));
        System.out.println("本周开始时间: " + format(atStartOfWeek(now), PATTERN_DEFAULT));
        System.out.println("本周结束时间: " + format(atEndOfWeek(now), PATTERN_DEFAULT));

        // 时间计算
        LocalDateTime tomorrow = plus(now, 1, java.time.temporal.ChronoUnit.DAYS);
        System.out.println("明天: " + format(tomorrow, PATTERN_DEFAULT));

        LocalDateTime yesterday = minus(now, 1, java.time.temporal.ChronoUnit.DAYS);
        System.out.println("昨天: " + format(yesterday, PATTERN_DEFAULT));

        // 时间差计算
        long days = daysBetween(parsedTime, now);
        System.out.println("时间差(天): " + days);

        // 闰年判断
        int year = 2024;
        System.out.println(year + "年是闰年吗? " + isLeapYear(year));

        // 月份天数
        System.out.println(year + "年2月有 " + getDaysInMonth(year, 2) + "天");

        // 星期几
        System.out.println("今天是: " + getDayOfWeekChinese(now));

        // 年龄计算
        LocalDate birthDate = LocalDate.of(1990, 5, 15);
        System.out.println("年龄: " + getAge(birthDate));

        // 友好时间显示
        LocalDateTime recentTime = minus(now, 2, java.time.temporal.ChronoUnit.HOURS);
        System.out.println("友好时间: " + getFriendlyTime(recentTime));
    }
}
