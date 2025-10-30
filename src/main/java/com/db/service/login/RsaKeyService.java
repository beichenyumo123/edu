package com.db.service.login;


import com.db.pojo.login.RsaKeyPair;

import java.util.Map;

public interface RsaKeyService {


    Map<String,Object> getPublicKey();
    RsaKeyPair getRsaKeyPair();

}
