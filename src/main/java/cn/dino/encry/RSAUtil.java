package cn.dino.encry;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import java.security.*;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

/**
 * @author Dino
 * @version 1.0
 * @date 2025/9/4 20:34
 * RSA加密解密工具类
 * 支持：密钥生成、公钥加密、私钥解密、私钥加密、公钥解密、签名验证
 */
public class RSAUtil {


    /**
     * 密钥算法名称
     */
    private static final String KEY_ALGORITHM = "RSA";

    /**
     * 签名算法名称
     */
    private static final String SIGNATURE_ALGORITHM = "SHA256withRSA";

    /**
     * RSA密钥长度
     * 默认1024位，密钥长度必须是64的倍数，在512到65536位之间
     */
    private static final int KEY_SIZE = 2048;

    /**
     * 生成密钥对
     *
     * @return 包含公钥和私钥的Map
     * @throws Exception 异常信息
     */
    public static Map<String, String> generateKeyPair() throws Exception {
        KeyPairGenerator keyPairGen = KeyPairGenerator.getInstance(KEY_ALGORITHM);
        keyPairGen.initialize(KEY_SIZE);
        KeyPair keyPair = keyPairGen.generateKeyPair();
        PublicKey publicKey = keyPair.getPublic();
        PrivateKey privateKey = keyPair.getPrivate();

        Map<String, String> keyMap = new HashMap<>(2);
        keyMap.put("publicKey", Base64.getEncoder().encodeToString(publicKey.getEncoded()));
        keyMap.put("privateKey", Base64.getEncoder().encodeToString(privateKey.getEncoded()));

        return keyMap;
    }

    /**
     * 公钥加密
     *
     * @param data      待加密数据
     * @param publicKey 公钥字符串（Base64编码）
     * @return 加密后的Base64编码字符串
     * @throws Exception 异常信息
     */
    public static String encryptByPublicKey(String data, String publicKey) throws Exception {
        byte[] keyBytes = Base64.getDecoder().decode(publicKey);
        X509EncodedKeySpec x509KeySpec = new X509EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance(KEY_ALGORITHM);
        PublicKey pubKey = keyFactory.generatePublic(x509KeySpec);

        Cipher cipher = Cipher.getInstance(keyFactory.getAlgorithm());
        cipher.init(Cipher.ENCRYPT_MODE, pubKey);

        return Base64.getEncoder().encodeToString(cipher.doFinal(data.getBytes()));
    }

    /**
     * 私钥解密
     *
     * @param encryptedData 已加密数据（Base64编码）
     * @param privateKey    私钥字符串（Base64编码）
     * @return 解密后的字符串
     * @throws Exception 异常信息
     */
    public static String decryptByPrivateKey(String encryptedData, String privateKey) throws Exception {
        byte[] keyBytes = Base64.getDecoder().decode(privateKey);
        PKCS8EncodedKeySpec pkcs8KeySpec = new PKCS8EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance(KEY_ALGORITHM);
        PrivateKey priKey = keyFactory.generatePrivate(pkcs8KeySpec);

        Cipher cipher = Cipher.getInstance(keyFactory.getAlgorithm());
        cipher.init(Cipher.DECRYPT_MODE, priKey);

        byte[] decryptedData = cipher.doFinal(Base64.getDecoder().decode(encryptedData));
        return new String(decryptedData);
    }

    /**
     * 私钥加密
     *
     * @param data       待加密数据
     * @param privateKey 私钥字符串（Base64编码）
     * @return 加密后的Base64编码字符串
     * @throws Exception 异常信息
     */
    public static String encryptByPrivateKey(String data, String privateKey) throws Exception {
        byte[] keyBytes = Base64.getDecoder().decode(privateKey);
        PKCS8EncodedKeySpec pkcs8KeySpec = new PKCS8EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance(KEY_ALGORITHM);
        PrivateKey priKey = keyFactory.generatePrivate(pkcs8KeySpec);

        Cipher cipher = Cipher.getInstance(keyFactory.getAlgorithm());
        cipher.init(Cipher.ENCRYPT_MODE, priKey);

        return Base64.getEncoder().encodeToString(cipher.doFinal(data.getBytes()));
    }

