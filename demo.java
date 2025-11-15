import java.util.Scanner;
public class demo{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n,temp;
        double avgtat=0,avgwt=0;
        System.out.println("Entert he no. of processes: ");
        n=sc.nextInt();
        //inputing here

        int process[]=new int[n];
        int arrivaltime[]=new int[n];
        int burstime[]=new int[n];
        int completiontime[]=new int[n];
        int tat[]=new int[n];
        int wt[]=new int[n];
        for(int i=0;i<n;i++){
            process[i]=(i+1);
            System.out.println("Enter the arrical time:"+(i+1));
            arrivaltime[i]=sc.nextInt();
            System.out.println("Enter the burst time:"+(i+1));
            burstime[i]=sc.nextInt();
        }
 
        //sorting of the array
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(arrivaltime[i]>arrivaltime[j]){
                    temp=arrivaltime[i];
                    arrivaltime[i]=arrivaltime[j];
                    arrivaltime[j]=temp;

                    temp=burstime[i];
                    burstime[i]=burstime[j];
                    burstime[j]=temp;

                    temp=process[i];
                    process[i]=process[j];
                    process[j]=temp;
                }
            }
        }

        //completion time
        for(int i=0;i<n;i++){
            if(i==0){
                completiontime[i]=arrivaltime[i]+burstime[i];
            }
            else{
                if(arrivaltime[i]>completiontime[i-1]){
                    completiontime[i]=arrivaltime[i]+burstime[i];
                }
                else{
                    completiontime[i]=completiontime[i-1]+burstime[i];
                }
            }
        }

        for(int i=0;i<n;i++){
            tat[i]=completiontime[i]-arrivaltime[i];
            wt[i]=tat[i]-burstime[i];
            avgtat+=tat[i];
            avgwt+=wt[i];

            System.out.println("P" + process[i] + "\t\t" + arrivaltime[i] + "ms\t\t" + burstime[i] + "ms\t\t"
        + completiontime[i] + "ms\t\t\t" + tat[i] + "ms\t\t\t" + wt[i] + "ms");

        }


        System.out.println("\nProcess\tarrival\tburst\tcompletion\ttat\twt");
        System.out.println("-------------------------------------------------------");

        System.out.println("\nAverage turn around time of processor: " + (avgtat / n)
        + "ms\nAverage waiting time of processor: " + (avgwt / n) + "ms");

    }
}