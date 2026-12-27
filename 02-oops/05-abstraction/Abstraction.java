/* 
Abstraction means :- This is a general idea, but I don't want to provide its complete implementation here

There are two major things you can make abstract:
Abstract class :- Can not be instantiated direftly
Abstract method :- can not be implemented 
*/

abstract class employee{  // Can not create a direct object, ofcourse employee dont have a object there are types of empolyees 
    
    String name;
    int experience;
    
    public void showDetail(){
        System.out.println("Employee : "+ name+" , Experience : "+experience);
    }

    public abstract void work();
     // we just told that there is method work, but i didn't have to give its implementation as each class has thier own work, so I made it abstract
    // to defince abstract method the class should be abstract too, and 'abstract' is not an access modifier

    // abstract class can have constructor, cause when we call an child class constructor, parent class constructor called first.
    // if we do not define a construct in code, there already exist an defult constructor

}

class SoftwareEngineer extends employee{
    
    @Override
    public void work(){
        System.out.println("Writes Code, Develop Programs ");
    }
}

class Manager extends employee{
    
    @Override
    public void work(){
        System.out.println("Manages Employees, Manages Meetings ");
    }
}

public class Abstraction {
    public static void main(String[] args) {
    
        //employee e1 = new employee(); ! can not create an abstract class's object. 
        // cause if we were able to create an object, how would the e1.work() execute when it has no body. 
        // not makes sence nah! thats why! object of an abstract class can not be created   
        
        SoftwareEngineer se = new SoftwareEngineer();
        se.name = "Ankit Pareek";
        se.experience = 0;

        Manager m = new Manager();
        m.name = "abcde";
        m.experience = 5;

        se.showDetail();
        se.work();

        m.showDetail();
        m.work();
    }
}

/*
Output : 


Employee : Ankit Pareek , Experience : 0
Writes Code, Develop Programs 
Employee : abcde , Experience : 5
Manages Employees, Manages Meetings 

*/
