import java.util.Scanner;

class NonPriorityScheduling {

  public static void main(String[] args) {

    System.out.println("*** Priority Scheduling (Non Preemptive) ***");
    System.out.print("Enter Number of Process: ");
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int process[] = new int[n];
    int arrivaltime[] = new int[n];
    int burstTime[] = new int[n];
    int completionTime[] = new int[n];
    int priority[] = new int[n];
    int TAT[] = new int[n];
    int waitingTime[] = new int[n];
    int max = -1, min = 9999;
    int totalTime = 0, tLap, temp;
    int minIndex = 0, currentIndex = 0;
    double avgWT = 0, avgTAT = 0;

    for (int i = 0; i < n; i++) {
      process[i] = (i + 1);
      System.out.println("");
      System.out.print("Enter Arrival Time for processor " + (i + 1) + ":");
      arrivaltime[i] = sc.nextInt();
      System.out.print("Enter Burst Time for processor " + (i + 1) + " : ");
      burstTime[i] = sc.nextInt();
      System.out.print("Enter Priority for " + (i + 1) + " process: ");
      priority[i] = sc.nextInt();
    }

    for (int i = 0; i < n - 1; i++) {
      for (int j = i + 1; j < n; j++) {
        if ((arrivaltime[i] > arrivaltime[j]) || (arrivaltime[i] == arrivaltime[j] && priority[j] > priority[i])) {
          temp = process[i];
          process[i] = process[j];
          process[j] = temp;
          temp = arrivaltime[j];
          arrivaltime[j] = arrivaltime[i];
          arrivaltime[i] = temp;
          temp = priority[j];
          priority[j] = priority[i];
          priority[i] = temp;
          temp = burstTime[j];
          burstTime[j] = burstTime[i];
          burstTime[i] = temp;
        }
      }
    }

    for (int i = 0; i < n; i++) {
      totalTime += burstTime[i];
      if (arrivaltime[i] < min) {
        min = arrivaltime[i];
        minIndex = i;
        currentIndex = i;
      }
    }

    totalTime = min + totalTime;
    tLap = min;
    while (tLap < totalTime) {
      for (int i = 0; i < n; i++) {
        if (arrivaltime[i] <= tLap) {
          if (priority[i] < priority[minIndex]) {
            minIndex = i;
            currentIndex = i;
          }
        }
      }
      tLap = tLap + burstTime[currentIndex];
      completionTime[currentIndex] = tLap;
      priority[currentIndex] = 9999;
    }

    for (int i = 0; i < n; i++) {
      TAT[i] = completionTime[i] - arrivaltime[i];
      waitingTime[i] = TAT[i] - burstTime[i];
      avgTAT += TAT[i];
      avgWT += waitingTime[i];
    }
    System.out.println("\n*** Priority Scheduling (Non Preemptive) ***");
    System.out.println("Processor\tArrival time\tBrust time\tCompletion Time\t\tTurn around time\tWaiting time");
    System.out.println(
        "----------------------------------------------------------------------------------------------------------");
    for (int i = 0; i < n; i++) {
      System.out.println("P" + process[i] + "\t\t" + arrivaltime[i] + "ms\t\t" + burstTime[i] + "ms\t\t"
          + completionTime[i] + "ms\t\t\t" + TAT[i] + "ms\t\t\t" + waitingTime[i] + "ms");

    }
    avgWT /= n;
    avgTAT /= n;
    System.out.println("\nAverage Wating Time: " + avgWT);
    System.out.println("Average Turn Around Time: " + avgTAT);
    sc.close();
  }
}
// import java.util.Scanner;

// class nonpriority{
//     public static void main(String[] args) {
//         System.out.println("*** Priority Scheduling (Non-Preemptive) ***");
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter Number of Processes: ");
//         int n = sc.nextInt();

//         int[] process = new int[n];
//         int[] arrival = new int[n];
//         int[] burst = new int[n];
//         int[] priority = new int[n];
//         int[] completion = new int[n];
//         int[] tat = new int[n];
//         int[] wait = new int[n];
//         int[] originalPriority = new int[n];

//         // Input
//         for (int i = 0; i < n; i++) {
//             process[i] = i + 1;
//             System.out.println("\nProcess " + (i + 1) + ":");
//             System.out.print("Arrival Time: ");
//             arrival[i] = sc.nextInt();
//             System.out.print("Burst Time: ");
//             burst[i] = sc.nextInt();
//             System.out.print("Priority (lower = higher): ");
//             priority[i] = sc.nextInt();
//             originalPriority[i] = priority[i];
//         }

//         // Sort by arrival time (and priority if tie)
//         for (int i = 0; i < n - 1; i++) {
//             for (int j = i + 1; j < n; j++) {
//                 if (arrival[i] > arrival[j] || 
//                    (arrival[i] == arrival[j] && priority[j] < priority[i])) {
//                     // Swap all related info
//                     int temp;
//                     temp = process[i]; process[i] = process[j]; process[j] = temp;
//                     temp = arrival[i]; arrival[i] = arrival[j]; arrival[j] = temp;
//                     temp = burst[i]; burst[i] = burst[j]; burst[j] = temp;
//                     temp = priority[i]; priority[i] = priority[j]; priority[j] = temp;
//                     temp = originalPriority[i]; originalPriority[i] = originalPriority[j]; originalPriority[j] = temp;
//                 }
//             }
//         }

//         // Scheduling
//         int time = 0, totalBurst = 0;
//         for (int b : burst) totalBurst += b;
//         time = arrival[0];

//         while (true) {
//             int idx = -1, minPr = 9999;
//             for (int i = 0; i < n; i++) {
//                 if (arrival[i] <= time && priority[i] < minPr) {
//                     minPr = priority[i];
//                     idx = i;
//                 }
//             }

//             if (idx == -1) { // no process arrived yet
//                 time++;
//                 if (time > totalBurst + arrival[0]) break;
//                 continue;
//             }

//             time += burst[idx];
//             completion[idx] = time;
//             priority[idx] = 9999; // mark done

//             boolean allDone = true;
//             for (int pr : priority)
//                 if (pr != 9999) allDone = false;
//             if (allDone) break;
//         }

//         // Calculate TAT and WT
//         double avgWT = 0, avgTAT = 0;
//         for (int i = 0; i < n; i++) {
//             tat[i] = completion[i] - arrival[i];
//             wait[i] = tat[i] - burst[i];
//             avgWT += wait[i];
//             avgTAT += tat[i];
//         }

//         // Output
//         System.out.println("\nProcess\tAT\tBT\tPriority\tCT\tTAT\tWT");
//         System.out.println("----------------------------------------------------");
//         for (int i = 0; i < n; i++) {
//             System.out.println("P" + process[i] + "\t" + arrival[i] + "\t" + burst[i] + "\t" + 
//                 originalPriority[i] + "\t\t" + completion[i] + "\t" + tat[i] + "\t" + wait[i]);
//         }

//         System.out.printf("\nAverage Waiting Time: %.2f\n", avgWT / n);
//         System.out.printf("Average Turnaround Time: %.2f\n", avgTAT / n);

//         sc.close();
//     }
// }