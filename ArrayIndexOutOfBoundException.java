class ArrayIndexOutOfBoundException{
public static void main(String args[]){
int num[] = {10,20,30,40,50};
try{
int index  = 6;
int value = num[index];//this is risky code that can cause exception
System.out.println("Value:"+value);
}
catch(ArrayIndexOutOfBoundsException a){
System.out.println("Exception Caught:"+a);
}
 System.out.println("Program Finally Continues");
}
}