import java.util.*;
import java.util.stream.*;
class Collection{
public static void main(String args[]){
List<String> list = new ArrayList<>();
list.add("Shailesh");
list.add("Jagdish");
list.add("Rohit");
list.add("Vivek");
list.add("Vishal");
list.add("Jagdish");
list.add("Rohit");


System.out.println("Current List:"+list);

List<String> uniquelist = list.stream().sorted().distinct().collect(Collectors.toList());
System.out.println("After Removing Duplicates:"+uniquelist);

}

}