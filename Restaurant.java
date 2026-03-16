class CookingTask extends Thread{
private String task;
CookingTask(String task){
this.task=task;
}
public void run(){

System.out.println(task+" task is Being Prepared by "+Thread.currentThread().getName());
}
}

class Restaurant{
public static void main(String... Monty){
Thread t1 = new CookingTask("PASTA");
Thread t2 = new CookingTask("MAGGI");
Thread t3 = new CookingTask("SALAD");
Thread t4 = new CookingTask("MOMMOJ");
t1.start();
t2.start();
t3.start();
t4.start();
}
}