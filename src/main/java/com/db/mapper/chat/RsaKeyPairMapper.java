package com.db.mapper.chat;

import com.db.pojo.login.RsaKeyPair;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;


@Mapper
public interface RsaKeyPairMapper {
    @Select("SELECT rsa_key_pair.public_key,rsa_key_pair.private_key FROM rsa_key_pair WHERE id=#{id}")
    RsaKeyPair findKeyPair(Integer id);

    @Insert("INSERT INTO rsa_key_pair(public_key, private_key, key_size) VALUES (#{publicKey},#{privateKey},#{length})")
    Integer insertKeyPair(RsaKeyPair rsaKeyPair);
}
