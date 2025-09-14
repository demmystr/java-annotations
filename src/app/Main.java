package app;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

public class Main {

    public static void main(String[] args) throws
            NoSuchMethodException,
            InvocationTargetException,
            IllegalAccessException {

        int n = 12;
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = ThreadLocalRandom.current().nextInt(100);

        System.out.println("Original: " + Arrays.toString(arr));

        ArrayUtils.mergeSort(arr);
        System.out.println("Sorted:   " + Arrays.toString(arr));

        System.out.println("\n=== Annotation metadata (via reflection) ===");
        for (Method m : ArrayUtils.class.getDeclaredMethods()) {
            MethodInfo mi = m.getAnnotation(MethodInfo.class);
            Author au = m.getAnnotation(Author.class);
            if (mi != null || au != null) {
                System.out.println("- Method: " + m.getName());
                if (mi != null) {
                    System.out.println("  MethodInfo: name=" + mi.name()
                            + ", returnType=" + mi.returnType()
                            + ", description=\"" + mi.description() + "\"");
                }
                if (au != null) {
                    System.out.println("  Author: " + au.firstName() + " " + au.lastName());
                }
            }
        }

        int target = arr[n / 3]; // pick a value that exists
        Method bs = ArrayUtils.class.getDeclaredMethod("binarySearch", int[].class, int.class);
        Object idx = bs.invoke(null, arr, target); // static method -> null instance
        System.out.println("\nbinarySearch(" + target + ") -> index = " + idx);
    }
}