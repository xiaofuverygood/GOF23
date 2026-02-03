package com.my.demo1;

/**
 * @Description 主题 (添加、删除、通知 观察者)
 * @Author fsy
 * @Date 2023/8/1 09:22
 */
public interface Subject {
    void registerObserver(Observer observer);

    void removeObserver(Observer observer);

    void notifyObservers();
}
