package itk;

import java.util.HashMap;
import java.util.Map;

public class ArrayToMap {

    /*
    Можно через стрим
     */
    public Map<Object, Integer> gen (Object[] arr) {
        Map<Object, Integer> map = new HashMap<>();
        for (Object o : arr) {
            map.compute(o, (k,v)-> map.getOrDefault(k,0) + 1);
        }
        return map;
    }

    public Map<Object, Integer> genv2 (Object[] arr) {
        Map<Object, Integer> map = new HashMap<>();
        for (Object o : arr) {
            map.merge(o, 1, Integer::sum);
        }
        return map;
    }

    public Map<Object, Integer> genv3 (Object[] arr) {
        Map<Object, Integer> map = new HashMap<>();
        for (Object o : arr) {
            map.put(o, map.getOrDefault(o, 0) + 1);
        }
        return map;
    }



}
