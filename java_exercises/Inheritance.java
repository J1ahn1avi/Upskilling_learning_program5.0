import java.util.*;
class Inheritance{
    static class Animal{
        void makeSound(){
            System.out.println("Animal makes a sound");
        }
    }
    static class Dog extends Animal{
        void makeSound(){
            System.out.println("Dog barks");
        }
    }
    public static void main(String[] args){
        Dog a=new Dog();
        a.makeSound();
    }
}