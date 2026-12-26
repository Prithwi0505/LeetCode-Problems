/** 
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is higher than the picked number
 *			      1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */

public class Solution extends GuessGame {
    public int guessNumber(int n) {
        int left = 1;
        int right = n;
        while(left <= right){
            int num = left + ((right - left) / 2);
            int res = guess(num);
            if(res == 0) return num;
            else if(res == -1) right = num-1;
            else if(res == 1) left = num+1;
        }
        return 0;
    }
}