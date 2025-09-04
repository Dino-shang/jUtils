package cn.dino.other;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Random;
import java.util.UUID;

/**
 * @author Dino
 * @version 1.0
 * @date 2025/9/4 20:45
 */
public class UuidUtils {


    private static final Random RANDOM = new Random();

    /**
     * 生成随机 UUID（标准格式，带连字符）
     *
     * @return 标准格式的 UUID 字符串
     */
    public static String randomUUID() {
        return UUID.randomUUID().toString();
    }

    /**
     * 生成随机 UUID（不带连字符）
     *
     * @return 不带连字符的 UUID 字符串
     */
    public static String randomUUIDWithoutHyphens() {
        return UUID.randomUUID().toString().replaceAll("-", "");
    }

    /**
     * 生成短 UUID（Base64 编码，22字符）
     *
     * @return 短 UUID 字符串（22字符）
     */
    public static String shortUUID() {
        UUID uuid = UUID.randomUUID();
        byte[] bytes = new byte[16];
        long msb = uuid.getMostSignificantBits();
        long lsb = uuid.getLeastSignificantBits();

        for (int i = 0; i < 8; i++) {
            bytes[i] = (byte) (msb >>> 8 * (7 - i));
        }
        for (int i = 8; i < 16; i++) {
            bytes[i] = (byte) (lsb >>> 8 * (15 - i));
        }

        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    /**
     * 生成更短的 UUID（Base64 编码，去除前2字符，20字符）
     *
     * @return 更短的 UUID 字符串（20字符）
     */
    public static String shorterUUID() {
        String shortUUID = shortUUID();
        return shortUUID.substring(2); // 去除前两个字符
    }

    /**
     * 基于名称生成 UUID（版本3，MD5哈希）
     *
     * @param name 名称
     * @return 基于名称的 UUID
     */
    public static UUID nameUUIDFromString(String name) {
        return UUID.nameUUIDFromBytes(name.getBytes());
    }

    /**
     * 基于名称生成 UUID（版本5，SHA-1哈希）
     * 注意：Java标准库不支持版本5UUID，需要自定义实现
     *
     * @param name 名称
     * @return 基于名称的 UUID（版本5）
     */
    public static UUID nameUUIDFromStringSHA1(String name) {
        try {
            byte[] bytes = name.getBytes();
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] digest = md.digest(bytes);

            // 设置版本号为5
            digest[6] &= 0x0F;
            digest[6] |= 0x50;

            // 设置变体
            digest[8] &= 0x3F;
            digest[8] |= 0x80;

            long msb = 0;
            long lsb = 0;

            for (int i = 0; i < 8; i++) {
                msb = (msb << 8) | (digest[i] & 0xff);
            }

            for (int i = 8; i < 16; i++) {
                lsb = (lsb << 8) | (digest[i] & 0xff);
            }

            return new UUID(msb, lsb);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-1 algorithm not available", e);
        }
    }

    /**
     * 生成时间序 UUID（版本1，基于时间）
     * 注意：这不是真正的版本1 UUID，而是模拟实现
     *
     * @return 时间序 UUID
     */
    public static UUID timeBasedUUID() {
        long time = System.currentTimeMillis();
        long nanos = System.nanoTime();

        long timeLow = (time & 0xFFFFFFFFL) << 32;
        long timeMid = ((time >> 32) & 0xFFFF) << 16;
        long timeHi = ((time >> 48) & 0x0FFF);

        long mostSigBits = timeLow | timeMid | 0x1000L | timeHi; // 设置版本为1

        long leastSigBits = nanos & 0x3FFFFFFFFFFFFFFFL;
        leastSigBits |= 0x8000000000000000L; // 设置变体

        return new UUID(mostSigBits, leastSigBits);
    }

    /**
     * 生成随机 UUID（带前缀）
     *
     * @param prefix 前缀
     * @return 带前缀的 UUID
     */
    public static String prefixedUUID(String prefix) {
        return prefix + "_" + randomUUIDWithoutHyphens();
    }

    /**
     * 生成指定长度的随机字符串（仅字母数字）
     *
     * @param length 长度
     * @return 随机字符串
     */
    public static String randomAlphanumeric(int length) {
        if (length <= 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int choice = RANDOM.nextInt(3);
            switch (choice) {
                case 0:
                    sb.append((char) ('a' + RANDOM.nextInt(26)));
                    break;
                case 1:
                    sb.append((char) ('A' + RANDOM.nextInt(26)));
                    break;
                case 2:
                    sb.append((char) ('0' + RANDOM.nextInt(10)));
                    break;
            }
        }
        return sb.toString();
    }

