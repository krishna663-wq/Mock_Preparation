package dsa;
import java.util.*;
public class tossandscore {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine(); // HHTHTTHHHT
        System.out.println(toss(s));
    }
    public static int toss(String s){
        int score = 0;
        int countHeads = 0;

        for(int i=0;i<s.length();i++){
            char toss = s.charAt(i);

            if(toss == 'H'){
                score += 2;
                countHeads += 1;
            } else{
                score -= 1;
                countHeads = 0;
            }
            if(countHeads == 3){
                break;
            }
        }
        return score;
    }
}