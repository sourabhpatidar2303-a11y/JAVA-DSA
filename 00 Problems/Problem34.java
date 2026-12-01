public class Problem34 {
    public static void main(String[] args) {
        String fruits[]={"mango","apple","banana"};
        
        //Lexicogr method 
        // String1.compareTo(String2)
        // if upper statment retrun 0 than String1 and Strimg2 is equal
        // if upper statment retrun (-)negetive value  than String2 larger then String1
        // if upper statment retrun (+)posetive value  than String1 larger then String2

        String largest=fruits[0];
        for(int i=1;i<fruits.length;i++){
            if(largest.compareTo(fruits[i])<0){
                largest=fruits[i];
            }
        }
        System.out.println("largest String is:"+largest);
    }
    
}
