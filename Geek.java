import java.util.LinkedList;
class Geek{

public static void main(String args[]){

LinkedList<String> l1 = new LinkedList<String>();
l1.add("JAGDISH");
l1.add("DEVISING");
l1.add(2,"MANGU");
System.out.println("List Before Updating Element:"+l1);
l1.remove(1);

//l1.set(2,"PAWAR");
System.out.println("List After Updating:"+l1);
l1.remove("MANGU");
System.out.println("Final List:"+l1);
//String result = l1.get(0);
//System.out.println("Index Accessed:"+result);


}

}