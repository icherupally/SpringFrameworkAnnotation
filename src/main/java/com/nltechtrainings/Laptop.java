package com.nltechtrainings;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Laptop implements Computer {
    public Laptop(){
        System.out.println("laptop object created");
    }
    @Override
    public void uselaptop()
    {
        System.out.println("Indu is using laptop");
    }
}
