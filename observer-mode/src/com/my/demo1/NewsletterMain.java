package com.my.demo1;

/**
 * @Description 客户端
 * @Author fsy
 * @Date 2023/8/1 09:46
 */
public class NewsletterMain {

    public static void main(String[] args) {

        NewsletterPublisher publisher = new NewsletterPublisher();

        Reader a = new Reader("A");
        Reader b = new Reader("B");
        Reader c = new Reader("C");
        
        publisher.registerObserver(a);
        publisher.registerObserver(b);

        publisher.publish("New edition of the newsletter is out!");

        System.out.println("======================================");

        publisher.removeObserver(a);
        publisher.registerObserver(c);

        publisher.publish("Another edition of the newsletter is here!");
    }

}
