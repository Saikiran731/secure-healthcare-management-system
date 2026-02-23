package com.healthcare.encryption;
import javax.crypto.*;import java.util.Base64;
public class EncryptionService{
private static SecretKey key;
static{try{KeyGenerator g=KeyGenerator.getInstance("AES");g.init(256);key=g.generateKey();}catch(Exception e){}}
public static String encrypt(String d)throws Exception{
Cipher c=Cipher.getInstance("AES");
c.init(Cipher.ENCRYPT_MODE,key);
return Base64.getEncoder().encodeToString(c.doFinal(d.getBytes()));}}