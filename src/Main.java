
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        ObjectMapper mapper = new ObjectMapper();
        // Read JSON file into List<TaskWrapper>
        List<TaskWrapper> taskList = mapper.readValue(new File("src/sample.json"), new TypeReference<List<TaskWrapper>>() {
        });
        taskList.forEach(System.out::println); // This to check if the data are correctly loaded
        System.out.println("\n");
        // ================== TASKS FOR CANDIDATE ==================

       /*
        TASK 1 (Basic):
        Print all tasks whose status is "FAILED".
        Output format:
        <taskId> | <Dept>
        */
        System.out.println("=========== TASK 1===========");
        taskList.stream()
                .filter(taskWrapper -> taskWrapper.getStatus().equalsIgnoreCase("FAILED"))
                .toList()
                .forEach(task -> System.out.println(task.toString()));

      /*
        TASK 2 (Intermediate):
        Calculate the average execution time (executionTimeMs)
        for each Dept.
        Output format:
        Finance -> xxxx.xx
        HR -> xxxx.xx
        */
        System.out.println("=========== TASK 2===========");
        taskList.stream()
                .collect(Collectors.
                        groupingBy(TaskWrapper::getDepartment, Collectors.averagingDouble(taskWrapper -> Double.parseDouble(taskWrapper.getExecutionTime()))))
                .forEach((dept, avgTime) -> System.out.println("Dept : " + dept + " > " + String.format("%.2f", avgTime)));
       /*
        TASK 3 (Intermediate):
        Find the slowest task among tasks with status "SUCCESS".
        Print full task details.
        */
        System.out.println("=========== TASK 3===========");
        TaskWrapper minTask = taskList.stream()
                .filter(taskWrapper -> taskWrapper.getStatus().equalsIgnoreCase("SUCCESS"))
                .min(Comparator.comparing(taskWrapper -> Integer.parseInt(taskWrapper.getExecutionTime()))).get();
        System.out.println("Task with minimum execution time with Success Status \n" + minTask);
       /*
        TASK 4 (Senior):
        Count how many tasks were executed in each hour.
        Use executedAt.getHour().
        Output format:
        10 -> 2
        11 -> 2
        */
        System.out.println("=========== TASK 4===========");
        taskList.stream()
                .collect(Collectors.groupingBy(taskWrapper -> LocalDateTime.parse(taskWrapper.getExecutedAt()).getHour(), Collectors.counting()))
                .forEach((hours, count) -> {
                    System.out.println("Hours => " + hours + " > " + count);
                });

       /*
        TASK 5 (Lead Level):
        Identify performance outliers.
        - First calculate the average execution time of all SUCCESS tasks.
        - Then print tasks whose executionTimeMs is greater than
          2 times this average.
        Print full task details.
        */

        System.out.println("=========== TASK 5===========");
        double avgExecutionTime = taskList.stream()
                .filter(taskWrapper -> taskWrapper.getStatus().equalsIgnoreCase("SUCCESS"))
                .collect(Collectors.averagingInt(taskWrapper -> Integer.parseInt(taskWrapper.getExecutionTime())));
        System.out.println("Avg execution time for all Success Task " + String.format("%.2f",avgExecutionTime));

        taskList.stream()
                .filter((taskWrapper -> Double.parseDouble(taskWrapper.getExecutionTime())>2* avgExecutionTime))
                .collect(Collectors.toList()).forEach(taskWrapper -> System.out.println("Task "+taskWrapper.toString()));

        // =========================================================


    }
}