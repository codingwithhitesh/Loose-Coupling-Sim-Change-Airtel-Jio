package org.SimDemo;



import org.springframework.context.ApplicationContext;


import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("beans.xml");
        // In bean.xml ..  <bean id="sim" class="org.SimDemo.Jio"/> change Airtel for airtel

        Sim sim = context.getBean("sim", Sim.class);
        sim.calling();
        sim.data();
    }
}