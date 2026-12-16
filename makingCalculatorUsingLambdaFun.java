interface MyCalculator{
    int Calc(int a,int b);
   
}
public class Main{
 public static void main(String[] args) {
    MyCalculator sum = (fst,snd) -> fst+snd; 
     MyCalculator sub = (fst,snd) -> fst-snd;
     MyCalculator mul = (fst,snd) -> fst*snd;
     
    System.out.println(MyCal(5,3,sum));
     System.out.println(MyCal(5,3,sub));
     System.out.println(MyCal(5,3,mul));
 }

 public static int MyCal(int a,int b,MyCalculator Op) {
     return Op.Calc(a,b);
 }

}
