package com.bit.ioc.controller;

import com.bit.ioc.repo.UserRepository;
import com.bit.ioc.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

//@Controller("userControllerRename")
@Controller()
public class UserController {
    //属性注入
    @Autowired//不能使用属性注入的方式 注入Final修饰的属性？而是只能使用构造方法的方式注入？
    private final UserService userService/* = null*//* = new UserService()*/;
    @Autowired
    /*public*/ private UserRepository userRepository;

    public UserController(UserService userService) {
        this.userService = userService;
    }

//    public UserController(/*UserService userService1*/) {
//        userService = /*userService1*/ null;//属性那边添加autowired后，这时赋值为空，但是后面使用userService调用它时 却不会为空，很奇怪 因为这样构造方法这边给它赋值不就无效了吗 如果构造方法这边也给它new另一个userService 这时使用的是属性注入的还是自己new的？是不是spring容器里面存有两个userService对象了？属性那边添加了autowired后spring容器里就固定存有一个属性那边注入的userService了
//        //我把属性那边的autowired注释掉后，此时仅靠UserController类的类注解Controller 它无法自动注入了。但如果这个方法的形参设置为UserService1 然后把它赋值给userService 就又可以自动注入了
//    }


    //构造方法注入
//    private UserService userService;
//    private UserRepository userRepository;
//
////    public UserController() {//添加无参构造方法后，报错了，因为默认执行的是无参的构造方法，即使有参构造方法可以自动注入UserService但没有执行它 也不会注入自动注入进来，这个无参构造方法执行 没有给userServices赋值
////        System.out.println("执行UserController 无参构造方法...");
////    }
//
////    @Autowired//要加上autowired后 指定执行的构造方法就是它了
//    public UserController(UserService userService) {//我没有给它传参，而且这次我也没有添加@Autowired注解 这里就能由spring自动注入了
//        System.out.println("执行UserController 有参构造方法1...");
//        this.userService = userService;
//    }
//
//    @Autowired(构造方法注入时，类上有加@Controller 不用加@Autowired也会注入)
//    public UserController(UserService userService, UserRepository userRepository) {//只存在构造方法1和构造方法2且都没有添加注入注解时，spring没有选择出其中哪个来执行，报错了；没有无参构造方法，且有多个有参构造时，运行报错
//        System.out.println("执行UserController 有参构造方法2...");
//        this.userService = userService;
//        this.userRepository = userRepository;
//    }

    //Setter 方法注入
//    private UserService userService;
//    private UserRepository userRepository;
//
//    @Autowired//加上注解后 才会去有执行
//    public void setUserService(UserService userService) {
//        System.out.println("执行 setUserService...............................");
//        this.userService = userService;
//    }
//
//    @Autowired
//    public void setUserRepository(UserRepository userRepository) {
//        this.userRepository = userRepository;
//    }

    public void sayHello() {
        userService.doService();
        userRepository.doRepository();
        System.out.println("do controller");
    }
}
