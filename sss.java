public class sss{
    String name;

    static void changeName(sss s){
        //changing original
        s.name="xyz";
    }
public static void main(String[] args){
        sss s1=new sss();
        s1.name="ABC";
        System.out.println("before:" + s1.name);
        changeName(s1);
        System.out.println("after:" + s1.name);

}
}

