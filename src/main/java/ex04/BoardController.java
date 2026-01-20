package ex04;

import ex04.anno.RequestMapping;
import ex04.anno.RestController;

@RestController
public class BoardController {

    @RequestMapping("/insert") // value만 사용시 키값 생략가능
    public void insert(){
        System.out.println("insert 호출");
    }

    @RequestMapping("/delete")
    public void delete(){
        System.out.println("delete 호출");
    }

    @RequestMapping("/update")
    public void update(){
        System.out.println("update 호출");
    }

    @RequestMapping("/select")
    public String select(){
        System.out.println("select 호출");
        return "apple";
    }
}
