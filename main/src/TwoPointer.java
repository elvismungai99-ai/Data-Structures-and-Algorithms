import java.util.*;



public class TwoPointer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("number of elements in the array");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the elements in the array");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("enter the target");
        int target = sc.nextInt();

        List<int[]> result = twosum(arr, target);

        System.out.println("results");

        if (result.isEmpty()) {
            System.out.print("no pairs found" +target);
        } else {
            System.out.println("pairs that sum to "+target +":");
            for (int[] pair : result) {
                System.out.println(arr[pair[0]] +" "+ arr[pair[1]]
                +"=" + target
                +"(indices: " + pair[0] + " " + pair[1] + ")");
            }
            System.out.println("total pairs found: "+ result.size());
        }

        sc.close();


    }

    public static List<int[]> twosum(int[] arr, int target) {
        List<int[]> pairs = new ArrayList<>();
        int left = 0, right = arr.length - 1;
        while (left < right) {

            int current = arr[left] + arr[right];
            if (current == target) {
                pairs.add(new int[]{left,right});
                left++;
                right--;

            } else {
                if (current < target) {
                    left++;
                } else {

                    right--;
                }
//                return new int[]{};
            }
        }
        return pairs;
    }
}
//        return arr;
//
//
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = i + 1; j < arr.length; j++) {
//                if (arr[i] + arr[j] == target) {
//                    System.out.println("pair:" +  arr[i] + ", " + arr[j]);
//                }
//            }
//        }
//        return arr;
//
//    public static int[] twosum ( int[] numbers, int target){
//
//            int left = 0, right = numbers.length - 1;
//            while (left < right) {
//                int sum = numbers[left] + numbers[right];
//                if (sum == target) return new int[]{left + 1, right + 1};
//                else if (sum < target) left++;
//                else right--;
//            }
//            return new int[]{-1, -1};
//        }
//    }


