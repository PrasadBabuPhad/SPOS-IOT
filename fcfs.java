import java.util.Scanner;

public class fcfs{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n,temp;
        float avgtat=0,avgwt=0;

        System.out.println("**** First Come Fiirst Serve Sheduling***");
        System.out.print("enter the Nunber Of Processes");
        n=sc.nextInt();

        int[] process= new  int[n];
        int[] arrivaltime =new int[n];
        int[] burstime = new int[n];
        int[] completiontime= new int[n];
        int[] tat=new int[n];
        int[] waitingtime= new int[n];

            //input taking 
        for(int i=0;i<n;i++){
            process[i]=(i+1);
            System.out.println("\n Enter the arrival time"+ (i+1));
            arrivaltime[i]=sc.nextInt();
            System.out.println("\n Burst time+ (i+1)");
            burstime[i]=sc.nextInt();
        }

        //sorting by the arrival time

        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if(arrivaltime[i]>arrivaltime[j]){
                    temp=process[i];
                    process[i]=process[j];
                    process[j]=temp;

                    temp=arrivaltime[i];
                    arrivaltime[i]=arrivaltime[j];
                    arrivaltime[j]=temp;

                    temp=burstime[i];
                    burstime[i]=burstime[j];
                    burstime[j]=temp;
                }
            }
        }

        //calculating the completion time here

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


        //printing the table header
        System.out.println("\n*** First Come First Serve Sheduling ***");
        System.out.println("Processor\tArrival time\tBurst time\tCompletion Time\t\tTurn around\tWaiting time");
        System.out.println("-----------------------------------------------------------------------------------");

        //calculate tat and waiting time

        for(int i=0;i<n;i++){
            tat[i]=completiontime[i]-arrivaltime[i];
            waitingtime[i]=tat[i]-burstime[i];
            avgtat+=tat[i];
            avgwt+=waitingtime[i];

            System.out.println("P" + process[i] + "\t\t" + arrivaltime[i] + "ms\t\t" + burstime[i] + "ms\t\t"
        + completiontime[i] + "ms\t\t\t" + tat[i] + "ms\t\t\t" + waitingtime[i] + "ms");
        }

        
        System.out.println("\nAverage turn around time of processor: " + (avgtat / n)
        + "ms\nAverage waiting time of processor: " + (avgwt / n) + "ms");

    }
}