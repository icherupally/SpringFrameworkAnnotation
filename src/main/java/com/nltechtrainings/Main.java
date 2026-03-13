package com.nltechtrainings;

import com.nltechtrainings.JavaConfig.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
//        When you are using xml config u need to create your own Ioc configuration to create beans for objects
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
// here we need to get bean to get that call using it's name
        //error at getBean bcoz it doesn't know the type user so type cast it
          User user = (User) context.getBean(User.class);
          user.code();
//        user.age= 21;
//           user.code();
//        System.out.println(user);
//        System.out.println(user.getAge());
//        user.code();
        //you can execute this in many ways like using method name or my mentioning specific name in bean annotation
        //Desktop dt = (Desktop) context.getBean("desktop", Desktop.class);
//        Desktop dt = (Desktop) context.getBean(Desktop.class);
//         dt.uselaptop();
//        System.out.println(dt);
//        Desktop dt2 = (Desktop) context.getBean(Desktop.class);
//        dt2.uselaptop();
//        System.out.println(dt2);
//        User user2 = (User) context.getBean("user");
//        user2.code();
//        user2.age=22;
//        System.out.println(user2.age);
//        System.out.println(user2);





    }
    }
