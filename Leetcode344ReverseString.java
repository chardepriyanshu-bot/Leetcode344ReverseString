package array.TwoPointer;

import java.util.Arrays;
public class Leetcode344ReverseString {

	 public static void reverseString(char[] c) {
		    
         int start=0;
         int end=c.length-1;
         while(start<end){
             char ch=c[start];
             c[start]=c[end];
             c[end]=ch;
             start++;
             end--;
         }
           System.out.println(Arrays.toString(c));
 }

}
