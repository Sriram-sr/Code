import java.util.Scanner;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

class Solutions {
    private Scanner scanner;

    public Solutions() {
        this.scanner = new Scanner(System.in);
    }

    // Odd or Even

    public void findOddOrEven(int num) {
        if (num % 2 == 0) {
            System.out.println("Number is even");
        } else {
            System.out.println("Number is odd");
        }
    }

    // Greatest of three numbers

    public void findGreatestNumber() {
        int num1 = this.scanner.nextInt();
        int num2 = this.scanner.nextInt();
        int num3 = this.scanner.nextInt();

        if (num1 > num2 && num1 > num3) {
            System.out.println("Num 1 is the greatest");
        } else if (num2 > num1 && num2 > num3) {
            System.out.println("Num 2 is the greatest");
        } else if (num3 > num1 && num3 > num2) {
            System.out.println("Num 3 is the greatest");
        } else {
            System.out.println("No number is the greatest");
        }
        this.scanner.close();
    }

    // Sum of elements in a array

    public int findSumOfArrayElements() {
        int size = this.scanner.nextInt();
        int[] elements = new int[size];
        int sum = 0;

        for (int idx = 0; idx < size; idx++) {
            elements[idx] = this.scanner.nextInt();
            sum += elements[idx];
        }

        System.out.println(Arrays.toString(elements));
        this.scanner.close();

        return sum;
    }

    // Program to take take integers till you get 10 and print them in the end

    public void takeInputAndDisplay() {
        String allIntegers = "";

        int inputNumber = 0;
        while (inputNumber != 10) {
            inputNumber = this.scanner.nextInt();
            allIntegers += inputNumber + " ";
        }
        System.out.println(allIntegers);
        this.scanner.close();
    }

    // Given a positive integer n, count the number of digits in n that divide n
    // evenly

    public int evenlyDivides(int n) {
        int originalValue = n;
        int count = 0;
        int rem;

        while (n > 0) {
            rem = n % 10;
            n /= 10;
            if (rem == 0) {
                continue;
            }
            if (originalValue % rem == 0) {
                count += 1;
            }
        }

        return count;
    }

    // Print pairs sum from Array

    public void printPairSum(int[] list) {
        for (int i = 0; i < list.length; i++) {
            for (int j = i + 1; j < list.length; j++) {
                System.out.println("(" + list[i] + "+" + list[j] + ")" + "=" + (list[i] + list[j]));
            }
        }
    }

    // Power Of Numbers

    public int powerOfNumbers(int n) {
        int originalNum = n;
        int rem, power = 0;

        while (n > 0) {
            rem = n % 10;
            power = power * 10 + rem;
            n /= 10;
        }

        return (int) Math.pow(originalNum, power);
    }

    // Min and Max in Array

    public ArrayList<Integer> getMinMaxOfArray(int[] arr) {
        ArrayList<Integer> finalList = new ArrayList<>();
        finalList.add(arr[0]);
        finalList.add(arr[0]);

        for (int ele : arr) {
            if (ele < finalList.get(0)) {
                finalList.set(0, ele);
            } else if (ele > finalList.get(1)) {
                finalList.set(1, ele);
            }
        }

        return finalList;
    }

    // Longest Common Prefix

    public String longestCommonPrefix(String[] str) {
        /**
         * String sample = str[0], temp;
         * String prefix = "";
         * for (int wordIdx = 1; wordIdx < str.length; wordIdx++) {
         * temp = "";
         * for (int charIdx = 0; charIdx < Math.min(sample.length(),
         * str[wordIdx].length()); charIdx++) {
         * if (str[wordIdx].charAt(charIdx) == sample.charAt(charIdx)) {
         * temp += sample.charAt(charIdx);
         * } else {
         * break;
         * }
         * }
         * if (temp == "") {
         * prefix = "";
         * break;
         * }
         * if (prefix.length() == 0 || temp.length() < prefix.length()) {
         * prefix = temp;
         * }
         * }
         *
         * return prefix;
         */

        // Optimal

        Arrays.sort(str);
        String first = str[0];
        String last = str[str.length - 1];

        String prefix = "";
        for (int idx = 0; idx < Math.min(first.length(), last.length()); idx++) {
            if (first.charAt(idx) != last.charAt(idx)) {
                break;
            } else {
                prefix += first.charAt(idx);
            }
        }

        return prefix;
    }

