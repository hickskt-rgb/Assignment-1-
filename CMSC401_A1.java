// Kamarre Hicks
import java.util.Scanner;

public class CMSC401_A1 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

  // Read N
  int N = sc.nextInt();

  // Read array
  int[] arr = new int[N];
  for (int i = 0; i < N; i++) {
    arr[i] = sc.nextInt();
  }
  sc.close();

  // Phase 1: Find at most 2 potential using modified Boyer-Moore
  // We maintain 2 candidates and 2 counters
  int candidate1 = 0, candidate2 = 0;
  int count1 = 0, count2 = 0;

  for (int i = 0; i < N; i++) {
      int num = arr[i];

    // Check if current number matches candidate1
    if (count1 > 0 && candidate1 == num) {
        count1++;
    } 
    // Check if current number matches candidate2
    else if (count2 > 0 && candidate2 == num) {
        count2++;
    }
    // If count1 is 0, make this number the new candidate1
    else if (count1 == 0) {
        candidate1 = num;
        count1 = 1;
    }
    // If count2 is 0, make this number the new candidate2
    else if (count2 == 0) {
        candidate2 = num;
        count2 = 1;
    }
    // Current number is different from both candidates
    // Decrement both counters (like removing 3 different elements)
    else {
        count1--;
        count2--;
    }
  }

  // Phase 2: Count actual occurences of candidates
  int actualCount1 = 0, actualCount2 = 0;

  for (int i = 0; i < N; i++) {
      if (count1 > 0 && arr[i] == candidate1) {
        actualCount1++;
      }
      if (count2 > 0 && arr[i] == candidate2) {
        actualCount2++;
      }
}

// Phase 3: CHeck which candidates have count > N/3
int threshold = N / 3;
boolean found1 = (count1 > 0 && actualCount1 > threshold);
boolean found2 = (count2 > 0 && actualCount2 > threshold);

// Handle case where both candidates might be the same
if (count1 > 0 && count2 > 0 && candidate1 == candidate2) {
    found2 = false;
}

// Output results
if (!found1 && !found2) {
  // No element occurs more than N/3 times
  System.out.println(-1);
} else if (found1 && !found2) {
  // Only candidate1 qualifies
  System.out.println(candidate1 + " " + actualCount1);
} else if (!found1 && found2) {
  // Only candidate2 qualifies
  System.out.println(candidate2 + " " + actualCount2);
} else {
  // Both candidates qualify  -print smaller first 
  if (candidate1 <= candidate2) {
     System.out.println(candidate1 + " " + actualCount1 + " " + candidate2 + " " + actualCount2);
  } else {
    System.out.println(candidate2 + " " + actualCount2 + " " + candidate1 + " " + actualCount1);
  }
}
}
}
    
