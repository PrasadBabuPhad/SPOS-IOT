
import java.util.*;

public class  SJF {

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    System.out.println("*** Shortest Job First Scheduling (Preemptive) ***");
    System.out.print("Enter no of process:");
    int n = sc.nextInt();
    int process[] = new int[n];
    int arrivaltime[] = new int[n];
    int burstTime[] = new int[n];
    int completionTime[] = new int[n];
    int TAT[] = new int[n];
    int waitingTime[] = new int[n];
    int visit[] = new int[n];
    int remburstTime[] = new int[n];
    int temp, start = 0, total = 0;
    float avgwt = 0, avgTAT = 0;

    for (int i = 0; i < n; i++) {
      System.out.println(" ");
      process[i] = (i + 1);
      System.out.print("Enter Arrival Time for processor " + (i + 1) + ":");
      arrivaltime[i] = sc.nextInt();
      System.out.print("Enter Burst Time for processor " + (i + 1) + ": ");
      burstTime[i] = sc.nextInt();
      remburstTime[i] = burstTime[i];
      visit[i] = 0;
    }
    for (int i = 0; i < n; i++) {
      for (int j = 0; j < n; j++) {
        if (arrivaltime[i] < arrivaltime[j]) {
          temp = process[j];
          process[j] = process[i];
          process[i] = temp;
          temp = arrivaltime[j];
          arrivaltime[j] = arrivaltime[i];
          arrivaltime[i] = temp;
          temp = remburstTime[j];
          remburstTime[j] = remburstTime[i];
          remburstTime[i] = temp;
          temp = burstTime[j];
          burstTime[j] = burstTime[i];
          burstTime[i] = temp;
        }
      }
    }
    while (true) {
      int min = 99, c = n;
      if (total == n) {
        break;
      }
      for (int i = 0; i < n; i++) {
        if ((arrivaltime[i] <= start) && (visit[i] == 0) && (burstTime[i] < min)) {
          min = burstTime[i];
          c = i;
        }
      }

      if (c == n) 
        start++;

      else {
        burstTime[c]--;
        start++;
        if (burstTime[c] == 0) {
          completionTime[c] = start;
          visit[c] = 1;
          total++;
        }
      }
    }

    for (int i = 0; i < n; i++) {
      TAT[i] = completionTime[i] - arrivaltime[i];
      waitingTime[i] = TAT[i] - remburstTime[i];
      avgwt += waitingTime[i];
      avgTAT += TAT[i];
    }
    System.out.println("*** Shortest Job First Scheduling (Preemptive) ***");
    System.out.println("Processor\tArrival time\tBrust time\tCompletion Time\t\tTurn around time\tWaiting time");
    System.out.println(
        "----------------------------------------------------------------------------------------------------------");
    for (int i = 0; i < n; i++) {
      System.out.println("P" + process[i] + "\t\t" + arrivaltime[i] + "ms\t\t" + remburstTime[i] + "ms\t\t"
          + completionTime[i] + "ms\t\t\t" + TAT[i] + "ms\t\t\t" + waitingTime[i] + "ms");
    }

    avgTAT /= n;
    avgwt /= n;

    System.out.println("\nAverage turn around time is " + avgTAT);
    System.out.println("Average waiting time is " + avgwt);
    sc.close();
  }
}
// import java.util.*;
// public class sjfpremitive {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);  
//         int n = sc.nextInt();
//         int [] process=new int[n];
//         int [] arrival = new int[n];
//         int [] burst = new int[n];
//         int [] remburst = new int[n];
//         int visit[] = new int[n];
//         int [] completion = new int[n];
//         int [] TAT = new int[n];
//         int [] wt = new int[n];
//         for(int i =0;i<n;i++){
//             System.out.println("Enter the arrival time and burst time of the process "+i+" ");
//             process[i]=i;
//             arrival[i]=sc.nextInt();
//             burst[i]=sc .nextInt();
//             remburst[i]=burst[i];
//         } 
//         int temp;
//         for(int i =0;i<n;i++){
//             for(int j =i+1;j<n;j++){
//                 if(arrival[i]>arrival[j]){
//                     temp =process[i];process[i]=process[j];process[j]=temp;
//                     temp = arrival[i];arrival[i]=arrival[j];arrival[j]=temp;
//                     temp = burst[i];burst[i]=burst[j];burst[j]=temp;
//                     temp = remburst[i];remburst[i]=remburst[j];remburst[j]=temp;
//                 }
//             }
//         }
//         int time = 0;
//         int nop=0;
//         while(nop!=n){
//             int idx = -1;
//             int min = 999;
//             for(int i =0;i<n;i++){
//                 if(arrival[i]<=time && visit[i]==0 && remburst[i]<min){
//                     min = remburst[i];
//                     idx = i;
                    
//                 }
//             }
//             if(idx != -1){
//                 remburst[idx]--;
//                 time++;
//                 if(remburst[idx]==0){
//                     nop++;
//                     visit[idx]=1;
//                     completion[idx]=time;
//                 }
//             }
//             else time++;
//         }
//         double avgtat=0,avgwt=0;
//         for(int i =0;i<n;i++){
//             TAT[i]=completion[i]-arrival[i];
//             wt[i]=TAT[i]-burst[i];
//             avgtat+=TAT[i];avgwt+=wt[i];
//         }
//         System.out.println("process\tarrival\tbursttime\tcompletiontime\tTAT\twt");
//         for(int i =0;i<n;i++){
//             System.out.println("P"+process[i]+"\t"+arrival[i]+"\t"+burst[i]+"\t"+completion[i]+"\t"+TAT[i]+"\t"+wt[i]);
//         }
//         System.out.println("AVGTAT "+ avgtat/n);
//         System.out.println("AVGWT "+avgwt/n);
//         sc.close();
//     }

// }