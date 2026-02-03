package com.my.demo1;

import java.util.ArrayList;
import java.util.List;

/**
 * @Description 具体主题 (存储观察者的列表、状态, 当状态发生改变时, 会通知所有观察者)
 * @Author fsy
 * @Date 2023/8/1 09:35
 */
public class NewsletterPublisher implements Subject {

    private List<Observer> readers; // 读者列表

    private String latestNewsletter; // 最新新闻

    public NewsletterPublisher() {
        readers = new ArrayList<>();
    }

    public void publish(String newsletter) {
        this.latestNewsletter = newsletter;
        notifyObservers();
    }
    @Override
    public void registerObserver(Observer observer) {
        readers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        readers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        readers.forEach(s -> s.update(latestNewsletter));
    }
}
