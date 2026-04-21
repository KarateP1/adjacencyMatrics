import java.util.*;
import java.io.*;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(new File("src/txt.txt"));
        int[][] matrix = new int[6][6];
        while(in.hasNext()){
            int first = in.nextInt();
            int second = in.nextInt();

            matrix[first][second] = 1;
            matrix[second][first]  = 1;
        }

        for(int i = 0; i< matrix.length; ++i){
            for(int j = 0; j<matrix[0].length; ++j){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }
}
