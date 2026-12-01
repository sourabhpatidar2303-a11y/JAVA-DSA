public class Problem30 {
    public static void diagonalSum(int matrix[][]){
        int primaryDia=0,secondaryDia=0;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(i==j){
                    primaryDia+=matrix[i][j];
                }
                else if(i==matrix.length-1-j){
                    secondaryDia+=matrix[i][j];
                }
            }
        }
        System.out.println(primaryDia+secondaryDia);

    }
    public static void main (String args[]){
        int matrix[][]={{0,1,2},{3,4,5},{6,7,8}};
        diagonalSum(matrix);

    }
    
}
