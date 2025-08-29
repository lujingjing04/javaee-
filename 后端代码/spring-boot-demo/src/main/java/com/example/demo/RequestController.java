package com.example.demo;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@RequestMapping("/request")
@RestController
public class RequestController {
    //单个参数
    @RequestMapping("/login")
    public String login(String name){
        return "接收参数name：" +name;
    }
    //基本类型接收参数
    @RequestMapping("/m1")
    //传递多个参数
    public Object getInt(String name, String password){
        return "接收到参数name:" + name + "   password:"+   password;
    }
@RequestMapping("/m2")
    //传递对象
    public Object method2(Person p){
        return p.toString();
}
@RequestMapping("/m3")
    //后端参数重命名（后端参数映射）注释
    public Object method3(@RequestParam(value = "time",required = false) String goodtime) {
    return "接收参数good time：" + goodtime;
}
@RequestMapping("/m4")
    //传递数组
    public String method4(String[] arry){
        return Arrays.toString(arry);
}
@RequestMapping("/m5")
    //传递集合
    public String method5(@RequestParam List<String> listParam){
        return "size:"+listParam.size()+",listParam:"+listParam;
}
@RequestMapping("/m6")
    //json对象
    public Object method6(@RequestBody Person person){
        return person.toString();
}

    public RequestController() {
    }

    //    @RequestMapping("/m7")
//    //json对象
//    public Object method7(JSONUtils person) {
//        return person.toString();
//    }
@RequestMapping("/m8/{id}/{name}")
    //获取URL中参数@PathVariable
    public String method8(@PathVariable Integer id,@PathVariable String name) {
    return "解析参数id：" + id + ",name:" + name;
}
@RequestMapping("/m9")
    public String method9(@RequestPart("file")MultipartFile file) throws IOException{
    //获取⽂件名称
    String fileName = file.getOriginalFilename();
    //⽂件上传到指定路径
    file.transferTo(new File("D:/temp/" + file.getOriginalFilename()));
    return "接收到⽂件名称为: "+fileName;
}

}
