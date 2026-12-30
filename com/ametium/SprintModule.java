package com.ametium;

public class SprintModule extends Module {
   public SprintModule() {
      super("Sprint", Category.MOVEMENT);
   }

   @Override
   public void e() {
      K.options.keySprint.setDown(true);
   }

   @Override
   protected void o() {
      K.options.keySprint.setDown(false);
   }
}
