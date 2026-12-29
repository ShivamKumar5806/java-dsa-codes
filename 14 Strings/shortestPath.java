public class shortestPath {

    public static float getShortestPath(String str){
        int x=0, y=0;
        for(int i=0;i<str.length();i++){
            // East
            if(str.charAt(i) == 'E'){
                x += 1;
            }
            //West
            else if(str.charAt(i) == 'W'){
                x -= 1;
            }
            //North
            else if(str.charAt(i) == 'N'){
                y += 1; 
            }
            //South
            else{
                y -= 1;
            }
        }
        int X2 = x*x;
        int Y2 = y*y;
        return (float)(Math.sqrt(X2+Y2));
    }
    public static void main(String[] args){
        String str = "WNEENESENNN";
        System.out.println(getShortestPath(str));
    }
}
