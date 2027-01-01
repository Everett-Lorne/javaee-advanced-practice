package com.bit.ioc;

import ch.qos.logback.core.hook.DefaultShutdownHook;
import com.bit.ioc.component.UserComponent;
import com.bit.ioc.config.UserConfig;
import com.bit.ioc.controller.UserController;
import com.bit.ioc.entity.UserInfo;
import com.bit.ioc.repo.UserRepository;
import com.bit.ioc.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;

import java.beans.Introspector;
import java.util.Arrays;

@ComponentScan(basePackages = {"com.bit.ioc"/*,"可以添加外部库的路径"*/})
@SpringBootApplication()
public class SpringIocDemoApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringIocDemoApplication.class, args);
//		UserController bean = context.getBean(UserController.class);
//		System.out.println(bean);
//
//		System.out.println("==================");
//
//
//		System.out.println(Introspector.decapitalize("UserController"));
//		System.out.println(Introspector.decapitalize("UController"));
//
//		System.out.println("==================");
//
//
////		UserController userController = (UserController) context.getBean("userController");
////		System.out.println(userController);
////
////		UserController userController1 = context.getBean("userController", UserController.class);
////		System.out.println(userController1);
//
////		UserController userController = (UserController) context.getBean("userControllerRename");
////		System.out.println(userController);
////
////		UserController userController1 = context.getBean("userControllerRename", UserController.class);
////		System.out.println(userController1);
//
//		System.out.println("==================");
//
//		UserService bean1 = context.getBean(UserService.class);
//		System.out.println(bean1);
//
//		System.out.println("==================");
//
//		UserRepository bean2 = context.getBean(UserRepository.class);
//		System.out.println(bean2);
//
//		System.out.println("==================");
//
//		UserConfig bean3 = context.getBean(UserConfig.class);
//		bean3.doConfiguration();
//		System.out.println(bean3);
//
//		System.out.println("==================");
//
//		UserComponent bean4 = context.getBean(UserComponent.class);
//		System.out.println(bean4);
//
//		System.out.println("==================");
//
//		ObjectMapper bean5 = context.getBean(ObjectMapper.class);
//		System.out.println(bean5);
//
//		System.out.println("==================");
//
//		DefaultShutdownHook bean6 = context.getBean(DefaultShutdownHook.class);
//		System.out.println(bean6);
//
//		System.out.println("==================");
//
//		UserInfo bean7 = context.getBean("userInfo",UserInfo.class);
//		System.out.println(bean7);
//
//		UserInfo bean8 = context.getBean("u2",UserInfo.class);
//		System.out.println(bean8);
//
//		UserInfo bean9 = context.getBean("userInfo2",UserInfo.class);
//		System.out.println(bean9);
//
//		System.out.println("==================");
//
//		UserController bean10 = context.getBean(UserController.class);
//		System.out.println(bean10);
//		bean10.sayHello();
////		bean10.userRepository = new UserRepository(); 如果userRepository属性设置为public 就可以访问;如果是private，外部就无法访问 只能通过内部的get、set方法来访问到，通过set来修改、通过get来取值(同时get、set方法就得保持是public了，不然无法实现 外部访问到公开的它们 然后因为它们是在内部 可以由它们来进行修改)
//
//		System.out.println("==================");
//
//		UserService bean11 = context.getBean(UserService.class);
//		bean11.doService();
//
//		System.out.println("==================");
//
//
//		String[] names =
//				context.getBeanNamesForType(UserInfo.class);
//
//		System.out.println(Arrays.toString(names));
	}

}
