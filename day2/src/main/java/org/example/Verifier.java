package org.example;

public class Verifier {
    public static String generateCode(int len) { //随机生成验证码，包含大小写字母和数字
        String code = "";
        for(int i=0;i<len;i++){
            int c=(int)(Math.random()*3);
            switch (c) {
                case 0: {
                    char ch = (char) (Math.random() * 26 + 'a');
                    code += ch;
                }
                case 1: {
                    char ch = (char) (Math.random() * 26 + 'A');
                    code += ch;
                }
                case 2: {
                    int num = (int) (Math.random() * 10);
                    code += num;
                }
            }
        }
        return code;
    }
}
