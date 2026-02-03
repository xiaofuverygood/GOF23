package com.my.demo1;

/**
 * @Description 具体观察者
 * @Author fsy
 * @Date 2023/8/1 09:08
 */
public class Reader implements Observer {

    private String name;

    public Reader(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println("Notification" + "\t" + name + "\t" + message);
    }
}
