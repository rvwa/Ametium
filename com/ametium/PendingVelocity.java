package com.ametium;

import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

public class PendingVelocity {
   public static final Map t = Collections.synchronizedMap(new WeakHashMap());

   private PendingVelocity() {
   }
}
