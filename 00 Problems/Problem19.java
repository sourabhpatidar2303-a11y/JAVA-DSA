public class Problem19 {
    public static void main(String args[]){
        int n=5;
        int r=2;
        int nume=1;
        int dino1=1;
        int deno2=1;
        for(int i=1;i<=n;i++){
            nume=nume*i;   
            }
            
        for(int f=1;f<=r;f++){
                dino1=dino1*f;    
        }

        for(int z=1;z<=(n-r);z++){
                deno2=deno2*z;
            }
            
        int x=dino1*deno2;
        int ans=nume/x;
        System.out.println(ans);
    }
    
}
