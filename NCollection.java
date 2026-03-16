import java.util.*;
class NCollection{
public static void main(String args[])
{

Collection<Integer> l1 = new ArrayList<>();
l1.add(10);
l1.add(20);
l1.add(30);
l1.add(40);
l1.add(50);
l1.add(35);
l1.add(43);
System.out.println("Before RemoveIfMethod ArrayList:"+l1);

//l1.removeIf( n-> (n%2==0));//this is a method  which is used to remove the element from the list based on condition
int yash = l1.size();
System.out.println("Even:"+yash);

}
}