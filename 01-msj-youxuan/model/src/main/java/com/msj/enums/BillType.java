package com.msj.enums;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.Getter;

@JSONType(serializeEnumAsJavaBean = true)
@Getter
public enum BillType {
    ORDER(0,"订单佣金"),
    WITHDRAW(1,"提现" ),
    REFUND(1,"订单退款" );

    @EnumValue
    private Integer code ;
    @JSONField(name = "comment")
    private String comment ;

    BillType(Integer code, String comment ){
        this.code=code;
        this.comment=comment;
    }
    // FastJSON 2.x 会自动识别这个静态方法作为反序列化方法
    public static BillType of(Integer code) {
        if (code == null) {
            return null;
        }
        for (BillType value : BillType.values()) {
            if (value.code.equals(code)) {
                return value;
            }
        }
        return null;
    }
}
