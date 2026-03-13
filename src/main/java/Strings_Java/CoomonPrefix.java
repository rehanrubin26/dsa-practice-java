package Strings_Java;

public class CoomonPrefix {
    static String common(String[] str1){
        //str1.split(" ");
        int n=str1.length;
        String prefix=str1[0];     // flower
        for(int i=1;i< str1.length;i++){
            while(!str1[i].startsWith(prefix)){      //flow.start(flower)  false // prefix=flowee
                // flight.st(flower) false;


                if(prefix.isEmpty()){
                    return "";
                }

                prefix=prefix.substring(0,prefix.length()-1);
                // (0,5) prefix=flower;
                // (
            }

        }
        return prefix;
    }
    public static void main(String[] args) {
        String str[]={"rohan","rohan","rohti"};
        String ans=common(str);
        System.out.println(ans);



      //  System.out.println(str.startsWith(str1));
    }
}
