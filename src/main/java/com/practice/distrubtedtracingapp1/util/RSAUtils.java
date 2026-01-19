package com.practice.distrubtedtracingapp1.util;

import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

public class RSAUtils {

    private static final String RSA_ALGO = "RSA";
    private static final String SHA256_RSA = "SHA256withRSA";


    // Sign data with private key
    public static String signData(String data, String privateKey) throws NoSuchAlgorithmException,
            InvalidKeyException, SignatureException, InvalidKeySpecException {
        Signature signature = Signature.getInstance(SHA256_RSA);
        signature.initSign(stringToPrivateKey(privateKey));
        signature.update(data.getBytes(StandardCharsets.UTF_8));
        byte[] signedBytes = signature.sign();
        return Base64.getUrlEncoder().encodeToString(signedBytes);
    }

    // Verify signature with public key
    public static boolean verifySignature(String data, String signatureStr, String publicKey) throws
            NoSuchAlgorithmException, InvalidKeyException, SignatureException, InvalidKeySpecException {
        Signature signature = Signature.getInstance(SHA256_RSA);
        signature.initVerify(stringToPublicKey(publicKey));
        signature.update(data.getBytes(StandardCharsets.UTF_8));
        byte[] signedBytes = Base64.getUrlDecoder().decode(signatureStr);
        return signature.verify(signedBytes);
    }

    public static PrivateKey stringToPrivateKey(String keyStr) throws NoSuchAlgorithmException, InvalidKeySpecException {
        byte[] bytes = Base64.getDecoder().decode(keyStr);
        PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(bytes);
        KeyFactory keyFactory = KeyFactory.getInstance(RSA_ALGO);
        return keyFactory.generatePrivate(spec);
    }

    public static PublicKey stringToPublicKey(String keyStr) throws NoSuchAlgorithmException, InvalidKeySpecException {
        byte[] keyBytes = Base64.getDecoder().decode(keyStr);
        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance(RSA_ALGO);
        return keyFactory.generatePublic(keySpec);
    }