    /**
     * 验证字符串是否为有效的 UUID
     *
     * @param uuid 要验证的字符串
     * @return 是否为有效的 UUID
     */
    public static boolean isValidUUID(String uuid) {
        if (uuid == null) {
            return false;
        }

        try {
            // 尝试解析
            UUID.fromString(uuid);
            return true;
        } catch (IllegalArgumentException e) {
            // 检查是否是无连字符格式
            if (uuid.length() == 32) {
                try {
                    // 尝试添加连字符后解析
                    String withDashes = uuid.replaceFirst(
                            "(\\p{XDigit}{8})(\\p{XDigit}{4})(\\p{XDigit}{4})(\\p{XDigit}{4})(\\p{XDigit}+)",
                            "$1-$2-$3-$4-$5");
                    UUID.fromString(withDashes);
                    return true;
                } catch (IllegalArgumentException ex) {
                    return false;
                }
            }
            return false;
        }
    }

    /**
     * 从字符串生成 UUID（支持带连字符和不带连字符的格式）
     *
     * @param uuidString UUID 字符串
     * @return UUID 对象
     * @throws IllegalArgumentException 如果字符串不是有效的 UUID
     */
    public static UUID fromString(String uuidString) {
        if (uuidString == null) {
            throw new IllegalArgumentException("UUID string cannot be null");
        }

        // 如果已经包含连字符，直接解析
        if (uuidString.contains("-")) {
            return UUID.fromString(uuidString);
        }

        // 如果不包含连字符，尝试添加连字符后解析
        if (uuidString.length() == 32) {
            String withDashes = uuidString.replaceFirst(
                    "(\\p{XDigit}{8})(\\p{XDigit}{4})(\\p{XDigit}{4})(\\p{XDigit}{4})(\\p{XDigit}+)",
                    "$1-$2-$3-$4-$5");
            return UUID.fromString(withDashes);
        }

        throw new IllegalArgumentException("Invalid UUID string: " + uuidString);
    }

    /**
     * 获取 UUID 的版本号
     *
     * @param uuid UUID 对象
     * @return 版本号，如果无法确定返回 -1
     */
    public static int getVersion(UUID uuid) {
        return (int) ((uuid.version() >> 12) & 0x0F);
    }

    /**
     * 获取 UUID 的变体
     *
     * @param uuid UUID 对象
     * @return 变体号
     */
    public static int getVariant(UUID uuid) {
        long variant = uuid.variant();
        if ((variant & 0x8000000000000000L) == 0) {
            return 0; // NCS backward compatibility
        } else if ((variant & 0x4000000000000000L) == 0) {
            return 2; // RFC 4122
        } else if ((variant & 0x2000000000000000L) == 0) {
            return 6; // Microsoft Corporation
        } else {
            return 7; // Reserved for future definition
        }
    }

    /**
     * 生成批量 UUID
     *
     * @param count 数量
     * @return UUID 数组
     */
    public static String[] generateBatch(int count) {
        if (count <= 0) {
            return new String[0];
        }

        String[] uuids = new String[count];
        for (int i = 0; i < count; i++) {
            uuids[i] = randomUUID();
        }
        return uuids;
    }

    /**
     * 测试方法
     */
    public static void main(String[] args) {
        System.out.println("随机 UUID (标准格式): " + randomUUID());
        System.out.println("随机 UUID (无连字符): " + randomUUIDWithoutHyphens());
        System.out.println("短 UUID (22字符): " + shortUUID());
        System.out.println("更短 UUID (20字符): " + shorterUUID());
        System.out.println("基于名称的 UUID (MD5): " + nameUUIDFromString("example.com"));
        System.out.println("基于名称的 UUID (SHA-1): " + nameUUIDFromStringSHA1("example.com"));
        System.out.println("时间序 UUID: " + timeBasedUUID());
        System.out.println("带前缀 UUID: " + prefixedUUID("user"));
        System.out.println("随机字母数字字符串: " + randomAlphanumeric(16));

        String testUUID = randomUUID();
        System.out.println("验证 UUID '" + testUUID + "': " + isValidUUID(testUUID));
        System.out.println("验证无效字符串: " + isValidUUID("not-a-uuid"));

        UUID uuidObj = fromString(testUUID.replaceAll("-", ""));
        System.out.println("从无连字符字符串解析 UUID: " + uuidObj);
        System.out.println("UUID 版本: " + getVersion(uuidObj));
        System.out.println("UUID 变体: " + getVariant(uuidObj));

        System.out.println("批量生成 3 个 UUID:");
        String[] batch = generateBatch(3);
        for (String uuid : batch) {
            System.out.println("  " + uuid);
        }
    }

}
