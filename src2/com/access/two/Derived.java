package com.access.two;

import com.access.one.Base;

public class Derived extends Base {

    public void testAccess() {

        publicMethod();        // Accessible
        protectedMethod();     // Accessible (because subclass)

        // defaultMethod();    // Not accessible (different package)
        // privateMethod();    // Not accessible (private)

        System.out.println("Default and Private methods are not accessible here.");
    }

    public static void main(String[] args) {

        Derived d = new Derived();
        d.testAccess();
    }
}