class Line{
synchronized public void getLine()//without synchronization output 0 0 1 1 2 2 3 3
//With synchronized output 0 1 2 3 0 1 2 3
{
for(int i=0;i<=3;i++){

System.out.println(i);
try{
Thread.sleep(200);
}
catch(Exception e){
System.out.println(e);
}
}
}
}

class Train extends Thread{
Line line;
Train(Line line){
this.line=line;
}
public void run(){
line.getLine();
}

}

class Geek1{
public static final void main(String... Jagdish){
Line obj = new Line();
Train t1 = new Train(obj);
Train t2 = new Train(obj);
t1.start();
t2.start();
}

}