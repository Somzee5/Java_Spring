package com.example.myApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class Dev
{
    @Autowired
    @Qualifier("laptop")
    private Computer comp;      // Field injection


    // contructor injection
/*    private Dev(Laptop laptop)
      {
          this.laptop = laptop;
      }
*/



    // setter injection
    /*
    @Autowired
    public void setLaptop(Laptop laptop)
    {
        this.laptop = laptop;
    }
    */


    public void build()
    {
        comp.compile();
        System.out.println("Working on an awesome project");
    }
}