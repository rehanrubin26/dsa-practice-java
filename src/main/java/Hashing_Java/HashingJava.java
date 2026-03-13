package Hashing_Java;

import java.util.HashMap;
import java.util.Objects;

public class HashingJava {

}
class Person {
    String name;
    int age;
    Person(String name,int age){
        this.name=name;
        this.age=age;
    }
      public  boolean equals(Object o){
            if(this==o) return true;
            if(!(o instanceof  Person)) return false;
            Person p=(Person) o ;
            return age==p.age && Objects.equals(name,p.name);
      }
      public  int hashCode(){
        return  Objects.hash(name,age);
      }
}
class  Test{
    public static void main(String[] args) {
        Person p1=new Person("Rehan",24);
        Person p3=new Person("Rehan",24);
        System.out.println(p1.equals(p3));
    }
}