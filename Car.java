abstract class Vehicle{
abstract void startEngine();
 void show(){
System.out.println(" Vehicle Can Implemented in another class  ");
}
}
class Car extends Vehicle{
void show(){
System.out.println("Vehicle inherited through Car class");
}

 void startEngine(){
super.show();
System.out.println("Engine has started");
}
public static void main(String args[]){
Car c = new Car();
c.startEngine();
c.show();
}
}

//sql query->select name,department from Student where rollno = 1 and Like"%j" group by departments;
//select name,department from Students where name Like'%j' group by departments; 
