class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        for(int i=0;i<image.length;i++){
            int left=0,right=image[i].length-1;
            while(left<right){
                int temp=image[i][left];
                image[i][left]=image[i][right];
                image[i][right]=temp;
                left++;
                right--;
            }
            for(int j=0;j<image[i].length;j++){
                image[i][j]=1-image[i][j];
            }
        }
        /*for(int i=0;i<image.length;i++){
            for(int j=0;j<image[0].length;j++){
                image[i][j]=1-image[i][j];
            }
        }*/
        return image;
    }
}