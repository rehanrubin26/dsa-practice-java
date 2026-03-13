package Strings_Java;

public class Stringdemo {
// Ques1 Remove Outermost
    public String outer(String str){
        StringBuilder sb=new StringBuilder();
        int count=0;
        for(char ch:str.toCharArray()){
            if(ch=='('){
                if(count>0){
                    sb.append(ch);
                }
            }else{
                count--;
                if(count>0){
                    sb.append(ch);
                }
            }

        }
        return sb.toString();
    }
    public static void main(String[] args) {
        String str="(()()))(())";
        Stringdemo sd=new Stringdemo();
        String ans=sd.outer(str);
        System.out.println(ans);
    }
}