    public boolean isLeapYear(int year) {
        if (year % 400 == 0) return true;
        else if (year % 4 == 0) return true;
        else return false;
    }

    public void leapYearInRange(int start, int end) {
        for (int year = start; year <= end; year++) {
            if (isLeapYear(year)) System.out.println(year);
        }
    }

    // Max handshakes in a room
    public int maxHandshakes(int n) {
        return n * (n - 1) / 2;
    }

    public int[] swapAdjacents(int[] arr) {
        int temp;

        for (int idx = 0; idx < arr.length; idx++) {
            if (idx % 2 == 1) {
                temp = arr[idx];
                arr[idx] = arr[idx - 1];
                arr[idx - 1] = temp;
            }
        }

        return arr;
    }

    public int countOperations(int n) {
        int cnt = 0;

        while (n != 0) {
            if (n % 2 == 0) n /= 2;
            else n -= 1;
            cnt += 1;
        }

        return cnt;
    }

    public int findInsertPosition(int[] arr, int k) {
        // Brute O(n) time and O(1) space

        // for (int idx = 0; idx < arr.length; idx++) {
        // if (arr[idx] == k) return idx;
        // else if (arr[idx] > k) return idx;
        // }
        //
        // return arr.length;

        // Optimal

        int low = 0;
        int high = arr.length - 1;
        int mid;

        while (low <= high) {
            mid = low + (high - low) / 2;

            if (arr[mid] == k) return mid;
            else if (arr[mid] < k) low = mid + 1;
            else high = mid - 1;
        }

        return low;
    }

    public int countSubStrings(String S, String sub) {
        // Brute O(n * m)

        int count = 0;
        boolean match;

        for (int idx = 0; idx < S.length() - sub.length() + 1; idx++) {
            match = true;
            for (int subIdx = idx; subIdx < idx + sub.length(); subIdx++) {
                if (S.charAt(subIdx) != sub.charAt(subIdx - idx)) {
                    match = false;
                    break;
                }
            }
            if (match) count++;
        }

        return count;
    }

    public int[] runningSum(int[] arr) {
        int sum = 0;

        for (int idx = 0; idx < arr.length; idx++) {
            sum += arr[idx];
            arr[idx] = sum;
        }

        return arr;
    }

    public int sumOfDigits(int num) {
        int sum = 0;
        int rem;

        while (num > 0) {
            rem = num % 10;
            sum += rem;
            num /= 10;
        }

        return sum;
    }

    public int[] sumOfEachDigits(int[] arr) {
        // O (N * log M) where M is the number with max digits

        for (int idx = 0; idx < arr.length; idx++) {
            arr[idx] = sumOfDigits(arr[idx]);
        }

        return arr;
    }

    public HashMap<Integer, Integer> getFrequency(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int ele : arr) {
            map.put(ele, map.getOrDefault(ele, 0) + 1);
        }

