package com.example.mydesugardemo;

import android.os.Build;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class MyDemo {

    public static void test() {
        // use copyonwritearraylist instead of ArrayList
        List<Implementation> coll = new CopyOnWriteArrayList<>();
        coll.add(new Implementation());
        if (Build.VERSION.SDK_INT >= 24) {
            coll.sort(new Comparator<Implementation>() {
                @Override
                public int compare(Implementation lhs, Implementation rhs) {
                    return rhs.priority - lhs.priority;
                }
            });
        } else {
            ArrayList<Implementation> temp = new ArrayList<>();
            temp.addAll(coll);
            Collections.sort(temp, new Comparator<Implementation>() {
                @Override
                public int compare(Implementation lhs, Implementation rhs) {
                    return rhs.priority - lhs.priority;
                }
            });
            coll.clear();
            coll.addAll(temp);
        }
    }

    static class Implementation {
        public int priority;

        private int hashcode;
    }
}
