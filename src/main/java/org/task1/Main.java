package org.task1;

import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) throws Exception {
        String s = new String("hello world");

        Field value = String.class.getDeclaredField("value");
        value.setAccessible(true);
        Object v = value.get(s);

        String rep = "123";
        byte[] arr = (byte[]) v;
        byte[] repl = rep.getBytes(StandardCharsets.ISO_8859_1);
        if (repl.length <= arr.length) {
            System.arraycopy(repl, 0, arr, 0, repl.length);
            for (int i = repl.length; i < arr.length; i++) arr[i] = 0;
        } else {
            value.set(s, repl);
        }

        System.out.println(s);
    }
}
