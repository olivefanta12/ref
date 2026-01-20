package ex04;

import ex04.anno.RequestMapping;
import ex04.anno.RestController;

import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URISyntaxException;
import java.net.URL;

public class App {
    // 1. 동적 클래스 분석
    static void findUri(String uri){
        Method[] methods = BoardController.class.getDeclaredMethods();
        for (Method m : methods){
            RequestMapping rm = m.getDeclaredAnnotation(RequestMapping.class);
            if (rm.value().equals(uri)){
                try {
                    Object res = m.invoke(null);
                    System.out.println("응답 버퍼 : "+res);
                } catch (Exception e) {
                    e.printStackTrace(); // 피범벅
                }
            }
        }
    }
    public static void main(String[] args) throws URISyntaxException, ClassNotFoundException {
        // 키보드 입력 받을곳
        String uri = "/select";

        // 2. 패키지 스캔
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        URL packageUrl = classLoader.getResource("ex04");
        File ex04Folder = new File(packageUrl.toURI());
        File[] files = ex04Folder.listFiles(); //anno, App, BoardController, UserController

        // 3. 찾은거 검증
        for (File f : files) {
//            System.out.println(f.getName());
            if (f.getName().endsWith(".class")){
             String className = "ex04."+f.getName().replace(".class", ""); // ex04.BoardController, ex04.UserController
             Class cls = Class.forName(className); // JVM 문자열로 클래스 로딩

//                System.out.println(cls);
                if (cls.isAnnotationPresent(RestController.class)){
                    System.out.println(cls);                }
            }
        }
    }
}
