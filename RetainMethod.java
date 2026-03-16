import java.util.*;
class RetainMethod{
public static void main(String args[]){
ArrayList<String> al1 = new ArrayList<>();
al1.add("pen");
al1.add("pencil");
al1.add("paper");


ArrayList<String> al2 = new ArrayList<>();

al2.add("pen");
al2.add("paper");
al2.add("rubber");
al2.add("books");

System.out.println("Before retainAll() of al1:"+al1);
System.out.println("Before retainAll() of al2:"+al2);

al2.retainAll(al1);

System.out.println("after retainAll() of al1:"+al1);
System.out.println("after retainAll() of al2:"+al2);


}
}