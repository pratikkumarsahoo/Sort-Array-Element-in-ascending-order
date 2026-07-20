import java.util.Scanner;

public class Arrayascendingorder {
    public static void main(String[] args) {
        int a[]= new int[5];
        int temp;
        System.out.println("enter array element here");
        Scanner obj=new Scanner(System.in);
        for(int i=0;i<5;i++){
            a[i]=obj.nextInt();
        }
        for(int i=0;i<5;i++){
            for(int j=i+1;j<5;j++){
                if (a[i]>a[j]) {
                    temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                    
                }
            }
        }

        for(int i=0;i<5;i++){
            System.out.println("Sorted array element "+a[i]);
        }
    }
    
}
