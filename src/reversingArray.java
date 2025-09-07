public class reversingArray {
    public static void main(String[] args) {
        int num[]={2,4,8,10,12};
        reverse(num);
        for(int i=0; i<num.length; i++){
            System.out.print(num[i]+" ");
        }

    }
    public static void reverse(int num[]){
        int first=0,last=num.length-1;
        while(first<last){
            int temp=num[first];
            num[first]=num[last];
            num[last]=temp;

            first++;
            last--;
        }

    }
}
