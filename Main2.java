class Display{
public static synchronized void wish(String name){
for(int i=0;i<3;i++){

System.out.print("Good Morning:");
System.out.println(name);
try{
Thread.sleep(1000);
}
catch(InterruptedException ex){
System.out.println("Interrupt Occured");
}
}

}

}

class MyThread extends Thread{
Display d;
String name;
MyThread(Display d,String name){
this.d=d;
this.name=name;
}
public void run(){
d.wish(name);
}
}

class Main2{
public static void main(String... Jagdish){
Display d1 = new Display();
Display d2 = new Display();
MyThread t1 = new MyThread(d1,"Dhoni");
MyThread t2 = new MyThread(d2,"Virat");
t1.start();
t2.start();
}
}