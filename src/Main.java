import java.util.ArrayList;
import java.util.Scanner;
import java.util.stream.*;


public class Main
{
    static void convert(String str)
    {
        int[] arr={0};

        Gatherer <Integer, ArrayList<Integer>,Integer> gath =Gatherer.ofSequential
                (
                        () -> {
                          ArrayList sd=  new ArrayList<>();
                            sd.add(0);
                            return sd;
                            },
                        (state,elem, down)->
                        {
                            if (arr[0]==3)
                            {
                                arr[0]=0;

                               down.push(state.get(0));
                               state.add(0,0);
                            }

                                Integer  x= elem*((int)Math.pow(2,arr[0])) + state.get(0);

                                state.add(0, x);
                                arr[0]++;




                            return true;

                        },
                        (state,down)->{
                            if(state.get(0)!=0) down.push(state.get(0));
                        }
                );

        str.chars().mapToObj(s->(char)s-'0').collect(Collectors.toList()).reversed().stream()
                .gather(gath).collect(Collectors.toList())
                  .reversed().stream()
                  .forEach(System.out::print);






    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter your number: ");
        String str = sc.nextLine();
        sc.close();

        convert(str);
    }
}
