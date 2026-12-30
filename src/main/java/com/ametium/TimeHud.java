package com.ametium;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class TimeHud extends TextHudElement {
   private static final DateTimeFormatter W = DateTimeFormatter.ofPattern("HH:mm");
   private static final DateTimeFormatter K = DateTimeFormatter.ofPattern("HH:mm:ss");
   private static final DateTimeFormatter H = DateTimeFormatter.ofPattern("h:mm a", Locale.ENGLISH);
   private static final DateTimeFormatter u = DateTimeFormatter.ofPattern("h:mm:ss a", Locale.ENGLISH);
   private final BooleanSetting m = (BooleanSetting)this.k(new BooleanSetting("Seconds", false));
   private final BooleanSetting F = (BooleanSetting)this.k(new BooleanSetting("24 Hour", true));

   public TimeHud() {
      super("Time", 0, 0, 0, D(4), true);
   }

   @Override
   protected String O() {
      return "Time";
   }

   @Override
   protected String Z(boolean var1) {
      DateTimeFormatter var5 = this.F.v() ? (this.m.v() ? K : W) : (this.m.v() ? u : H);
      return LocalTime.now().format(var5);
   }
}
