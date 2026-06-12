import java.util.Scanner;

public class StepTracker {
    Scanner scanner;
    MonthData[] monthToData = new MonthData[12];
    int goalByStepsPerDay = 10000;


    StepTracker(Scanner scan){
        scanner = scan;

        for (int i = 0; i < monthToData.length; i++) {
            monthToData[i] = new MonthData();
        }
    }

    void addNewNumberStepsPerDay(){
        System.out.println("Введите номер месяца: ");
        int month = scanner.nextInt();
        if(month < 1 || month > 12){
            System.out.println("Введен неверный номер месяца");
            return;
        }

        System.out.println("Введите номер дня: ");
        int day = scanner.nextInt();
        if(day < 1 || day > 30){
            System.out.println("Введен неверный номер дня");
            return;
        }

        System.out.println("Введите количество шагов: ");
        int steps = scanner.nextInt();
        if(steps < 0){
            System.out.println("Введен отрицательное количество шагов");
            return;
        }

        monthToData[month - 1].days[day - 1] = steps;


    }

    void changeStepGoal(){
        int newGoalByStepsPerDay = scanner.nextInt();

        if(newGoalByStepsPerDay <= 0) {
            return;
        }

        goalByStepsPerDay = newGoalByStepsPerDay;
    }

    void printStatistic(){
        System.out.println("Введите номер месяца: ");
        int monthNumber = scanner.nextInt();
        MonthData month = monthToData[monthNumber-1];
        month.printDaysAndStepsFromMonth();
        month.maxSteps();

        int sumSteps = month.sumStepsFromMonth();
        System.out.println(sumSteps/30);

        Converter converter = new Converter();
        int km = converter.convertToKm(sumSteps);
        int calories = converter.convertStepsToKilocalories(sumSteps);
        System.out.println(km);
        System.out.println(calories);

        month.bestSeries(10000);

    }
}
