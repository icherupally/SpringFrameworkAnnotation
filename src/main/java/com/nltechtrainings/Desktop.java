package com.nltechtrainings;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Desktop implements Computer{
    public Desktop(){
        System.out.println("Desktop object created");
    }

    @Override
    public void uselaptop()
    {
        System.out.println("no laptop Indu is using desktop");
    }
}
