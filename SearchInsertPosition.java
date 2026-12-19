// Given a sorted array of distinct integers and a target value, return the index if the target is found. If not, return the index where it would be if it were inserted in order.

// You must write an algorithm with O(log n) runtime complexity.


// nums = [1,3,5,6], target = 5


public class SearchInsertPosition
{
    public static void main(String args[])
    {
        int[] arr = {1,3,5,6};
        int target = 7;

        int result = giveIndex(arr, target);

        System.out.println("Result = " + result);
    }

    public static int giveIndex(int[] arr, int target)
    {
        int start = 0;
        int end = arr.length -1;
        int mid = 0;
        while(start<=end)
        {
            mid = (start+end)/2;

            if(target == arr[mid])
            {
                return mid;
            }
            else if(target > arr[mid])
            {
                start = mid+1;
            }
            else
            {
                end = mid-1;
            }
        }
        
        return start;
    }
}