        return map;
    }

    public List<List<Integer>> getSublists(int[] arr, int n, int k) {
        // Optimal O(n) time and O(n) space

        int sublistsInRange = n / k;
        int extraValues = n % k;
        int totalSubLists = extraValues > 0 ? sublistsInRange + 1 : sublistsInRange;

        List<List<Integer>> result = new ArrayList<>();
        int ptr = 0;
        List<Integer> subList;

        for (int idx = 0; idx < totalSubLists; idx++) {
            subList = new ArrayList<>();
            if (extraValues > 0 && idx == totalSubLists - 1) {
                for (int subIdx = 0; subIdx < extraValues; subIdx++) {
                    subList.add(arr[ptr]);
                    ptr++;
                }
            } else {
                for (int subIdx = 0; subIdx < k; subIdx++) {
                    subList.add(arr[ptr]);
                    ptr++;
                }
            }
            result.add(subList);
        }

        return result;
    }

    public int majorityElement(int[] nums) {
        // O(n) time and O(1) space

        int majEle = -1;
        int cnt = 0;

        for (int ele : nums) {
            if (cnt == 0) {
                majEle = ele;
                cnt = 1;
            } else if (ele == majEle) {
                cnt++;
            } else {
                cnt--;
            }
        }

        return majEle;
    }

    public List<Integer> leaders(int[] nums) {
        List<Integer> result = new ArrayList<>();
        int n = nums.length;

        if (n == 1) {
            result.add(nums[0]);
            return result;
        }

        int leader = nums[n - 1];
        result.add(leader);

        for (int idx = n - 2; idx >= 0; idx--) {
            if (nums[idx] > leader) {
                leader = nums[idx];
                result.add(nums[idx]);
            }
        }

        int left = 0;
        int right = result.size() - 1;
        int temp;

        while (left < right) {
            temp = result.get(right);
            result.set(right, result.get(left));
            result.set(left, temp);
            left++;
            right--;
        }

        return result;
    }

    public void getNFibonacciNumbers(int n) {
        // int cnt = 0;
        // int n1 = 0;
        // int n2 = 1;
        // int sum;
        //
        // System.out.println(n1);
        // System.out.println(n2);
        // while (cnt < n - 2) {
        // sum = n1 + n2;
        // System.out.println(sum);
        // n1 = n2;
        // n2 = sum;
        // cnt++;
        // }

        // Approach 2

        int first = 0;
        int last = 1;
        int next;

        for (int val = 0; val < n; val++) {
            System.out.println(first);

            next = first + last;
            first = last;
            last = next;
        }
    }

    public int secondLargestElement(int[] nums) {
        if (nums.length < 2) {
            return -1;
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int val : nums) {
            if (val > largest) {
                secondLargest = largest;
                largest = val;
            } else if (val > secondLargest & val != largest) {
                secondLargest = val;
            }
        }

        if (secondLargest == Integer.MIN_VALUE) return -1;

        return secondLargest;
    }

    public List<Object> removeEmptyLists(List<Object> inputList) {
        // Sample input - [This, [], [3, 4, []], 4, [[], []], false]

        List<Object> result = new ArrayList<>();

        for (Object ele : inputList) {
            if (ele instanceof List) {
                @SuppressWarnings("unchecked") List<Object> cleanedSubList = removeEmptyLists((List<Object>) ele);

                if (!cleanedSubList.isEmpty()) result.add(cleanedSubList);
            } else {
                result.add(ele);
            }
        }

        return result;
    }

    public void moveZeroes(int[] nums) {
        int[] result = new int[nums.length];
        int idx = 0;

        for (int ele : nums) {
            if (ele != 0) {
                result[idx] = ele;
                idx++;
            }
        }

        for (int eleIdx = 0; eleIdx < nums.length; eleIdx++) {
            nums[eleIdx] = result[eleIdx];
        }

        System.out.println(Arrays.toString(nums));
    }

    public List<Integer> findDuplicateElements(int[] arr) {
        // Worst time complexity

        if (arr.length == 0) return new ArrayList<>();

        int max = arr[0];

        for (int ele : arr) {
            if (ele > max) max = ele;
        }

        int[] hash = new int[max + 1];

        for (int ele : arr)
            hash[ele] += 1;

        List<Integer> result = new ArrayList<>();

        for (int idx = 0; idx < hash.length; idx++) {
            if (hash[idx] > 1) result.add(idx);
        }

        return result;
    }

    public String largeOddNum(String s) {
        // Optimal O(n) time & O(1) space

        int lastIdx = -1;
        for (int idx = s.length() - 1; idx >= 0; idx--) {
            if (s.charAt(idx) % 2 == 1) {
                lastIdx = idx;
                break;
            }
        }

        if (lastIdx == -1) return "";

        int firstIdx = -1;
        for (int idx = 0; idx < s.length(); idx++) {
            if (s.charAt(idx) != '0') {
                firstIdx = idx;
                break;
            }
        }

        return s.substring(firstIdx, lastIdx + 1);
    }

    public boolean isomorphicString(String s, String t) {
        int[] sMap = new int[256];
        int[] tMap = new int[256];

        for (int idx = 0; idx < s.length(); idx++) {
            if (sMap[s.charAt(idx)] != tMap[t.charAt(idx)]) {
                return false;
            }

            sMap[s.charAt(idx)] = idx + 1;
            tMap[t.charAt(idx)] = idx + 1;
        }

        return true;
    }

    public boolean rotateString(String s, String goal) {
        // O(N ^ 2) time and O(N) space

//        int n = s.length();
//
//        for (int idx = 0; idx < n; idx++) {
//            if ((s.substring(idx + 1, n) + s.substring(0, idx + 1)).equals(goal)) {
//                return true;
//            }
//        }
//
//        return false;

        // Approach 2

        // O(N) time and O(N) space
        return (s + s).contains(goal);
    }

    public boolean anagramStrings(String s, String t) {
        // O(N) time & O(k) space

//        HashMap<Character, Integer> sMap = new HashMap<>();
//        HashMap<Character, Integer> tMap = new HashMap<>();
//
//        for (int idx = 0; idx < s.length(); idx++) {
//            sMap.put(s.charAt(idx), sMap.getOrDefault(s.charAt(idx), 0) + 1);
//            tMap.put(t.charAt(idx), tMap.getOrDefault(t.charAt(idx), 0) + 1);
//        }
//
//        for (Map.Entry<Character, Integer> entry : sMap.entrySet()) {
//            if (!tMap.containsKey(entry.getKey()) || !tMap.get(entry.getKey()).equals(entry.getValue())) {
//                return false;
//            }
//        }
//
//        return true;

        // Optimal O(N) time & O(1) time

        if (s.length() != t.length()) {
            return false;
        }

        int[] freqS = new int[26], freqT = new int[26];
        for (int idx = 0; idx < s.length(); idx++) {
            freqS[s.charAt(idx) - 'a']++;
            freqT[t.charAt(idx) - 'a']++;
        }

        for (int charIdx = 0; charIdx < freqS.length; charIdx++) {
            if (freqS[charIdx] != freqT[charIdx]) {
                return false;
            }
        }

        return true;
    }

    class Pair {
        int freq;
        char ele;

        Pair(int freq, char ele) {
            this.freq = freq;
            this.ele = ele;
        }
    }

    public List<Character> frequencySort(String s) {
        Pair[] hash = new Pair[26];

        for (int idx = 0; idx < hash.length; idx++) {
            hash[idx] = new Pair(0, (char) (idx + 'a'));
        }

        for (int idx = 0; idx < s.length(); idx++) {
            hash[s.charAt(idx) - 'a'].freq++;
        }

        Arrays.sort(hash, (p1, p2) -> {
            if (p1.freq != p2.freq) return p2.freq - p1.freq;
            return p1.ele - p2.ele;
        });

        List<Character> ans = new ArrayList<>();

        for (int idx = 0; idx < hash.length; idx++) {
            if (hash[idx].freq == 0) break;
            ans.add(hash[idx].ele);
        }

        return ans;
    }
}

public class Programs {
    public static void main(String[] args) {
        Solutions solutions = new Solutions();
        System.out.println(solutions.frequencySort("ccbbddaaa"));
    }
}
