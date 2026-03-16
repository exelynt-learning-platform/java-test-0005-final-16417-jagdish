class SecondLargest{
public static void main(String... JAVA){

int arr[] = {10,20,30,40,50};
int largest = Integer.MIN_VALUE;
int secondlargest  = Integer.MIN_VALUE;
for(int i = 0;i<arr.length;i++){
if( arr[i]>largest){

secondlargest=largest;
largest = arr[i];

}
else if(arr[i]>largest && arr[i] != largest){
secondlargest=largest;
}
System.out.println("Largest:"+largest);
System.out.println("SecondLargest:"+secondlargest);
}
}
}