
import java.util.*;

public class RoundRobinScheduler {

    static class Task{
        int id;
        int arrivalTime;
        int burstTime;
        int priority;
        int remainingTime;
        int waitingTime;
        int completionTime;
        boolean inQueue;

        Task(int id, int arrivalTime, int burstTime, int priority ){
            this.id = id;
            this.arrivalTime = arrivalTime;
            this.burstTime = burstTime;
            this.priority = priority;
            this.remainingTime = burstTime;
            this.waitingTime = 0;// task has not yet started so the waiting time is zero
            this.completionTime = 0;//when task is first created it has not completed yet
            this.inQueue = false;
        }
    }
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of tasks: ");
        int numberOfTasks = scanner.nextInt();

        System.out.println("Enter time quantum (Q): ");
        int timeQuantum = scanner.nextInt();

        System.out.println("Enter the aging threshold: ");
        int agingThreshold = scanner.nextInt();

        List<Task> taskList = new ArrayList<>();

        for (int i = 1; i<=numberOfTasks; i++){
            System.out.println("\n--Task"+ i + "--");
            System.out.println("Task ID: ");
            int taskID = scanner.nextInt();
            System.out.println("Arrival time: ");
            int arrivalTime = scanner.nextInt();
            System.out.println("Burst time: ");
            int burstTime = scanner.nextInt();
            System.out.println("Priority (higher = more urgent): ");
            int priority = scanner.nextInt();

            taskList.add(new Task(taskID, arrivalTime, burstTime, priority));
        }

        // Scheduling
        int time = 0;
        int completedTasks = 0;
        StringBuilder gantt = new StringBuilder();

        //sorting tasks in ascending order of arrival time. tasks that arrives earliest in the list ends up first in the list
        taskList.sort(Comparator.comparing(t -> t.arrivalTime));

        //priority queue; higher priority first
        Queue<Task> readyQueue = new LinkedList<>();

        while (completedTasks < numberOfTasks){

            //newly arrived tasks
            for (Task task : taskList){
                if (task.arrivalTime <= time && !task.inQueue && task.remainingTime > 0){
                    readyQueue.add(task);
                    task.inQueue= true;
                }
            }

            //idle CPU: tasks are not yet ready
            if (readyQueue.isEmpty()){
                time++;
                continue;
            }

            //sorting by descending priority(aging may have changed priority)
            List<Task> sortedQueue = new ArrayList<>(readyQueue);
            sortedQueue.sort((a, b) -> b.priority - a.priority);
            readyQueue.clear();
            readyQueue.addAll(sortedQueue);

            Task currentTask = readyQueue.poll();
            currentTask.inQueue = false;

            int executionTime = Math.min(timeQuantum, currentTask.remainingTime);
            int prevTime = time;
            time  += executionTime;
            currentTask.remainingTime -= executionTime;

            gantt.append("T").append(currentTask.id).append("|");

            for(Task task  : readyQueue){
                task.waitingTime += executionTime;
                if (task.waitingTime >= agingThreshold){
                    task.priority++;
                    task.waitingTime = 0;
                }
            }

            //aging: increment waiting time; boosts priority if threshold has been reached
            for (Task task : taskList){
                if (task.arrivalTime > prevTime && task.arrivalTime <= time && !task.inQueue && task.remainingTime > 0){
                    readyQueue.add(task);
                    task.inQueue = true;

                }
            }
            if (currentTask.remainingTime == 0) {
                currentTask.completionTime = time;
                completedTasks++;
            }else{
                readyQueue.add(currentTask);
                currentTask.inQueue = true;
            }
        }

        //statistics
        double totalWaitingTime = 0;
        double totalTurnAroundTime = 0;

        System.out.println("\n||-------------------------------------------------||");
        System.out.println("||           TASK COMPLETION DETAILS                ||");
        System.out.println("||--------------------------------------------------||");
        System.out.println("|| TaskId || Burst || Finish|| Turnaround || waiting||");
        System.out.println("||--------------------------------------------------||");

        for (Task task : taskList){
            int turnAroundTime = task.completionTime - task.arrivalTime;
            int waitingTime = turnAroundTime - task.burstTime;
            totalWaitingTime += waitingTime;
            totalTurnAroundTime += turnAroundTime;

            System.out.printf("|| T%-5d || %-8d || %-8d || %-10d || %-7d || %n", task.id, task.burstTime, task.completionTime, turnAroundTime, waitingTime);

        }
        System.out.println("||______||_____||_____||_____||_____||");

        double avgWaiting = totalWaitingTime / numberOfTasks;
        double avgTurnaround = totalTurnAroundTime / numberOfTasks;

        System.out.println("\n gantt execution order: ");
        System.out.println(" " + gantt);
        System.out.println("\n average waiting time :"+ avgWaiting);
        System.out.println("\n average turnaround time : "+ avgTurnaround);

        scanner.close();
    }

}
