public class MonthData {
    int[] days = new int[30];

    MonthData() {

    }

    void printDaysAndStepsFromMonth() {
        for (int i = 0; i < days.length; i++) {
            System.out.println((i + 1) + " день: " + days[i]);
        }

        sumStepsFromMonth();
    }

    int sumStepsFromMonth(){
        int sum = 0;
        for (int steps : days){
            sum += steps;
        }
        return sum;
    }

    int maxSteps() {
        int indexOfDay = 0;
        for (int i = 0; i < days.length; i++) {
            if(days[i] > days[indexOfDay]){
                indexOfDay = i;
            }
        }

        return days[indexOfDay];
    }

    int bestSeries(int goalByStepsPerDay){
        int count = 0;
        int maxCount = 0;
        for (int day : days) {
            if (day >= goalByStepsPerDay) {
                count++;
            } else {
                if (maxCount < count) {
                    maxCount = count;
                }
                count = 0;
            }
        }
        return maxCount;
    }
}
