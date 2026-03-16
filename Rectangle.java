class Shape{
public void calculateArea(){
System.out.println("Area: Hii");
}
}
class Circle extends Shape{
public void calculateArea(){
int r=4;
float pie=3.14f;
 float a1 = pie*r*r;
System.out.println("Area Of Circle:"+a1);
}

}
class Rectangle extends Shape{

public void calculateArea(){
int Length = 10;
int Breadth = 4;
int a2 = Length*Breadth;
System.out.println("Area Of Rectangle:"+a2);
}

public static void main(String args[]){
Shape cr = new Circle();
Shape rt = new Rectangle();
cr.calculateArea();
rt.calculateArea();

} 

}
