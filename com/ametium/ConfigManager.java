package com.ametium;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.fabricmc.loader.api.FabricLoader;

public class ConfigManager {
   public static final Path h;
   public static final Path K;
   private static final Path w;
   public static final Gson D;
   private static String q;
   private static int G;
   private static int W;
   private static final long a = ZkmKeys.a(-1250762565827323147L, -296376922533918095L, MethodHandles.lookup().lookupClass()).a(198359992074657L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d;
   private static final Object[] e = new Object[12];
   private static final String[] f = new String[12];

   public static void V() {
      G(D.toJson(p(ConfigSection.ALL)));
   }

   public static void K() {
      if (++G >= 600) {
         G = 0;
         String var3 = D.toJson(p(ConfigSection.ALL));
         if (!var3.equals(q)) {
            G(var3);
         }
      }
   }

   private static void G(String var0) {
      try {
         Files.createDirectories(w.getParent());
         Files.writeString(w, var0);
         q = var0;
      } catch (IOException var4) {
         Ametium.M.error("Could not save the config", var4);
      }
   }

   public static void p() {
      if (!Files.exists(w)) {
         V();
      } else {
         try {
            p((JsonObject)D.fromJson(Files.readString(w), JsonObject.class), ConfigSection.ALL);
            q = D.toJson(p(ConfigSection.ALL));
         } catch (Exception var4) {
            Ametium.M.error("Could not load the config", var4);
         }
      }
   }

   public static JsonObject p(ConfigSection var0) {
      JsonObject var4 = new JsonObject();
      JsonObject var5 = new JsonObject();
      byte var3 = 106;

      for (Module var7 : ModuleManager.P()) {
         JsonObject var8 = new JsonObject();
         if (var0.j && var7.w()) {
            var8.addProperty("enabled", var7.u());
         }

         JsonObject var9 = C(var7.d(), var0::n);
         if (!var9.isEmpty()) {
            var8.add("settings", var9);
         }

         if (!var8.isEmpty()) {
            var5.add(var7.u(), var8);
         }
      }

      if (!var5.isEmpty()) {
         var4.add("modules", var5);
      }

      if (var0.Y) {
         JsonObject var11 = new JsonObject();

         for (HudElement var13 : HudManager.x()) {
            JsonObject var14 = new JsonObject();
            if (var0.c) {
               var14.addProperty("enabled", var13.r());
               var14.addProperty("anchorX", var13.T());
               var14.addProperty("anchorY", var13.t());
               var14.addProperty("offsetX", var13.u());
               var14.addProperty("offsetY", var13.A());
            }

            JsonObject var10 = C(var13.r(), var0::i);
            if (!var10.isEmpty()) {
               var14.add("settings", var10);
            }

            if (!var14.isEmpty()) {
               var11.add(var13.M(), var14);
            }
         }

         if (!var11.isEmpty()) {
            var4.add("hud", var11);
         }
      }

      return var4;
   }

   public static void p(JsonObject var0, ConfigSection var1) {
      JsonObject var5 = r(var0, "modules");
      byte var4 = 106;
      if (var5 != null) {
         for (Module var7 : ModuleManager.P()) {
            JsonObject var8 = r(var5, var7.u());
            if (var8 != null) {
               v(var7, var8, var1);
            }
         }
      }

      JsonObject var10 = r(var0, "hud");
      if (var10 != null && var1.Y) {
         for (HudElement var12 : HudManager.x()) {
            JsonObject var9 = r(var10, var12.M());
            if (var9 != null) {
               if (var1.c) {
                  if (var9.has(q(-646605407, new int[]{1970536847, 1141292182, -2140210992, 282272227, 1217256562, -1544644750, -1325767983}))) {
                     var12.z(var9.get("enabled").getAsBoolean());
                  }

                  if (var9.has(q(-847711811, new int[]{-1531717085, -912822162, -1791877402, 1950349859, -1141400787, 1622940120, 991685399}))
                     && var9.has(q(-850185734, new int[]{-186640667, 1387347779, -553760518, -1952645280, -1763580617, 95310521, -1388567526}))
                     && var9.has(q(897720125, new int[]{1569337133, 1336862260, -166169467, -1411204519, -2039182331, -828719034, -850077291}))
                     && var9.has(q(-1646418084, new int[]{-755356601, 2075637499, 877671825, 979928804, -119634513, -2095082367, -1620357132}))) {
                     var12.t(var9.get("anchorX").getAsInt(), var9.get("anchorY").getAsInt(), var9.get("offsetX").getAsInt(), var9.get("offsetY").getAsInt());
                  }
               }

               H(var12.r(), r(var9, "settings"), var1::i);
            }
         }
      }
   }

   public static void v(Module var0, JsonObject var1, ConfigSection var2) {
      H(var0.d(), r(var1, "settings"), var2::n);
      if (var2.j && var0.w() && var1.has("enabled")) {
         var0.E(var1.get("enabled").getAsBoolean());
      }
   }

   public static JsonObject C(List var0, Predicate var1) {
      JsonObject var5 = new JsonObject();
      boolean var4 = false;

      for (Setting var7 : var0) {
         if (var1.test(var7)) {
            JsonElement var8 = var7.r();
            if (var8 != null) {
               var5.add(var7.f(), var8);
            }
         }
      }

      return var5;
   }

   private static void H(List var0, JsonObject var1, Predicate var2) {
      if (var1 != null) {
         for (Setting var7 : var0) {
            if (var2.test(var7)) {
               JsonElement var8 = var1.get(var7.f());
               if (var8 != null) {
                  try {
                     var7.b(var8);
                  } catch (RuntimeException var10) {
                     Ametium.M.warn("Ignoring invalid value for setting {}", var7.f());
                  }
               }
            }
         }
      }
   }

   private static JsonObject r(JsonObject var0, String var1) {
      JsonElement var5 = var0.get(var1);
      boolean var4 = false;
      return var5 != null && var5.isJsonObject() ? var5.getAsJsonObject() : null;
   }

   static {
      long var15 = a ^ 44083076326965L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var15 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var15 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var14 = var12.doFinal("\u0002\u008bÎ²\u001e\u0007_Õ".getBytes("ISO-8859-1"));
      String var23 = a(var14).intern();
      int var10001 = -1;
      String var11 = var23;
      d = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var15 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var15 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[371];
      int var3 = 0;
      String var4 = "\u009cO\rm¾&JÒ$ê¦ÔHé'\u009c4CqÿOo\f\u0018ä³\u0081Â¤\u009dè¬áÔ\u008fA;è\u0095Ûé!ç\u0010ï\u0001\u0014¸@y\u0005îüÛ\u0010òkÌ\u001fáû«\u00022\u0018¬R\u0095H\u009c$Q8Êß9\u009fP\u0019È{øÆ¦\u009bé[\u0099©í 8\\ö\u0096\u0083O\u0093ØÇ2!VZ»èþÝ/4Q\u009d\u0087Ú¡äçq)§e\u000båÕ\n\u009a\u0089ÓÕ·NºÊÁ\u001c\u008a|Ù\u0080rþ\u0013Í¹7_\u00077ï\u0001®;|\u0019ÿ\u0010Aóµ\u007f!\u0083Q5ÂqHÖ9ÙÉ+ÿ\"³4,Ì ¼/ÖO\u0086¨YW\u008búÏ¾\u001eêc\rÇö\u0089:ï\u008aìÝ\u008c\u0000ÿãì\u0014\u001b4Ü\u0010^F\"\f\u007f\u007f¬\u008f!\u001aVñ9ýZ\u0018L®\u0080)\u0087æóõ\u0019\u0094Ö È~}ro\u0089\u0092\u0002ü/Ùe¡\bÔ¼í4ÙÔWaBt2Km\u0097ÄÝä*ï¸\u009eÈÈ%¿\nmN\u000fýÓ\u000f+Ò¸æ¶ò×*¯\u009aq\\äÌ)ü@\"\"\u0097Ñû3Zoyvà¾\\\u0019¹TNý®}Ñ\u0002\u0003±\u0085?*°\u009c\u0080°]\u0019±A\u009c{ÁîÙ}õ\u0094i§¸QãÞ\u008dûä\u000eHÓõ6LUE¦ô\\1q\u0089$\u0084\u0080Ý\u0001\u009c¶þ«>\\|\"¥2xr;rï\u0085\u009d\u0093]åËÿr*t\tYAP«¨Kèv\u0084x-\u0087Ôµ\u0088FvD\u007fliA@/\nä\u0096\t«yÛ¦ÖÈôHc\u00adè\u009e!»f\u00900%d\u008c%\u0099;\u00adö+\u0013¦å<\u001f/=C<T\u008dp°¦A\u001bPc³g÷Ã,ì\u000f\u0006\u0012ø,¢\u0099ïÔ\u0000R\u00867zI\u0000\u0018½aUHaW@ÞìÝ\u009dq£\u0090\u001e\u0003\fÅ'¡¥\u0096ÆÚ³\u009d\u0011êØ\u0093\u0091YêüK\u0094\u0086\u0005Û±Æá5G\u0082\u0016Vûç\u009bí\u008d¤t\u001eõ4\u0010â\u0088#/;D\u0094bË®\u00150\u0090ë(Å\u0007M<¦o~*\u0086¾*Ñ×qÉ\u0085Á_Ä²\u000f%ä¥2\u0085§ïÞ\u009b\u001föû\u0081\u001bÙ0\u0014@°Ç*¶Àæ\u0090Û~OàÏ\u0091åIcÕ\u0081÷-\u0011'à¢°òó(G\u008bë.üâæ·\u0095¼±\u000f±x\u001f«ç/±ø¬/Ý%\"\u0000ÇJì÷äaç±î\u001eRÝ\u009aÿwñøQzÄ]L\u0091ÅcË5\u00ad\u0095¸j7A>|zàN;T\u009dy!qïT.¸\u000b\u0087\u0094ùp7ß¹\u0003¿|ôóp×«Ì\u00adÎ\u001cßi\r´ÝÅÁ¯u¶^è\u0098ßç\u008cÏÿ7\u0001Á^\u0087`hP\u001aã«ñ\u001a÷\u0083Ù\u0003\u0083\u008c¤<¢\u0099\u0017\u0083'\b9_¬ü\u009c¶\u009cT h1õ\u0093ñ½]\u00ad¶/QW;\u0080~@O\u0089Þ\u008b2û\u008cì|Ò\u0010Q\u0082B)\u0013x£É\u0082·H[aþ\u0082\u008e\u0084\u009aç'Ï\u0090Ø|>ç?Eb\u008f&k\u0089\u001fØÆ¿93VfâºÀ®m\u0085\"\\Y\u00199s\u0094èþhÍ\u0017\u0082\u0003\u0014Ûöô:ABÂð\u008cÅC#\u0094ke,_\u00ad;ño¤\u001c5\u0084´\r\u0096\u0081|è½²Ùª\u0085 ç·\u008d\u0091Cõµ:ÕkÍTÎlÖoË³\u009dê<\u007fÐNm4\u0099\u0019<\u009a\u001b0$\u0096Õºä\u0097¤\u0017*÷Ú¬É+²\u000b3\u0018\u009d(\u0099BØ5\u0089ÐspØO °¶oOóæW\u008b»}\u001aïGAh\u0006®uÉg¢¯þMàÿËm\u0095!®Y\u008a\u0094P.rU¿\u009b9À w\u0095Ü2*e\u001aí\u0089rj} Û¹å©Þ\u001b\"Ï\u000f¶Ã¯\u008d=\u0092/¶/)ïS\u009ex\f6\u0098\u0090}\u0012à¡?Ãq¿+Þ©\u0016\u0011¯\u0002Dã\u0093¼YNåsZ¼r\u0096ð\u008eG\u009ee\u001d\u0092Ú¾d¦uKã\u001f>Ùý¢\\\u0082\u007fÆÄxñìÈK\u0088m\u007f(\u0090ä.P=\u0006ÇW\u009b4Ä£\\âA\u0095ç¤~ûß\u0082egï\u001bed{å½\u00184¿_\u000f\u008b{\t\u0017à]\u007f\u0010°_´jà,ÎpÜË.FSæVukqó\u009bÞ\u0083/`\u0093½xR´\"o\u008a\u001f\u0083ìðF\u0093ïË\n±\u0098Ê[ÑùÁ+C×n¡I{Ù\u0094\u0087\u0018ýI\u0080}L²¡r8¶>\u0019?ÎË»\u00186¯\u0085J·èkÙn\"Ý:ë\u001bbÐ)Û).\u0007Â\u001fÿ»Ô\u0094hfôü\u0092\u0010·é:\u0011R\b.ºô\u008cè!\u0097Ê÷\u009a²\u009fÜ{ªö°\u0004è\u009a«X«Î³\bàMÛÙ.}FÝ Ê©rgk\u0091\u0085`\u0015\u00ad²]m\u0015\u001dò\u0014b\u0005\u008a·\u001e×ßVZ\u0096d+\u0016¯\u001a«Õ\u0083`ÈóÃ¹\u007f\u001bg\u0080\u008füìéW¶?\u0087þ\u0091Û\u0090\u0005£\u0019\u0097Ò]°\u008dÜ\u001d)Evû\u009aþ¤ú\u009aø»3Ýte\u001d\u0012+K0\u0012Bo)\u008a\u0003\u008c\u0018+Î±\u00adHÈÛÈÚ=áÿp\u0004z\u001b $]\u0097±å\u008as/\u0088Ê\u0092½~\b²\u0017ÀÐ.¦\u0082\u0083\u001bl\u00032`-5<ô¬þ¨\u000eD\u00978Ì\u009eu\u0082=\u0014|®ù\bBæt²\n¦\u0096Î9/\u0002Ñ\u009cx8\u0081\u0011\u0011ß¾¸J«ÿÀÆ\u0087¾ð]%\u007füêyS¢µNkþ\u009d\bpÒþ®Å¿.½PéQ\u001a«ûº²\u0094\u008a|¦Eþ<ç-.}\u009a²\u0012²>ç5\u0099Þ\u008eJÃ\u001e\u0016`5BÛ&¶¿@Ï\u0097¹\u009cJ\f\u009d~1Õ:.\u000fÎ \u0083ÕI\u008eâ¶E\u008d\u0095Û\u0087þ\u0012¼cH¬^£$ý\u009a¿Ó£\tì¢Zû\u009a`\u0017-º\u0099Ñêi$j.\u0007ÕÄÀ2Ë\u0086¬g©\u00906\rÙUï©\u0006>\u0007\u0019*öÇmdë¿òÒ*¼·¡P_À\u0010õ´\u008bùÞe\u0085\u001a\u009d\u0015Ó6©\u0013ÿ\u00ad'È¾\u007f^¼\u0003©\u000bT\u0082\u007füyãT\u008dYpäÎ\u0087\u0012\u001c\\\u0014YÅLL\u0083p?K\u001f[)ì¹<·ók$Q>&H¥ê*Q8ý·©\u009efyLª\u0014\u009do\rJÐû21ÈÖøñ`W\u0089Ê6\u008dí_\u009fsS\u009fwDÌÂ*§º\u000e\u0019ÜK4SÜ\\ðÓ)\u0014yÃÀun\\\u008büfyBÏ\u0002+\u0085r@Ív]\u0001\bÿ\u0096w\u0018a)OIpÏ\u007f\u0003u²Üx¼é\u0084\u008c\u00ad±{\u0012$Þ\u0006\u0019Ca²ÿ²j¬Îä\u000be\u008d]7¯T\u001f@ªJ,¦\u000e\u0014E¡\u001b\u0082s^lo£seÄ\u008a3ð\u0013wñ\u0001Ôí\u0017Væ\u0001\u0005ør0§é\u00912&\u0089±z=»|\tT³6[ð3@Ç¨jD\u000e`\u00987*j®\u008c\u0010ò\u0005O¬\u009cld\u0084`èK,l|«[\u001f\u0088(Í\u009a¢Õ\u0094\u001d\u000fúÞð\u0093\tÝüÍ¦\u0003åØ\u0004o¥\u008f·ÙcL\u008d\\Kr\u0085¾\u008c¤§.$p¥\u0015+.¿þÜ6dhõBgÆëÜ©t~Jü\u008azú½}K4m<e\f-O\u001bZ¶\u0004í\u009b×\u001ciB\u009c\u0097óïFêÉMÍTßB|åç»'Ú#\u009a\u001bAúxÞ\u009cÂ\u009flÉ\buxKÖ\u008f-ýoô\töµÉ\u0085Y*õ}?¶`þÒzÔ·W4Æ Ú\u008f\u001agÆ{éä\u0018\u0089\u0095P¾÷\u0097S·Ê¬NSÐ0NÞ]7\u0096Z\u009eã\u009cËÈzÂâ\nm¡.FH\u0092%UnfÄÔ,>/±Ë â|\u008bSåÐîB»Ïêð°R9\u0003°ú\u0092Z4òÙG\u0013Q \u000e¬6Y\u0090S!#G\u0002²Ôü<\u007f\u0092ÛyÁJ£#*\u0019ZD°£\u008a\u0087I\u0096Ö\u0086i\u000eã\u008añ\b¨\u0097VD+\u0004HtõI2\u0013BS\u009br¨§64Æ\u0098<ij§%\u0012º\u008e¶q£rÀ\u0090yZ\u0082\u0086´À\u00196DÞQZ»úû6[Ye\u0004\u0092f\f}v%9\u001cÜ\u0083\u008ac#B\u008b+6Î\u009cÕ\u000e/Ðé\u0096áéFÿ¨`_F\u0013=\u0017c\u009f\u0010\bÊ¬tñp\u0096#e\u00826õ\u0010ä \u008b\u00923%æj:Ê3è\u0084IH|5§ÿV\u008aÖé%jU-6\u0083ÉðoL\tÔå\u0084Ê7Æ@JDÃ%Ò4hæ\u009eâb·\u000f\u0001E\u008ape=Ì@x\u009b\u000b\u0086\u0083\u0011<\u0081^)©v\u0017wvÌî£4d'~\u001d\u0007{2!;\u009e=ù%í\u001aÀ\u0092q\u008fa\u0015:\"®7õÃZìÙ§j*ù\u0016Hg7\u0087Ñsg´pw\u000b«\u0019gïl-;gêñ\u0082Ou\f²;ê²¯múèDu\u0094V\u0089Ø\"2;vç\u0001\u0003\u0081\u001c\u0003Ö×Â²×`<Ë]\u0016\u0019O\u0085vN\u0098¤\u0010¨4Ùx\u0093:aC'[,\u0097$ÔÄ\u0084uR²\u0080\tË÷Ã\u0094\u0018l\u0000õF\u009f\tP8áÔ\u008c%³i§ö\u0088!û\\_!Üf\u0010wº¦\u008dr\u0015ÁÃîá©Ñ¥É\u0006Ó\u0085ºÈÅ´A_\fI\u00ad\rÌ±Èó\u008e.\u0015)ñ¼ÑOöï°í_\\\u0010ð¶g³k\f\u008e\u008duðN\u0004Ý}Y×ÃE\u009c\u0018\u0005\u0080ö\u001dý\u0091$é¾·\u009að\u0004 \u0093\u0097°lLºiÌZ&\u008f\u0099\\ºNÁþ§\u0016ÿà\u008eÕ\u0086ån\u0085\u0094^Æ\u009f,Zý/ZØÞ´\u0087¹\u0088\u009eüD2Å\u001f\u0091»bìýñ\u000b\u008c\u0099\u0083Ý\u008cÄ\f\u0015Î·ÚäÈ}=¨\u0000ì[\u00166\u0010¾á\u0095¶\u008b·n#¹\u0092;Í\rø\u0098N\u0080A'ûË% ÄL\u0089qX´\u0085\u0081³\u0005KÔÝX\u0082ùÊR\u009d%®ØËþð\u0080BJÄÃN\u0002|eU\u0004¼ô¥\u0095j\u0018Sj³?FGí¾©cºô¸{Ë|\u000b\u0001Ti\u0007\u0093\u0095ªûuýo'òîBú09Þ1«\\\"Bº¢~u\u009eeLt÷\f\u008a\u000b-.¢Ù±ÙúÅ\u0015Ì\f\u0090>\u0007u_\u0080},JD\u008e×\u0011\u001bÒ«Æ±'J×\u0085mÝ¡á\u000eF³¡ûzÆ£æÂ(ÓWØ\u001aB¦õ\u000bÖ\u0090aT5N\u000e\u0090B\u0003ª5~\u0016/-ð·%érÛ¡ØYÒ\u00193\u0092)\u009f%¥\u0001\u008eGÎ\u0080m{æJÎx\u0098´©¿\u0099ôk¾Æ\u0091P½@®°¹eO1=ºÕ÷*\u0013\u0015(þ?|¦»¢¶· P";
      int var5 = "\u009cO\rm¾&JÒ$ê¦ÔHé'\u009c4CqÿOo\f\u0018ä³\u0081Â¤\u009dè¬áÔ\u008fA;è\u0095Ûé!ç\u0010ï\u0001\u0014¸@y\u0005îüÛ\u0010òkÌ\u001fáû«\u00022\u0018¬R\u0095H\u009c$Q8Êß9\u009fP\u0019È{øÆ¦\u009bé[\u0099©í 8\\ö\u0096\u0083O\u0093ØÇ2!VZ»èþÝ/4Q\u009d\u0087Ú¡äçq)§e\u000båÕ\n\u009a\u0089ÓÕ·NºÊÁ\u001c\u008a|Ù\u0080rþ\u0013Í¹7_\u00077ï\u0001®;|\u0019ÿ\u0010Aóµ\u007f!\u0083Q5ÂqHÖ9ÙÉ+ÿ\"³4,Ì ¼/ÖO\u0086¨YW\u008búÏ¾\u001eêc\rÇö\u0089:ï\u008aìÝ\u008c\u0000ÿãì\u0014\u001b4Ü\u0010^F\"\f\u007f\u007f¬\u008f!\u001aVñ9ýZ\u0018L®\u0080)\u0087æóõ\u0019\u0094Ö È~}ro\u0089\u0092\u0002ü/Ùe¡\bÔ¼í4ÙÔWaBt2Km\u0097ÄÝä*ï¸\u009eÈÈ%¿\nmN\u000fýÓ\u000f+Ò¸æ¶ò×*¯\u009aq\\äÌ)ü@\"\"\u0097Ñû3Zoyvà¾\\\u0019¹TNý®}Ñ\u0002\u0003±\u0085?*°\u009c\u0080°]\u0019±A\u009c{ÁîÙ}õ\u0094i§¸QãÞ\u008dûä\u000eHÓõ6LUE¦ô\\1q\u0089$\u0084\u0080Ý\u0001\u009c¶þ«>\\|\"¥2xr;rï\u0085\u009d\u0093]åËÿr*t\tYAP«¨Kèv\u0084x-\u0087Ôµ\u0088FvD\u007fliA@/\nä\u0096\t«yÛ¦ÖÈôHc\u00adè\u009e!»f\u00900%d\u008c%\u0099;\u00adö+\u0013¦å<\u001f/=C<T\u008dp°¦A\u001bPc³g÷Ã,ì\u000f\u0006\u0012ø,¢\u0099ïÔ\u0000R\u00867zI\u0000\u0018½aUHaW@ÞìÝ\u009dq£\u0090\u001e\u0003\fÅ'¡¥\u0096ÆÚ³\u009d\u0011êØ\u0093\u0091YêüK\u0094\u0086\u0005Û±Æá5G\u0082\u0016Vûç\u009bí\u008d¤t\u001eõ4\u0010â\u0088#/;D\u0094bË®\u00150\u0090ë(Å\u0007M<¦o~*\u0086¾*Ñ×qÉ\u0085Á_Ä²\u000f%ä¥2\u0085§ïÞ\u009b\u001föû\u0081\u001bÙ0\u0014@°Ç*¶Àæ\u0090Û~OàÏ\u0091åIcÕ\u0081÷-\u0011'à¢°òó(G\u008bë.üâæ·\u0095¼±\u000f±x\u001f«ç/±ø¬/Ý%\"\u0000ÇJì÷äaç±î\u001eRÝ\u009aÿwñøQzÄ]L\u0091ÅcË5\u00ad\u0095¸j7A>|zàN;T\u009dy!qïT.¸\u000b\u0087\u0094ùp7ß¹\u0003¿|ôóp×«Ì\u00adÎ\u001cßi\r´ÝÅÁ¯u¶^è\u0098ßç\u008cÏÿ7\u0001Á^\u0087`hP\u001aã«ñ\u001a÷\u0083Ù\u0003\u0083\u008c¤<¢\u0099\u0017\u0083'\b9_¬ü\u009c¶\u009cT h1õ\u0093ñ½]\u00ad¶/QW;\u0080~@O\u0089Þ\u008b2û\u008cì|Ò\u0010Q\u0082B)\u0013x£É\u0082·H[aþ\u0082\u008e\u0084\u009aç'Ï\u0090Ø|>ç?Eb\u008f&k\u0089\u001fØÆ¿93VfâºÀ®m\u0085\"\\Y\u00199s\u0094èþhÍ\u0017\u0082\u0003\u0014Ûöô:ABÂð\u008cÅC#\u0094ke,_\u00ad;ño¤\u001c5\u0084´\r\u0096\u0081|è½²Ùª\u0085 ç·\u008d\u0091Cõµ:ÕkÍTÎlÖoË³\u009dê<\u007fÐNm4\u0099\u0019<\u009a\u001b0$\u0096Õºä\u0097¤\u0017*÷Ú¬É+²\u000b3\u0018\u009d(\u0099BØ5\u0089ÐspØO °¶oOóæW\u008b»}\u001aïGAh\u0006®uÉg¢¯þMàÿËm\u0095!®Y\u008a\u0094P.rU¿\u009b9À w\u0095Ü2*e\u001aí\u0089rj} Û¹å©Þ\u001b\"Ï\u000f¶Ã¯\u008d=\u0092/¶/)ïS\u009ex\f6\u0098\u0090}\u0012à¡?Ãq¿+Þ©\u0016\u0011¯\u0002Dã\u0093¼YNåsZ¼r\u0096ð\u008eG\u009ee\u001d\u0092Ú¾d¦uKã\u001f>Ùý¢\\\u0082\u007fÆÄxñìÈK\u0088m\u007f(\u0090ä.P=\u0006ÇW\u009b4Ä£\\âA\u0095ç¤~ûß\u0082egï\u001bed{å½\u00184¿_\u000f\u008b{\t\u0017à]\u007f\u0010°_´jà,ÎpÜË.FSæVukqó\u009bÞ\u0083/`\u0093½xR´\"o\u008a\u001f\u0083ìðF\u0093ïË\n±\u0098Ê[ÑùÁ+C×n¡I{Ù\u0094\u0087\u0018ýI\u0080}L²¡r8¶>\u0019?ÎË»\u00186¯\u0085J·èkÙn\"Ý:ë\u001bbÐ)Û).\u0007Â\u001fÿ»Ô\u0094hfôü\u0092\u0010·é:\u0011R\b.ºô\u008cè!\u0097Ê÷\u009a²\u009fÜ{ªö°\u0004è\u009a«X«Î³\bàMÛÙ.}FÝ Ê©rgk\u0091\u0085`\u0015\u00ad²]m\u0015\u001dò\u0014b\u0005\u008a·\u001e×ßVZ\u0096d+\u0016¯\u001a«Õ\u0083`ÈóÃ¹\u007f\u001bg\u0080\u008füìéW¶?\u0087þ\u0091Û\u0090\u0005£\u0019\u0097Ò]°\u008dÜ\u001d)Evû\u009aþ¤ú\u009aø»3Ýte\u001d\u0012+K0\u0012Bo)\u008a\u0003\u008c\u0018+Î±\u00adHÈÛÈÚ=áÿp\u0004z\u001b $]\u0097±å\u008as/\u0088Ê\u0092½~\b²\u0017ÀÐ.¦\u0082\u0083\u001bl\u00032`-5<ô¬þ¨\u000eD\u00978Ì\u009eu\u0082=\u0014|®ù\bBæt²\n¦\u0096Î9/\u0002Ñ\u009cx8\u0081\u0011\u0011ß¾¸J«ÿÀÆ\u0087¾ð]%\u007füêyS¢µNkþ\u009d\bpÒþ®Å¿.½PéQ\u001a«ûº²\u0094\u008a|¦Eþ<ç-.}\u009a²\u0012²>ç5\u0099Þ\u008eJÃ\u001e\u0016`5BÛ&¶¿@Ï\u0097¹\u009cJ\f\u009d~1Õ:.\u000fÎ \u0083ÕI\u008eâ¶E\u008d\u0095Û\u0087þ\u0012¼cH¬^£$ý\u009a¿Ó£\tì¢Zû\u009a`\u0017-º\u0099Ñêi$j.\u0007ÕÄÀ2Ë\u0086¬g©\u00906\rÙUï©\u0006>\u0007\u0019*öÇmdë¿òÒ*¼·¡P_À\u0010õ´\u008bùÞe\u0085\u001a\u009d\u0015Ó6©\u0013ÿ\u00ad'È¾\u007f^¼\u0003©\u000bT\u0082\u007füyãT\u008dYpäÎ\u0087\u0012\u001c\\\u0014YÅLL\u0083p?K\u001f[)ì¹<·ók$Q>&H¥ê*Q8ý·©\u009efyLª\u0014\u009do\rJÐû21ÈÖøñ`W\u0089Ê6\u008dí_\u009fsS\u009fwDÌÂ*§º\u000e\u0019ÜK4SÜ\\ðÓ)\u0014yÃÀun\\\u008büfyBÏ\u0002+\u0085r@Ív]\u0001\bÿ\u0096w\u0018a)OIpÏ\u007f\u0003u²Üx¼é\u0084\u008c\u00ad±{\u0012$Þ\u0006\u0019Ca²ÿ²j¬Îä\u000be\u008d]7¯T\u001f@ªJ,¦\u000e\u0014E¡\u001b\u0082s^lo£seÄ\u008a3ð\u0013wñ\u0001Ôí\u0017Væ\u0001\u0005ør0§é\u00912&\u0089±z=»|\tT³6[ð3@Ç¨jD\u000e`\u00987*j®\u008c\u0010ò\u0005O¬\u009cld\u0084`èK,l|«[\u001f\u0088(Í\u009a¢Õ\u0094\u001d\u000fúÞð\u0093\tÝüÍ¦\u0003åØ\u0004o¥\u008f·ÙcL\u008d\\Kr\u0085¾\u008c¤§.$p¥\u0015+.¿þÜ6dhõBgÆëÜ©t~Jü\u008azú½}K4m<e\f-O\u001bZ¶\u0004í\u009b×\u001ciB\u009c\u0097óïFêÉMÍTßB|åç»'Ú#\u009a\u001bAúxÞ\u009cÂ\u009flÉ\buxKÖ\u008f-ýoô\töµÉ\u0085Y*õ}?¶`þÒzÔ·W4Æ Ú\u008f\u001agÆ{éä\u0018\u0089\u0095P¾÷\u0097S·Ê¬NSÐ0NÞ]7\u0096Z\u009eã\u009cËÈzÂâ\nm¡.FH\u0092%UnfÄÔ,>/±Ë â|\u008bSåÐîB»Ïêð°R9\u0003°ú\u0092Z4òÙG\u0013Q \u000e¬6Y\u0090S!#G\u0002²Ôü<\u007f\u0092ÛyÁJ£#*\u0019ZD°£\u008a\u0087I\u0096Ö\u0086i\u000eã\u008añ\b¨\u0097VD+\u0004HtõI2\u0013BS\u009br¨§64Æ\u0098<ij§%\u0012º\u008e¶q£rÀ\u0090yZ\u0082\u0086´À\u00196DÞQZ»úû6[Ye\u0004\u0092f\f}v%9\u001cÜ\u0083\u008ac#B\u008b+6Î\u009cÕ\u000e/Ðé\u0096áéFÿ¨`_F\u0013=\u0017c\u009f\u0010\bÊ¬tñp\u0096#e\u00826õ\u0010ä \u008b\u00923%æj:Ê3è\u0084IH|5§ÿV\u008aÖé%jU-6\u0083ÉðoL\tÔå\u0084Ê7Æ@JDÃ%Ò4hæ\u009eâb·\u000f\u0001E\u008ape=Ì@x\u009b\u000b\u0086\u0083\u0011<\u0081^)©v\u0017wvÌî£4d'~\u001d\u0007{2!;\u009e=ù%í\u001aÀ\u0092q\u008fa\u0015:\"®7õÃZìÙ§j*ù\u0016Hg7\u0087Ñsg´pw\u000b«\u0019gïl-;gêñ\u0082Ou\f²;ê²¯múèDu\u0094V\u0089Ø\"2;vç\u0001\u0003\u0081\u001c\u0003Ö×Â²×`<Ë]\u0016\u0019O\u0085vN\u0098¤\u0010¨4Ùx\u0093:aC'[,\u0097$ÔÄ\u0084uR²\u0080\tË÷Ã\u0094\u0018l\u0000õF\u009f\tP8áÔ\u008c%³i§ö\u0088!û\\_!Üf\u0010wº¦\u008dr\u0015ÁÃîá©Ñ¥É\u0006Ó\u0085ºÈÅ´A_\fI\u00ad\rÌ±Èó\u008e.\u0015)ñ¼ÑOöï°í_\\\u0010ð¶g³k\f\u008e\u008duðN\u0004Ý}Y×ÃE\u009c\u0018\u0005\u0080ö\u001dý\u0091$é¾·\u009að\u0004 \u0093\u0097°lLºiÌZ&\u008f\u0099\\ºNÁþ§\u0016ÿà\u008eÕ\u0086ån\u0085\u0094^Æ\u009f,Zý/ZØÞ´\u0087¹\u0088\u009eüD2Å\u001f\u0091»bìýñ\u000b\u008c\u0099\u0083Ý\u008cÄ\f\u0015Î·ÚäÈ}=¨\u0000ì[\u00166\u0010¾á\u0095¶\u008b·n#¹\u0092;Í\rø\u0098N\u0080A'ûË% ÄL\u0089qX´\u0085\u0081³\u0005KÔÝX\u0082ùÊR\u009d%®ØËþð\u0080BJÄÃN\u0002|eU\u0004¼ô¥\u0095j\u0018Sj³?FGí¾©cºô¸{Ë|\u000b\u0001Ti\u0007\u0093\u0095ªûuýo'òîBú09Þ1«\\\"Bº¢~u\u009eeLt÷\f\u008a\u000b-.¢Ù±ÙúÅ\u0015Ì\f\u0090>\u0007u_\u0080},JD\u008e×\u0011\u001bÒ«Æ±'J×\u0085mÝ¡á\u000eF³¡ûzÆ£æÂ(ÓWØ\u001aB¦õ\u000bÖ\u0090aT5N\u000e\u0090B\u0003ª5~\u0016/-ð·%érÛ¡ØYÒ\u00193\u0092)\u009f%¥\u0001\u008eGÎ\u0080m{æJÎx\u0098´©¿\u0099ôk¾Æ\u0091P½@®°¹eO1=ºÕ÷*\u0013\u0015(þ?|¦»¢¶· P"
         .length();
      byte var2 = 0;

      label30:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var19 = var6;
         var10001 = var3++;
         long var25 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var28 = -1;

         while (true) {
            long var8 = var25;
            byte[] var10 = var0.doFinal(
               new byte[]{
                  (byte)(var8 >>> 56),
                  (byte)(var8 >>> 48),
                  (byte)(var8 >>> 40),
                  (byte)(var8 >>> 32),
                  (byte)(var8 >>> 24),
                  (byte)(var8 >>> 16),
                  (byte)(var8 >>> 8),
                  (byte)var8
               }
            );
            long var30 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var28) {
               case 0:
                  var19[var10001] = var30;
                  if (var2 >= var5) {
                     b = var6;
                     c = new Integer[371];
                     h = FabricLoader.getInstance().getGameDir().resolve(var11);
                     K = h.resolve("configs");
                     w = K.resolve("default.json");
                     D = new GsonBuilder().setPrettyPrinting().create();
                     q = "";
                     return;
                  }
                  break;
               default:
                  var19[var10001] = var30;
                  if (var2 < var5) {
                     continue label30;
                  }

                  var4 = "þóå\u0084\u000bÉ½\u00144ºO\u0089\u0093¹\u0081~";
                  var5 = "þóå\u0084\u000bÉ½\u00144ºO\u0089\u0093¹\u0081~".length();
                  var2 = 0;
            }

            byte var22 = var2;
            var2 += 8;
            var7 = var4.substring(var22, var2).getBytes("ISO-8859-1");
            var19 = var6;
            var10001 = var3++;
            var25 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var28 = 0;
         }
      }
   }

   private static String q(int var0, int[] var1) {
      char[] var4 = new char[var1.length];
      int var6 = var0;

      for (int var5 = 0; var5 < var1.length; var5++) {
         int var7 = var1[var5];
         int var8 = var0 ^ var5 * -1640531527 ^ var6 * -2048144789;
         var4[var5] = (char)(var7 ^ var8);
         var6 = var7 ^ var5 + 668265263;
      }

      return new String(var4);
   }

   public static void D(int var0) {
      W = var0;
   }

   public static int L() {
      return W;
   }

   public static int o() {
      int var0 = L();
      return 106;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static void a() {
      e[0] = "wuP9=\u000fqnTb1LM@";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = "\u0002\u0002\u0013\t|;\t\r\u0002F\u0017/\u000b\u0006\u0015\u001c;8\u0006";
      e[3] = " S3/#:&H7t/y\u0002Q;u+\".";
      e[4] = "\u0002UqQ6\b\u000b\u0013|Q\t\u000b\n@s\r";
      e[5] = void.class;
      f[5] = "java/lang/Void";
      e[6] = "S{p,(zXtacItS\u007fe9";
      e[7] = "a}+~nAafzAP -$)(,X`dvA";
      e[8] = "[\u0012.\u000f\f,[\t\u007f0\u0011M\u0017K,YN5Z\u000bs0";
      e[9] = "R)!A\u0014\u0007\u000fsd\nu3hs#GE\u0010\u0001ss\u0001\u0016";
      e[10] = "\u001a\u0000>+.|\u001a\u001bo\u0014\u0018\u001dVY<}le\u001b\u0019c\u0014ooI\u001d'mn$\u001bR^";
      e[11] = "/|.PO>/g\u007fo\\_&m3\u001e\\a\u007fp \u00115fmb?\u0006\u000b?pq0o";
   }
}
