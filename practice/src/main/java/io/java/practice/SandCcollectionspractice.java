package io.java.practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SandCcollectionspractice {

    public static void main(String[] args) {
        //synchronised collection example
        List<String> stringList = Collections.synchronizedList(new ArrayList<>());
        stringList.add("Paras");
        stringList.add("Shivani");
        stringList.add("Yash");

        synchronized (stringList) {
            for (String str : stringList) {
                System.out.println(str);
            }
        }
    }

}
