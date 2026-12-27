package com.bit.ioc;

import com.bit.ioc.component.UserComponent;
import com.bit.ioc.config.UserConfig;
import com.bit.ioc.controller.UserController;
import com.bit.ioc.repo.UserReposity;
import com.bit.ioc.service.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.beans.Introspector;

@SpringBootApplication
public class SpringIocDemoApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringIocDemoApplication.class, args);
		UserController bean = context.getBean(UserController.class);
		System.out.println(bean);

//		System.out.println(Introspector.decapitalize("UserController"));
//		System.out.println(Introspector.decapitalize("UController"));

		UserController userController = (UserController) context.getBean("userController");
		System.out.println(userController);

		UserController userController1 = context.getBean("userController", UserController.class);
		System.out.println(userController1);

		System.out.println("==================");

		UserService bean1 = context.getBean(UserService.class);
		System.out.println(bean1);

		System.out.println("==================");

		UserReposity bean2 = context.getBean(UserReposity.class);
		System.out.println(bean2);

		System.out.println("==================");

		UserConfig bean3 = context.getBean(UserConfig.class);
		bean3.doConfiguration();
		System.out.println(bean3);

		System.out.println("==================");

		UserComponent bean4 = context.getBean(UserComponent.class);
		System.out.println(bean4);
	}

}
