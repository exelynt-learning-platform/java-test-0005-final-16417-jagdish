import java.util.*;
class ExIterator{
public static void main(String args[]){
Collection<String> s=new LinkedList<>();
s.add("JAGDISH"); s.add("DEVISING");s.add("PAWAR");
System.out.println("Name:"+s);
Iterator<String> it = s.iterator();
System.out.print("Iterator Values:");
while(it.hasNext())
{
System.out.print(it.next()+" ");
}
}
}