import java.util.*;
class AccessEleByIndex{
public static void main(String args[]){
List<String> weeks = new ArrayList<>();
weeks.add("Monday");
weeks.add("Tuesday");
weeks.add("Wednesday");
weeks.add("Thursday");
weeks.add("Friday");
weeks.add("Saturday");
weeks.add("");
System.out.println("WEEK LIST:"+weeks);

String FirstDay = weeks.get(0);
String LastDay = weeks.get(weeks.size()-1);

System.out.println("Index Of Zero:"+FirstDay.isEmpty());

System.out.println("Last Index:"+LastDay.isEmpty());

}
}