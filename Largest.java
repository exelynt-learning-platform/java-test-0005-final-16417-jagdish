class Largest {
public void SecLarNum(int largest, int num[]){
for(int i=0;i<num.length;i++){
if(largest==num[i]){
System.out.print("LARGEST IS:"+largest);
}
else{
System.out.println("not largest...! ");

}
}
}
public static final synchronized void main(String... Jagdish){
int num[] = {10,20,30,40,50};
int largest = 50;
 Largest l = new Largest();
l.SecLarNum(largest,num);

}

}