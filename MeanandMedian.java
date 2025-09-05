class MeanandMedian {
    public int mean(int[] arr) {
        int num=0,mean;
        for(int i=0;i<arr.length;i++){
            num+=arr[i];
        }
        mean=num/arr.length;
        return mean;
    }

    public int median(int[] arr) {
        Arrays.sort(arr);
        int median;
        if(arr.length%2!=0){
            median=arr[(arr.length-1)/2];
        }else{
            median=(arr[arr.length/2]+arr[((arr.length-1)/2)])/2;
        }return median;
    }
}