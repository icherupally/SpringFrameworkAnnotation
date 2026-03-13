package com.nltechtrainings;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class User {
    private int age;
    //   private Laptop lap;
    @Autowired
    @Qualifier("laptop")
    private Computer com;
    public User()
    {

        System.out.println("Created Object");
    }
//    public User(Computer com){
//        this.age=age;
//        //this.lap=lap;
//        this.com=com;
//
//    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Computer getCom() {
        return com;
    }

    public void setCom(Computer com) {
        this.com = com;
    }



    public void code(){
        com.uselaptop();
        System.out.println(age);
        System.out.println("Indu is coding");
    }
}