    /**
     * 公钥解密
     *
     * @param encryptedData 已加密数据（Base64编码）
     * @param publicKey     公钥字符串（Base64编码）
     * @return 解密后的字符串
     * @throws Exception 异常信息
     */
    public static String decryptByPublicKey(String encryptedData, String publicKey) throws Exception {
        byte[] keyBytes = Base64.getDecoder().decode(publicKey);
        X509EncodedKeySpec x509KeySpec = new X509EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance(KEY_ALGORITHM);
        PublicKey pubKey = keyFactory.generatePublic(x509KeySpec);

        Cipher cipher = Cipher.getInstance(keyFactory.getAlgorithm());
        cipher.init(Cipher.DECRYPT_MODE, pubKey);

        byte[] decryptedData = cipher.doFinal(Base64.getDecoder().decode(encryptedData));
        return new String(decryptedData);
    }

    /**
     * 使用私钥对数据进行签名
     *
     * @param data       待签名数据
     * @param privateKey 私钥字符串（Base64编码）
     * @return 签名结果（Base64编码）
     * @throws Exception 异常信息
     */
    public static String sign(String data, String privateKey) throws Exception {
        byte[] keyBytes = Base64.getDecoder().decode(privateKey);
        PKCS8EncodedKeySpec pkcs8KeySpec = new PKCS8EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance(KEY_ALGORITHM);
        PrivateKey priKey = keyFactory.generatePrivate(pkcs8KeySpec);

        Signature signature = Signature.getInstance(SIGNATURE_ALGORITHM);
        signature.initSign(priKey);
        signature.update(data.getBytes());

        return Base64.getEncoder().encodeToString(signature.sign());
    }

    /**
     * 使用公钥验证签名
     *
     * @param data      原始数据
     * @param publicKey 公钥字符串（Base64编码）
     * @param sign      签名结果（Base64编码）
     * @return 验证结果
     * @throws Exception 异常信息
     */
    public static boolean verify(String data, String publicKey, String sign) throws Exception {
        byte[] keyBytes = Base64.getDecoder().decode(publicKey);
        X509EncodedKeySpec x509KeySpec = new X509EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance(KEY_ALGORITHM);
        PublicKey pubKey = keyFactory.generatePublic(x509KeySpec);

        Signature signature = Signature.getInstance(SIGNATURE_ALGORITHM);
        signature.initVerify(pubKey);
        signature.update(data.getBytes());

        return signature.verify(Base64.getDecoder().decode(sign));
    }

    /**
     * 测试方法
     */
    public static void main(String[] args) {
        try {
            // 生成密钥对
            Map<String, String> keyMap = generateKeyPair();
            String publicKey = keyMap.get("publicKey");
            String privateKey = keyMap.get("privateKey");

            System.out.println("公钥: " + publicKey);
            System.out.println("私钥: " + privateKey);

            // 测试数据
            String originalData = "Hello, RSA加密测试!";
            System.out.println("原始数据: " + originalData);

            // 公钥加密，私钥解密
            String encryptedData = encryptByPublicKey(originalData, publicKey);
            System.out.println("公钥加密后: " + encryptedData);

            String decryptedData = decryptByPrivateKey(encryptedData, privateKey);
            System.out.println("私钥解密后: " + decryptedData);

            // 私钥加密，公钥解密
            String encryptedData2 = encryptByPrivateKey(originalData, privateKey);
            System.out.println("私钥加密后: " + encryptedData2);

            String decryptedData2 = decryptByPublicKey(encryptedData2, publicKey);
            System.out.println("公钥解密后: " + decryptedData2);

            // 签名验证
            String sign = sign(originalData, privateKey);
            System.out.println("签名结果: " + sign);

            boolean verifyResult = verify(originalData, publicKey, sign);
            System.out.println("签名验证结果: " + verifyResult);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
