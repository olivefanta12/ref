package ex02;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class App {
    public static void main(String[] args) {
        // 키보드 입력 받을곳
        String uri = "/join";
        uri = uri.replace("/", "");

        BoardController con = new BoardController();

        // 1. 동적 클래스 분석
        Method[] methods = BoardController.class.getDeclaredMethods();
        for (Method m : methods){
            //System.out.println(m);
            try {
                if (m.getName().equals(uri)) {
                    m.invoke(con);
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
