class hollow_rectangle{
    public static void main(String[] args) {
        int m=4;
        int n=6;
        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                if(i==1||j==1||i==m||j==n){
                    System.out.print("0");
                }
                else{
                    System.err.print(" ");
                }
            }
            System.out.println();
        }
    }
}
