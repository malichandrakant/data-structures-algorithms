public class SelectionSort{

public static void main(String args[]){

int arr[]={65,4,3,24,5};

int n=arr.length;

for(int i=0;i<n-1;i++){

int minIndex=i;
for(int j=i+1;j<n;j++){

if(arr[minIndex]>arr[j]){

minIndex=j;
}
}

//swap
int temp=arr[minIndex];
arr[minIndex]=arr[i];
arr[i]=temp;
}

for(int num:arr){

System.out.print(num+" ");
}
}
}
