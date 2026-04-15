package org.jiayou;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // 自动生成getter和setter方法, 以及toString方法和无参构造方法
@NoArgsConstructor // 自动生成无参构造方法
@AllArgsConstructor // 自动生成有参构造方法
public class Chezhu {
    private String name;
    private String id; //车牌号
    private String phone;


}