    public static void main(String[] args) throws Exception {
        String requestURI="/api/v1/batch/account-validation";
        String  httpMethod="POST";
        String clientUniqueId = "coop-switch";
        String time ="2025-10-12T16:32:26.8441959";
        String body="{\"requestId\":\"REQ20251006123001\",\"batchName\":\"accounts validation batch\",\"clientId\":\"city-remit\",\"accounts\":[{\"targetAccountNumber\":\"100001\",\"targetBankCode\":\"13059000\",\"targetBranchCode\":\"BR001\",\"targetAccountName\":\"Aarav Sharma\",\"transactionAmount\":1500.5,\"transactionCurrency\":\"NPR\",\"memberCode\":\"city-remit\",\"validationRequestUniqueId\":\"VALREQ20251006A01\",\"transactionType\":\"FUND_TRANSFER\",\"transactionCategory\":\"INTERNAL\",\"mobileNumber\":\"9800000001\"},{\"targetAccountNumber\":\"100002\",\"targetBankCode\":\"12099000\",\"targetBranchCode\":\"BR001\",\"targetAccountName\":\"Pooja Koirala\",\"transactionAmount\":1500.5,\"transactionCurrency\":\"NPR\",\"memberCode\":\"city-remit\",\"validationRequestUniqueId\":\"VALREQ20251006A02\",\"transactionType\":\"FUND_TRANSFER\",\"transactionCategory\":\"INTERNAL\",\"mobileNumber\":\"9800000002\"},{\"targetAccountNumber\":\"100003\",\"targetBankCode\":\"12075000\",\"targetBranchCode\":\"BR002\",\"targetAccountName\":\"Suman Thapa\",\"transactionAmount\":1500.5,\"transactionCurrency\":\"NPR\",\"memberCode\":\"city-remit\",\"validationRequestUniqueId\":\"VALREQ20251006A03\",\"transactionType\":\"FUND_TRANSFER\",\"transactionCategory\":\"INTERNAL\",\"mobileNumber\":\"9800000003\"},{\"targetAccountNumber\":\"100004\",\"targetBankCode\":\"13059000\",\"targetBranchCode\":\"BR002\",\"targetAccountName\":\"Anjali Rai\",\"transactionAmount\":1500.5,\"transactionCurrency\":\"NPR\",\"memberCode\":\"city-remit\",\"validationRequestUniqueId\":\"VALREQ20251006A04\",\"transactionType\":\"FUND_TRANSFER\",\"transactionCategory\":\"INTERNAL\",\"mobileNumber\":\"9800000004\"},{\"targetAccountNumber\":\"100005\",\"targetBankCode\":\"12099000\",\"targetBranchCode\":\"BR003\",\"targetAccountName\":\"Dipesh Lama\",\"transactionAmount\":1500.5,\"transactionCurrency\":\"NPR\",\"memberCode\":\"city-remit\",\"validationRequestUniqueId\":\"VALREQ20251006A05\",\"transactionType\":\"FUND_TRANSFER\",\"transactionCategory\":\"INTERNAL\",\"mobileNumber\":\"9800000005\"},{\"targetAccountNumber\":\"100006\",\"targetBankCode\":\"12075000\",\"targetBranchCode\":\"BR003\",\"targetAccountName\":\"Kiran Tamang\",\"transactionAmount\":1500.5,\"transactionCurrency\":\"NPR\",\"memberCode\":\"city-remit\",\"validationRequestUniqueId\":\"VALREQ20251006A06\",\"transactionType\":\"FUND_TRANSFER\",\"transactionCategory\":\"INTERNAL\",\"mobileNumber\":\"9800000006\"},{\"targetAccountNumber\":\"100007\",\"targetBankCode\":\"13059000\",\"targetBranchCode\":\"BR004\",\"targetAccountName\":\"Manish Shrestha\",\"transactionAmount\":1500.5,\"transactionCurrency\":\"NPR\",\"memberCode\":\"city-remit\",\"validationRequestUniqueId\":\"VALREQ20251006A07\",\"transactionType\":\"FUND_TRANSFER\",\"transactionCategory\":\"INTERNAL\",\"mobileNumber\":\"9800000007\"},{\"targetAccountNumber\":\"100008\",\"targetBankCode\":\"12099000\",\"targetBranchCode\":\"BR004\",\"targetAccountName\":\"Bina Khadka\",\"transactionAmount\":1500.5,\"transactionCurrency\":\"NPR\",\"memberCode\":\"city-remit\",\"validationRequestUniqueId\":\"VALREQ20251006A08\",\"transactionType\":\"FUND_TRANSFER\",\"transactionCategory\":\"INTERNAL\",\"mobileNumber\":\"9800000008\"},{\"targetAccountNumber\":\"100009\",\"targetBankCode\":\"12075000\",\"targetBranchCode\":\"BR005\",\"targetAccountName\":\"Ramesh Poudel\",\"transactionAmount\":1500.5,\"transactionCurrency\":\"NPR\",\"memberCode\":\"city-remit\",\"validationRequestUniqueId\":\"VALREQ20251006A09\",\"transactionType\":\"FUND_TRANSFER\",\"transactionCategory\":\"INTERNAL\",\"mobileNumber\":\"9800000009\"}]}";

        String content = SignatureUtils.generateContentToBeSigned
                (requestURI,httpMethod,clientUniqueId,time,body);

        String privateKey = "MIIEvAIBADANBgkqhkiG9w0BAQEFAASCBKYwggSiAgEAAoIBAQC2VASEbKBkGCgzcZHlI+XJ/QCANLhZX/fNVNOSF5dF+VUEa6KMCpe+cXNSiu8ScQ74cT6e/b8y6L/+JRplwNRQv4DSiikxkIXajjtEyzrgghUdagKvPH7un2PnfznSGbskQW0gF152INVlVcC1/pedf5LRaoH/JAGwALhaJeaCmf16db04bcRryS2P8sAsLi5ZW1zKHsGms+tmUwaNF8WTudqcUajJEynbGVmcafue6+Rmi1zyY+rFM0yWh4DS/eVqEU3hCsv5Lwbuh/1mgTRUzB4cex+y2RRK9agELV+XbpE7TowYqxBtGmas/GXmyfB6FhF1cvh2JD+xF+QgRxm1AgMBAAECgf85sFu9iqE1Cm+t10FSPwl135dI+WVa4gKF9VD76Hr0qO89dtD3fmKE32CdvVfnfd4+vZYSuDbG5N3ai+LOTzTeV7lq5EwkYpX3kQkvux3l60LDC8fNqlZ/Ke9yT877qyiLUCg2/y3kMn9SkM9oxiUysCrEF+8Jy1q9VXz/CP7mU0mbmCNVuczFLsI4ERYgP5Wo1h6OCnRO0gV0VdFiZHqoOTgJzQjXtP6XpdZ52mCtQmMYQ4ovVnYqew9vwOrKWyZ2Rba3uEO8QHT2pIoGOgQJholZTtkP42Kbj5sKVZZOhd+KKLdeLruO/RGdYCENDGCd8dr/vdcXYyoECsTbw00CgYEAxXtYujeTAbPkbepoudhoU9wInnz4fHmO/7tYpWnEar2qPHEl5kyQpLo69JXxdZturAR+EkUwVxXt7FeZCq7eNjwfUbzMu8emPq4ZWZMX3SDjInqlBv9laXo7Jj7oqdN8OSgcV4YBjWdLCvgUesj6smMPxbuZwO+36xhWAtbO6ZcCgYEA7FskItUJvf16x9vRwC/zA933ybTwg0i4bGEo7RYExiLaSAIFmobO4v872ZKCd7J2soXrrmTlromHCAN4Z8ebIYhDmjKsvJUJwUAeCgOPI80QQY9dYDkGzAN3dmN7nZ2sPpfVvfgeId2azrz7sOEzBkJA2iBCBXw49IH7cvvvyJMCgYEAhc7cAeFiFIdFwkxQhYxitF+k326iGAVtpU3V9M7Dreexj57DJVa/sz4UcGGg6CVXSesJWWvUI03Slo+MPTbbjjgSqJmax6mxtUrWFmGai9Sa0mPzqdgnaN7PcUyy7U9FHp1VBuDf8GYK7PXHOqMvauvAZiSFO7uyDPPCY84VCSUCgYAJJkoS0x5qbWqYXAkVoIWOy8Pw2gFJg8In5+b2rpiGtwiuKu3emoNdxDWj6YkFazIvHQIPoTZG+GnyxHefxNlbhfPf/0AymK5k/b9r8dFTuHd9ojgiJnL96NByE83QPy9QyP3sObOo6fQ5NpWjtkQMZPovt3n2zmVCCdobDGeu4wKBgQCa4qMt23l0haFyO5WlbnU7w4bN5BhDd8Wu5Y9bUHWFFTCugASO8pSVwdic393AJvz8VNKZiXPz2rrPNNyvLaDIV339hQEFEKfTli7AKVjQz9Mykb7BAIQaO+snTnzVG00lRSINwyQwoQzmB2iZ8hjCH4q9rMzMMWJTsiJB2I3M3w==";
        String signature = signData(content,privateKey.replace("\\s+",""));

        String publicKey = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAtlQEhGygZBgoM3GR5SPlyf0AgDS4WV/3zVTTkheXRflVBGuijAqXvnFzUorvEnEO+HE+nv2/Mui//iUaZcDUUL+A0oopMZCF2o47RMs64IIVHWoCrzx+7p9j53850hm7JEFtIBdediDVZVXAtf6XnX+S0WqB/yQBsAC4WiXmgpn9enW9OG3Ea8ktj/LALC4uWVtcyh7BprPrZlMGjRfFk7nanFGoyRMp2xlZnGn7nuvkZotc8mPqxTNMloeA0v3lahFN4QrL+S8G7of9ZoE0VMweHHsfstkUSvWoBC1fl26RO06MGKsQbRpmrPxl5snwehYRdXL4diQ/sRfkIEcZtQIDAQAB";

        boolean verify = verifySignature(content,signature,publicKey.replace("\\s+",""));

        System.out.println("Signature :: " + signature);
        System.out.println("Verified :: " + verify);

    }

}
