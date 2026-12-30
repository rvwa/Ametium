package com.ametium;

public class ServerHud extends TextHudElement {
   public ServerHud() {
      super("Server", 0, 0, 0, D(5), false);
   }

   @Override
   protected String O() {
      return "Server";
   }

   @Override
   protected String Z(boolean var1) {
      return GameInfo.F();
   }
}
