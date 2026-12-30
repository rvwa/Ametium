package com.ametium;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class BooleanSetting extends Setting {
   private static final Object[] d;
   private static final String[] e;

   public BooleanSetting(String var1, boolean var2) {
      super(var1, var2);
   }

   public boolean v() {
      return (Boolean)this.Q;
   }

   public void y() {
      this.w(!(Boolean)this.Q);
   }

   @Override
   public JsonElement r() {
      return new JsonPrimitive((Boolean)this.Q);
   }

   @Override
   public void b(JsonElement var1) {
      this.w(var1.getAsBoolean());
   }

   static {
      a();
   }

   private static void a() {
      d[0] = "\u001c5\r[bQ\u001a.\t\u0000n\u0012\b;";
      d[1] = "\u001fPw-P\u0004\u0014_fb3\t\u0001Ri\t\u0006\u000b\u0010Au%\u0011\u0006";
      d[2] = "[d\bxM6]\u007f\f#AuOB";
      d[3] = "\u0005z:F\"E?[<]&\u001e3\u00184^t";
      d[4] = "]n\u0014\u0012;[Va\u0005]FCEf\f\u0014";
      d[5] = void.class;
      e[5] = "java/lang/Void";
      d[6] = "5~`\bHQ>qqG)_5zu\u001d";
      d[7] = "R\u0014t5'Y^UvZ<bY\u0015h#2\u0006\u000eUd\"_";
      d[8] = "Cj_\u0010B*O+]\u007fS\u0011\u0003kI\u000eAxNl@\u007fKl\u0019gY\u0016\u0006k\u0010\u0016";
      d[9] = "\u000ex8't-H%5n\fe4x71~i\u000e%8:1\u0014";
      d[10] = "QL:j1O]\r8\u0005\ntZM&|$\u0010\r\r*}IO\u001cZ(oq\u0011\u0005R$\u0005";
   }
}
