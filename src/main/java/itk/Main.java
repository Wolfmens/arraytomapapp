package itk;

import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayToMap gen = new ArrayToMap();
        String[] arr = {"a", "b", "c", "c", "a"};
        Map<Object, Integer> gen1 = gen.gen(arr);
        Map<Object, Integer> gen2 = gen.genv2(arr);
        Map<Object, Integer> gen3 = gen.genv3(arr);

        gen3.forEach((k,v)->{
            System.out.println(k + " : " + v);
        });




    }
}