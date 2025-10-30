package io.java.practice.java17features;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public sealed class Shape permits Square, Rectangle, Circle {

    public static void main(String[] args) {
        String name = "Paras";
        int age = 28;
        //String text = STR.Name : {name}, Age : {age};
    }
}

final class Circle extends Shape {
}

final class Rectangle extends Shape {
}

final class Square extends Shape {
}

//@Retention(RetentionPolicy.RUNTIME)
//@Target(ElementType.FIELD)
//public interface DBField {
//    String name();
//
//    Class<?> type();
//
//    boolean isPrimaryKey();
//}


