
package com.studentportal;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class UserStore {

    public static Map<String, Student> students =
            new ConcurrentHashMap<>();

}
