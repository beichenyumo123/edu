package com.db.pojo.login;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class RsaKeyPair {
    private String publicKey;
    private String privateKey;
    private Integer length;

    @Override
    public String toString() {
        return "RsaKeyPair{" +
                "publicKey='" + publicKey + '\'' +
                ", privateKey='" + privateKey + '\'' +
                ", length=" + length +
                '}';
    }
}
