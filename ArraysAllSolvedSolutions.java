
 class ArraysPractice25 {

    // Q1. Count odd and even numbers
    static int[] countOddEven(int[] arr) {
        int odd = 0;
        int even = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                odd++;
            } else {
                even++;
            }
        }
        return new int[]{odd, even};
    }

    // Q2. Average marks
    static double averageMarks(int[] arr) {
        if (arr.length == 0) return 0.0;

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        return (double) sum / arr.length;
    }

    // Q3. Return numbers greater than 50 and less than 100
    static int[] greaterThan50LessThan100(int[] arr) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 50 && arr[i] < 100) {
                count++;
            }
        }

        int[] result = new int[count];
        int j = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 50 && arr[i] < 100) {
                result[j] = arr[i];
                j++;
            }
        }
        return result;
    }

    // Q4. Difference between largest and smallest
    static int differenceMaxMin(int[] arr) {
        if (arr.length == 0) return 0;

        int max = arr[0];
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return max - min;
    }

    // Q5. Count passed students (pass mark = 35)
    static int countPassed(int[] marks) {
        int count = 0;

        for (int i = 0; i < marks.length; i++) {
            if (marks[i] >= 35) {
                count++;
            }
        }
        return count;
    }

    // Q6. Sum elements at indexes 0, 2, 4...
    static int sumEvenIndexes(int[] arr) {
        int sum = 0;

        for (int i = 0; i < arr.length; i = i + 2) {
            sum = sum + arr[i];
        }
        return sum;
    }

    // Q7. Count days hotter than previous day
    static int countHotterDays(int[] arr) {
        int count = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[i - 1]) {
                count++;
            }
        }
        return count;
    }

    // Q8. Double odd numbers and halve even numbers
    static int[] changeOddEven(int[] arr) {
        int[] result = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                result[i] = arr[i] * 2;
            } else {
                result[i] = arr[i] / 2;
            }
        }
        return result;
    }

    // Q9. Count numbers divisible by both 3 and 5
    static int countDivisibleBy3And5(int[] arr) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 15 == 0) {
                count++;
            }
        }
        return count;
    }

    // Q10. Number closest to the average
    static int closestToAverage(int[] arr) {
        if (arr.length == 0) return 0;

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        double average = (double) sum / arr.length;
        int closest = arr[0];
        double minDifference = Math.abs(arr[0] - average);

        for (int i = 1; i < arr.length; i++) {
            double difference = Math.abs(arr[i] - average);

            if (difference < minDifference) {
                minDifference = difference;
                closest = arr[i];
            }
        }
        return closest;
    }

    // Q11. Count days above 10000 and find best day
    static int[] stepCount(int[] steps) {
        int days = 0;
        int best = 0;

        for (int i = 0; i < steps.length; i++) {
            if (steps[i] > 10000) {
                days++;
            }
            if (i == 0 || steps[i] > best) {
                best = steps[i];
            }
        }
        return new int[]{days, best};
    }

    // Q12. Replace negative numbers with 0
    static int[] replaceNegative(int[] arr) {
        int[] result = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                result[i] = 0;
            } else {
                result[i] = arr[i];
            }
        }
        return result;
    }

    // Q13. Check whether array is strictly increasing
    static boolean isIncreasing(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] <= arr[i - 1]) {
                return false;
            }
        }
        return true;
    }

    // Q14. Sum of first and last numbers
    static int sumFirstLast(int[] arr) {
        if (arr.length == 0) return 0;

        return arr[0] + arr[arr.length - 1];
    }

    // Q15. Give 10% discount if total is above 1000
    static double shoppingAmount(int[] prices) {
        int total = 0;

        for (int i = 0; i < prices.length; i++) {
            total = total + prices[i];
        }

        if (total > 1000) {
            return total - (total * 0.10);
        }
        return total;
    }

    // Q16. Count palindrome numbers
    static int countPalindromes(int[] arr) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            int number = arr[i];

            if (number < 0) continue;

            int original = number;
            int reverse = 0;

            while (number > 0) {
                int digit = number % 10;
                reverse = reverse * 10 + digit;
                number = number / 10;
            }

            if (reverse == original) {
                count++;
            }
        }
        return count;
    }

    // Q17. Replace each number with sum of its digits
    static int[] digitSumArray(int[] arr) {
        int[] result = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            int number = Math.abs(arr[i]);
            int sum = 0;

            while (number > 0) {
                int digit = number % 10;
                sum = sum + digit;
                number = number / 10;
            }

            result[i] = sum;
        }
        return result;
    }

    // Q18. Count changes between positive and negative signs
    static int countSignChanges(int[] arr) {
        int count = 0;
        int previousSign = 0;

        for (int i = 0; i < arr.length; i++) {
            int currentSign = 0;

            if (arr[i] > 0) {
                currentSign = 1;
            } else if (arr[i] < 0) {
                currentSign = -1;
            }

            if (currentSign != 0) {
                if (previousSign != 0 &&
                    currentSign != previousSign) {
                    count++;
                }
                previousSign = currentSign;
            }
        }
        return count;
    }

    // Q19. Find over number with maximum runs
    static int bestOver(int[] runs) {
        if (runs.length == 0) return -1;

        int max = runs[0];
        int over = 1;

        for (int i = 1; i < runs.length; i++) {
            if (runs[i] > max) {
                max = runs[i];
                over = i + 1;
            }
        }
        return over;
    }

    // Q20. Count subjects where Ravi scored more than Sita
    static int countRaviHigher(int[] ravi, int[] sita) {
        int count = 0;

        for (int i = 0; i < ravi.length; i++) {
            if (ravi[i] > sita[i]) {
                count++;
            }
        }
        return count;
    }

    // Q21. Bigger number at each position
    static int[] biggerAtEachPosition(int[] a, int[] b) {
        int[] result = new int[a.length];

        for (int i = 0; i < a.length; i++) {
            if (a[i] > b[i]) {
                result[i] = a[i];
            } else {
                result[i] = b[i];
            }
        }
        return result;
    }

    // Q22. Numbers in first array that are not in second array
    static int[] notPresentInSecond(int[] a, int[] b) {
        int count = 0;

        for (int i = 0; i < a.length; i++) {
            boolean found = false;

            for (int j = 0; j < b.length; j++) {
                if (a[i] == b[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                count++;
            }
        }

        int[] result = new int[count];
        int k = 0;

        for (int i = 0; i < a.length; i++) {
            boolean found = false;

            for (int j = 0; j < b.length; j++) {
                if (a[i] == b[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                result[k] = a[i];
                k++;
            }
        }
        return result;
    }

    // Q23. Savings by choosing the cheaper shop for each item
    static int calculateSavings(int[] shopA, int[] shopB) {
        int savings = 0;

        for (int i = 0; i < shopA.length; i++) {
            if (shopB[i] < shopA[i]) {
                savings = savings + (shopA[i] - shopB[i]);
            }
        }
        return savings;
    }

    // Q24. Find player with highest total score
    static int highestScoringPlayer(int[] p1, int[] p2, int[] p3) {
        int total1 = 0;
        int total2 = 0;
        int total3 = 0;

        for (int i = 0; i < p1.length; i++) {
            total1 = total1 + p1[i];
            total2 = total2 + p2[i];
            total3 = total3 + p3[i];
        }

        if (total1 >= total2 && total1 >= total3) {
            return 1;
        } else if (total2 >= total1 && total2 >= total3) {
            return 2;
        } else {
            return 3;
        }
    }

    // Q25. Average of three arrays
    static double[] averageOfThreeArrays(int[] a, int[] b, int[] c) {
        double avg1 = averageMarks(a);
        double avg2 = averageMarks(b);
        double avg3 = averageMarks(c);

        return new double[]{avg1, avg2, avg3};
    }

    // Helper method to print an int array
    static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    // Helper method to print a double array
    static void printDoubleArray(double[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static void main(String[] args) {

        int[] a = {3, 8, 5, 12, 7};
        System.out.print("Q1: ");
        printArray(countOddEven(a));

        int[] marks = {70, 85, 90, 55};
        System.out.println("Q2: " + averageMarks(marks));

        int[] arr3 = {45, 67, 100, 52, 99, 120, 50};
        System.out.print("Q3: ");
        printArray(greaterThan50LessThan100(arr3));

        int[] arr4 = {14, 3, 27, 9};
        System.out.println("Q4: " + differenceMaxMin(arr4));

        int[] marks2 = {40, 22, 35, 90, 18};
        System.out.println("Q5: " + countPassed(marks2));

        int[] arr6 = {10, 3, 20, 7, 30};
        System.out.println("Q6: " + sumEvenIndexes(arr6));

        int[] temp = {30, 32, 31, 35, 36, 34, 37};
        System.out.println("Q7: " + countHotterDays(temp));

        int[] arr8 = {4, 7, 10, 3};
        System.out.print("Q8: ");
        printArray(changeOddEven(arr8));

        int[] arr9 = {15, 9, 30, 10, 45, 7};
        System.out.println("Q9: " + countDivisibleBy3And5(arr9));

        int[] arr10 = {2, 9, 4, 15};
        System.out.println("Q10: " + closestToAverage(arr10));

        int[] steps = {8000, 12000, 10500, 9000, 15000};
        System.out.print("Q11: ");
        printArray(stepCount(steps));

        int[] arr12 = {5, -3, 8, -1, 0};
        System.out.print("Q12: ");
        printArray(replaceNegative(arr12));

        int[] arr13 = {2, 5, 9, 14};
        System.out.println("Q13: " + isIncreasing(arr13));

        int[] arr14 = {7, 3, 9, 4};
        System.out.println("Q14: " + sumFirstLast(arr14));

        int[] prices = {400, 350, 450};
        System.out.println("Q15: " + shoppingAmount(prices));

        int[] arr16 = {121, 45, 7, 1331, 80};
        System.out.println("Q16: " + countPalindromes(arr16));

        int[] arr17 = {123, 45, 9};
        System.out.print("Q17: ");
        printArray(digitSumArray(arr17));

        int[] arr18 = {3, -2, -5, 4, 6, -1};
        System.out.println("Q18: " + countSignChanges(arr18));

        int[] runs = {6, 12, 4, 15, 9};
        System.out.println("Q19: " + bestOver(runs));

        int[] ravi = {78, 65, 90, 55, 82};
        int[] sita = {70, 80, 85, 60, 82};
        System.out.println("Q20: " + countRaviHigher(ravi, sita));

        int[] a21 = {4, 9, 2, 7};
        int[] b21 = {6, 3, 8, 7};
        System.out.print("Q21: ");
        printArray(biggerAtEachPosition(a21, b21));

        int[] a22 = {1, 4, 6, 8, 10};
        int[] b22 = {4, 8, 12};
        System.out.print("Q22: ");
        printArray(notPresentInSecond(a22, b22));

        int[] shopA = {100, 250, 80, 40};
        int[] shopB = {90, 260, 70, 45};
        System.out.println("Q23: " + calculateSavings(shopA, shopB));

        int[] p1 = {30, 45, 20};
        int[] p2 = {50, 10, 40};
        int[] p3 = {25, 35, 30};
        System.out.println("Q24: " + highestScoringPlayer(p1, p2, p3));

        int[] x = {10, 20, 30};
        int[] y = {5, 15};
        int[] z = {8, 8, 8, 8};
        System.out.print("Q25: ");
        printDoubleArray(averageOfThreeArrays(x, y, z));
    }
}

