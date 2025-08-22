package com.msj.enums;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.Getter;

@JSONType(serializeEnumAsJavaBean = true)
@Getter
public enum UserType {
    USER(0,"会员"),
    LEADER(1,"团长" );

    @EnumValue
    private Integer code ;
    @JSONField(name = "comment")
    private String comment ;

    UserType(Integer code, String comment ){
        this.code=code;
        this.comment=comment;
    }
    // FastJSON 2.x 会自动识别这个静态方法作为反序列化方法
    public static UserType of(Integer code) {
        if (code == null) {
            return null;
        }
        for (UserType value : UserType.values()) {
            if (value.code.equals(code)) {
                return value;
            }
        }
        return null;
    }
}