class CountVowels{

public static void main(String... countvowels){

String str = "HII Hello ,How ARE yOu, a Good Man";
int count  = 0;
for(int i=0;i<str.length();i++){
char ch = str.charAt(i);
if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){

count++;
}
}
System.out.println("Vowels:"+count);
}
}