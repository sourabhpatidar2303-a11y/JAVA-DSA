public class ClearRangeOfBits {
    public static int clearRangeBits(int nums,int i,int j){
        int iBitMark=(-1)<<i;
        int jBitMArk=(-1)<<(j+1);
        int resultBitMark=iBitMark^jBitMArk;
        return nums&(~resultBitMark);

    }
    public static void main(String[] args) {
        int nums=0b100111010011;
        int i=2;
        int j=7;
        int result=clearRangeBits(nums,i,j);
        System.out.println(Integer.toBinaryString(result));


    }
    
}
