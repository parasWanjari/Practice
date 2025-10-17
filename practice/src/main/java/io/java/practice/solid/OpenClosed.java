package io.java.practice.solid;

public class OpenClosed {

    //open for extension closed for modification
}

abstract class shape{
    abstract double area();
}

class Circle extends shape{

    @Override
    double area() {
        return 0;
    }
}

class Square extends shape{

    @Override
    double area() {
        return 0;
    }
}
