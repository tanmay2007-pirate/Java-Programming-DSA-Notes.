import java.util.*;
public class practise1 {


    public static int mostWater(int h []){

        int max = Integer.MIN_VALUE;

        int i = 0;
        int j = h.length-1;
        int n = h.length - 1;

        while(i < j){

            int min = Math.min(h[i] , h[j]);

            max = Math.max(max , n * min);

            if(h[i] == h[j]){
                i++;
                n--;
            }else if(h[i] < h[j]){
                i++;
                n--;
            }else{
                j--;
                n--;
            }

        }


        return max;
    }

    public static boolean targetsum(ArrayList<Integer> list , int target){

        int start=0 , end=0 ;
        for(int i = 1 ; i < list.size() ;i++){
            if( list.get(i-1) > list.get(i)){
                start += i;
                end += i-1;
                break;
            }
        }

        while(start != end){

            int sum = list.get(start) + list.get(end);

            if(sum == target){
                return true;
            }else if(sum <= target){
                start = (start+1)%list.size();
            }else{
                end = ( end - 1 + list.size() ) % list.size();
            }
        }

        return false;


    }

    public static void main(String args[]){

        // // classname objname = new constructor

        // ArrayList<Integer> list = new ArrayList<>();

        // ArrayList<String> list2 = new ArrayList<>();

        // ArrayList<Boolean> list3 = new ArrayList<>();



        // //T.C = O(1)

        // list.add(1);
        // list.add(2);
        // list.add(3);
        // list.add(4);

        // System.out.println(list);

        // System.out.println(list.get(0));
        // System.out.println(list.get(3));
        // list.add(1,5);
        // System.out.println(list.get(1));
        // System.out.println(list);


        // list.remove(1);
        // IO.println(list);

        // list.set(3,10);
        // IO.println(list);

        // IO.println(list.contains(10));


        // IO.println(list.size());


        // for(int i = 0 ; i < list.size() ; i++){
        //     IO.print(list.get(i)+" ");
        // }
        // IO.println();



        // int i  = 0;
        // int j = list.size() - 1;

        // while(i < j){
        //     Integer temp = list.get(i);
        //     list.set(i , list.get(j));
        //     list.set(j , temp);
        //     i++;
        //     j--;
        // }
        // IO.println(list);

        // Integer max = Integer.MIN_VALUE;

        // for(Integer num : list){
        //     max = Math.max(max , num);
        // }

        // IO.println(max);

        // // list.sort(null);
        // Collections.sort(list);
        // IO.println(list);

        // // list.sort(Collections.reverseOrder());

        // Collections.sort(list , Collections.reverseOrder());
        // IO.println(list);


        // // Multidimensional Arraylists

        // ArrayList<ArrayList<Integer>> mainlist = new ArrayList<>();

        // ArrayList<Integer> l = new ArrayList<>();

        // l.add(1);
        // l.add(2);
        // l.add(3);
        // l.add(4);
        // l.add(5);

        // ArrayList<Integer> l2 = new ArrayList<>();

        // l2.add(7);
        // l2.add(8);
        // l2.add(9);
        // l2.add(10);
        // l2.add(11);

        // ArrayList<Integer> l3 = new ArrayList<>();

        // l3.add(12);
        // l3.add(13);
        // l3.add(14);
        // l3.add(15);
        // l3.add(16);

        // mainlist.add(l);
        // mainlist.add(l2);
        // mainlist.add(l3);

        // for(int k = 0 ; k < mainlist.size() ; k++){

        //     ArrayList<Integer> currlist = mainlist.get(k);

        //     for(int m = 0 ; m < currlist.size() ; m++){
        //         IO.print(currlist.get(m) + " ");
        //     }
        //     IO.println();
        // }

        // IO.println(mainlist);
        
        


        // int h [] = {1, 8 ,6 ,2,5,4, 8,3,7};
        
        // int mostwater = mostWater(h);
        // IO.println(mostwater);


        // int most = Integer.MIN_VALUE;

        // int n = h.length -1 ;
        // for(int i =0 ; i < h.length ; i++){

        //     for(int j = i+1 ; j < h.length ; j++){

        //         int area = Math.min(h[i] , h[j]) * (j - i);

        //         most = Math.max(most , area);
        //     }
        // }

        // IO.println("By brute force also mostWater is : " + most);


        // pair sum - 1



        ArrayList<Integer> list = new ArrayList<>();

        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);


        System.out.println(targetsum(list , 21) );









    }
}
