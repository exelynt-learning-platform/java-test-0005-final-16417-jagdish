class Reverse1{
public static void main(String... java){
String reverse = "Hello";
String n = "";

for(int i=reverse.length()-1;i>=0;i--){
n += reverse.charAt(i);

}
System.out.println("Reverse String Is:"+n);
}

}