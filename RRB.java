import java.util.*;

public class RRB {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("*** Round Robin Scheduling (Preemptive) ***");
        System.out.print("Enter Number of Processes: ");
        int n = sc.nextInt();

        int[] processID = new int[n];
        int[] arrival = new int[n];
        int[] burst = new int[n];
        int[] remaining = new int[n];
        int[] completion = new int[n];
        int[] turnaround = new int[n];
        int[] waiting = new int[n];
        int[] finish = new int[n];

        int totalBurst = 0;

        // Input
        for (int i = 0; i < n; i++) {
            processID[i] = i + 1;
            System.out.print("Enter Arrival Time for P" + (i + 1) + ": ");
            arrival[i] = sc.nextInt();
            System.out.print("Enter Burst Time for P" + (i + 1) + ": ");
            burst[i] = sc.nextInt();
            remaining[i] = burst[i];
            finish[i] = 0;
            totalBurst += burst[i];
            System.out.println();
        }

        System.out.print("Enter Time Quantum: ");
        int quantum = sc.nextInt();

        // Sort by arrival time
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arrival[i] > arrival[j]) {
                    int temp;
                    temp = arrival[i]; arrival[i] = arrival[j]; arrival[j] = temp;
                    temp = burst[i]; burst[i] = burst[j]; burst[j] = temp;
                    temp = remaining[i]; remaining[i] = remaining[j]; remaining[j] = temp;
                    temp = processID[i]; processID[i] = processID[j]; processID[j] = temp;
                    temp = finish[i]; finish[i] = finish[j]; finish[j] = temp;
                }
            }
        }

        Queue<Integer> q = new LinkedList<>();
        int time = arrival[0];
        int completed = 0;
        q.add(0);

        // RR Algorithm
        while (completed < n) {
            if (q.isEmpty()) {
                // CPU idle → move to next process arrival
                for (int i = 0; i < n; i++) {
                    if (finish[i] == 0) {
                        time = Math.max(time, arrival[i]);
                        q.add(i);
                        break;
                    }
                }
                continue;
            }

            int i = q.remove();

            if (remaining[i] <= quantum) {
                time += remaining[i];
                remaining[i] = 0;
                finish[i] = 1;
                completion[i] = time;
                turnaround[i] = completion[i] - arrival[i];
                waiting[i] = turnaround[i] - burst[i];
                completed++;
            } else {
                time += quantum;
                remaining[i] -= quantum;
            }

            // Add all new processes that arrived till current time
            for (int j = 0; j < n; j++) {
                if(i==j) continue;
                if (arrival[j] <= time && finish[j] == 0 && !q.contains(j)) {
                    q.add(j);
                }
            }

            // Add current process again if not finished
            if (finish[i] == 0 && !q.contains(i)) {
                q.add(i);
            }
        }

        // Output
        double avgWT = 0, avgTAT = 0;
        System.out.println("\nProcess\tArrival\tBurst\tCompletion\tTurnAround\tWaiting");
        System.out.println("-------------------------------------------------------------");
        for (int i = 0; i < n; i++) {
            System.out.printf("P%d\t%d\t%d\t%d\t\t%d\t\t%d\n",
                    processID[i], arrival[i], burst[i], completion[i], turnaround[i], waiting[i]);
            avgWT += waiting[i];
            avgTAT += turnaround[i];
        }

        System.out.printf("\nAverage Turnaround Time: %.2f ms\n", avgTAT / n);
        System.out.printf("Average Waiting Time: %.2f ms\n", avgWT / n);
    }
}

//import java.util.LinkedList;
// import java.util.Queue;
// import java.util.Scanner;
// public class demo{
//     public static void main(String[] args) {
//         Scanner sc= new Scanner(System.in);
//         System.out.println("Enter the number of process");
//         int n=sc.nextInt();

//         int process[]= new int[n];
//         int arrivaltime[]= new int[n];
//         int burstime[]= new int[n];
//         int completion[]= new int[n];
//         int remaining[]= new int[n];
//         int tat[]= new int[n];
//         int wt[]= new int[n];
//         int visit[]= new int[n];


//         int totalburst=0;
//         //input
//         for(int i=0;i<n;i++){
//             process[i]=(i+1);
//             System.out.println("Enter the arrival time");
//             arrivaltime[i]=sc.nextInt();
//             System.out.println("Enter the burstime time");
//             burstime[i]=sc.nextInt();
//             remaining[i]=burstime[i];
//             visit[i]=0;
//             totalburst+=burstime[i];
//             System.out.println();
//         }

//         System.out.println("Enter the quantum time here");
//         int quantum=sc.nextInt();

//         //sorting
//         for(int i=0;i<n;i++){
//             for(int j=0;j<n;j++){
//                 if(arrivaltime[i]<arrivaltime[j]){
//                     int temp;
//                     temp=arrivaltime[i]; arrivaltime[i]=arrivaltime[j];arrivaltime[j]=temp;
//                     temp=burstime[i]; burstime[i]=burstime[j];burstime[j]=temp;
//                     temp=remaining[i]; remaining[i]=remaining[j];remaining[j]=temp;
//                     temp=process[i]; process[i]=process[j];process[j]=temp;
//                 }
//             }
//         }

//         Queue<Integer> q= new LinkedList<>();
//         q.add(0);
//         int time=arrivaltime[0];
//         int completed=0;


//         while(completed<n){
//             if(q.isEmpty()){
//                 for(int i=0;i<n;i++){
//                     if(visit[i]==0){
//                         time=Math.max(time,arrivaltime[i]);
//                         q.add(i);
//                         break;
//                     }
//                 }
//                 continue;
//             }

//             int i=q.remove();
//             if(remaining[i]<=quantum){
//                 time+=remaining[i];
//                 remaining[i]=0;
//                 visit[i]=1;
//                 completion[i]=time;
//                 tat[i]=completion[i]-arrivaltime[i];
//                 wt[i]=tat[i]-burstime[i];
//                 completed++;
//             }
//             else{
//                 time+=quantum;
//                 remaining[i]-=quantum;
//             }

//             for(int j=0;j<n;j++){
//                 if(arrivaltime[j]<=time && visit[j]==0 && !q.contains(j)){
//                     q.add(j);
//                 }
//             }

//             if(!q.contains(i) &&visit[i]==0){
//                 q.add(i);
//             }
//         }

//         double avgwt=0,avgtat=0;
//         System.out.println("\nprocess\tarrival\tburst\tcompletiontime\tturnaroundtime\twaiting time");
//         System.out.println("----------------------------------------------------------------------------");
//         for(int i=0;i<n;i++){
//             System.out.println(process[i]+"\t"+arrivaltime[i]+"\t"+burstime[i]+"\t"+completion[i]+"\t"+tat[i]+"\t"+wt[i]);
//             avgtat+=tat[i];
//             avgwt+=wt[i];
//         }

//         System.out.println("Avegare tat is: "+avgtat/n);
//         System.out.println("Avegare wt is: "+avgwt/n);


//     }
// }