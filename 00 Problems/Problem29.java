public class Problem29 {
    public static void spiralMatrix(int matrix[][]){
        int startRow=0;
        int endRow=matrix.length-1;
        int starColum=0;
        int endColum=matrix[0].length-1;
        
        while (endRow>startRow) {
            for(int i=starColum;i<=endColum;i++){
            System.out.print(matrix[startRow][i]+" ");
        }
        for(int i=startRow+1;i<=endRow;i++){
            System.out.print(matrix[i][endColum]+" ");
        }
        for(int i=endColum-1;i>=starColum;i--){
            System.out.print(matrix[endRow][i]+" ");
        }
        for(int i=endRow-1;i>=startRow+1;i--){
            System.out.print(matrix[i][starColum]+" ");
        }
        startRow++;
        endRow--;
        starColum++;
        endColum--;
            
        }
        

    }
    public static void main(String args[]){
        int matrix[][]={{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        spiralMatrix(matrix);
        
    }
    
}
