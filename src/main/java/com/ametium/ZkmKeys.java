package com.ametium;

import java.util.ArrayList;
import java.util.Vector;

public class ZkmKeys implements ZkmKeyFunction {
   private long a;
   private int[] b;
   private ZkmKeyFunction c;
   private long d;
   private long[] j;
   private static long[] k = new long[64];
   static int[] e;
   private static ArrayList f;
   private static Vector m;
   private static int i;
   private static Object o;
   private static int h = 52;
   private static int l = 128;
   private static int n = 17;

   public static Object g() {
      return o;
   }

   public static ZkmKeyFunction a(long var0, long var2, Object var4) {
      ZkmKeyImpl.a(var0 > 0L);
      ZkmKeyFunction var5 = d(var0);
      ZkmKeyFunction var6 = d(var2);
      ZkmKeyFunction var7 = ZkmKeyImpl.a(var5, var6);
      if (var4 != null) {
         m.add(var4);
      }

      return var7;
   }

   static ZkmKeyFunction c(long var0) {
      int var2 = (int)a(var0, h, 63, e, k);
      if (var2 < i) {
         return (ZkmKeyFunction)f.get(var2);
      } else {
         if (f.size() % l == 0) {
            e = (int[])e.clone();
         }

         ZkmKeys var3 = new ZkmKeys(var0);
         f.add(var3);
         return var3;
      }
   }

   private static ZkmKeyFunction d(long var0) {
      return new ZkmKeys(var0);
   }

   static void a(ZkmKeyImpl var0) {
      i = f.size();
      c();
      var0.d();
   }

   static void b(ZkmKeyImpl var0) {
      c();
      int[] var10000 = e = new int[64];
      var10000[0] = -33;
      var10000[1] = -12;
      var10000[2] = -14;
      var10000[3] = -33;
      var10000[4] = -44;
      var10000[5] = -3;
      var10000[6] = -44;
      var10000[7] = -10;
      var10000[8] = 3;
      var10000[9] = -3;
      var10000[10] = -45;
      var10000[11] = -9;
      var10000[12] = 3;
      var10000[13] = 12;
      var10000[14] = -44;
      var10000[15] = -22;
      var10000[16] = 14;
      var10000[17] = 10;
      var10000[18] = -42;
      var10000[19] = -22;
      var10000[20] = 9;
      var10000[21] = -25;
      var10000[22] = -25;
      var10000[23] = -38;
      var10000[24] = -21;
      var10000[25] = -3;
      var10000[26] = -16;
      var10000[27] = -29;
      var10000[28] = 3;
      var10000[29] = -34;
      var10000[30] = -13;
      var10000[31] = -4;
      var10000[32] = -25;
      var10000[33] = 33;
      var10000[34] = -10;
      var10000[35] = 4;
      var10000[36] = 33;
      var10000[37] = 22;
      var10000[38] = -13;
      var10000[39] = -15;
      var10000[40] = -19;
      var10000[41] = 22;
      var10000[42] = 16;
      var10000[43] = 13;
      var10000[44] = 10;
      var10000[45] = 21;
      var10000[46] = 25;
      var10000[47] = 25;
      var10000[48] = 44;
      var10000[49] = -4;
      var10000[50] = 44;
      var10000[51] = 13;
      var10000[52] = -10;
      var10000[53] = 4;
      var10000[54] = 15;
      var10000[55] = 45;
      var10000[56] = 29;
      var10000[57] = 25;
      var10000[58] = 44;
      var10000[59] = 19;
      var10000[60] = 42;
      var10000[61] = 38;
      var10000[62] = 10;
      var10000[63] = 34;
      var0.c();
   }

   private ZkmKeys(long var1) {
      this.a = var1;
      this.b = e;
      this.j = k;
   }

   @Override
   public long a(long var1) {
      long var3 = this.a(8, 55);
      long var5 = this.a ^ var1 ^ this.d;
      this.a = var5;
      if (this.c != null) {
         this.c.a(var1);
      }

      return var3;
   }

   @Override
   public void b(long var1) {
      this.d = var1;
   }

   @Override
   public void a(ZkmKeyFunction var1) {
      if (this != var1) {
         if (this.c == null) {
            this.c = var1;
         } else {
            this.c.a(var1);
         }
      }
   }

   @Override
   public int hashCode() {
      return (int)this.a(8);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return var1 instanceof ZkmKeys ? this.a(56) == ((ZkmKeys)var1).a(56) : false;
      }
   }

   @Override
   public boolean b(ZkmKeyFunction var1) {
      if (this == var1) {
         return true;
      } else {
         return var1 instanceof ZkmKeys ? this.a(56, 63) - ((ZkmKeys)var1).a(56, 63) <= 0L : true;
      }
   }

   @Override
   public int[] b() {
      return this.b;
   }

   private long a(int var1) {
      return this.a(0, var1 - 1);
   }

   private long a(int var1, int var2) {
      return a(this.a, var1, var2, this.b, this.j);
   }

   private static long a(long var0, int var2, int var3, int[] var4, long[] var5) {
      long var6 = 0L;
      int var8 = var4.length;

      for (int var9 = 0; var9 < var8; var9++) {
         long var10 = var0 & k[var9];
         long var12 = (long)var4[var9];
         if (var10 != 0L) {
            if (var12 > 0) {
               var10 >>>= var12;
            } else if (var12 < 0) {
               var10 <<= ~var12 + 1;
            }

            var6 |= var10;
         }
      }

      byte var13 = 64;
      long var14 = var6;
      int var11 = var13 - 1 - var3;
      if (var11 > 0) {
         var14 = var6 << var11;
      }

      long var15 = (long)(var2 + var13 - 1 - var3);
      if (var15 > 0) {
         var14 >>>= var15;
      }

      return var14;
   }

   private static void c() {
      byte var0 = 0;
      a(0, f.size() - 1, f, new ArrayList(f), var0);
   }

   private static void a(int var0, int var1, ArrayList var2, ArrayList var3, int var4) {
      if (var0 < var1) {
         int var5 = var0 + (var1 - var0) / 2;
         if (++var4 < n) {
            a(var0, var5, var2, var3, var4);
            a(var5 + 1, var1, var2, var3, var4);
         }

         a(var0, var5, var1, var2, var3);
      }
   }

   private static void a(int var0, int var1, int var2, ArrayList var3, ArrayList var4) {
      int var5 = var0;
      int var6 = var1 + 1;

      for (int var7 = var0; var7 <= var2; var7++) {
         var4.set(var7, var3.get(var7));
      }

      while (var5 <= var1 && var6 <= var2) {
         ZkmKeyFunction var8;
         if (((ZkmKeyFunction)var4.get(var5)).b((ZkmKeyFunction)var4.get(var6))) {
            var8 = (ZkmKeyFunction)var4.get(var5++);
         } else {
            var8 = (ZkmKeyFunction)var4.get(var6++);
         }

         var3.set(var0, var8);
         var0++;
      }

      while (var5 <= var1) {
         var3.set(var0, var4.get(var5));
         var0++;
         var5++;
      }
   }

   static {
      long var0 = 1L;

      for (int var2 = 0; var2 < 64; var2++) {
         k[var2] = var0;
         var0 <<= 1;
      }

      o = new Object();
      m = new Vector();
      f = new ArrayList();
      a0();
      i = f.size();
      c();
   }

   private static void a0() {
      e = new int[]{
         -14,
         -11,
         -51,
         -2,
         -55,
         2,
         -30,
         -55,
         -33,
         -49,
         -45,
         -27,
         11,
         -12,
         14,
         -34,
         -32,
         -10,
         -4,
         -27,
         -6,
         -18,
         4,
         -6,
         -39,
         12,
         6,
         10,
         -26,
         6,
         -31,
         -16,
         -25,
         -2,
         -8,
         2,
         30,
         -7,
         27,
         18,
         -5,
         33,
         8,
         -9,
         7,
         5,
         27,
         16,
         32,
         34,
         -10,
         -5,
         9,
         51,
         26,
         45,
         5,
         25,
         49,
         55,
         10,
         31,
         55,
         39
      };
      f.add(new ZkmKeys(-8684833196027086237L));
      f.add(new ZkmKeys(-5600597074044341601L));
      f.add(new ZkmKeys(-8845250925435210921L));
      f.add(new ZkmKeys(1557012776931773208L));
      f.add(new ZkmKeys(-6465235437552684853L));
      f.add(new ZkmKeys(-942289673571872314L));
      f.add(new ZkmKeys(-223575954259547316L));
      f.add(new ZkmKeys(1518927652437042060L));
      f.add(new ZkmKeys(-646617264044775207L));
      f.add(new ZkmKeys(-534816364627746450L));
      f.add(new ZkmKeys(6446131555851080523L));
      f.add(new ZkmKeys(-4603691595667551582L));
      f.add(new ZkmKeys(111988560606017825L));
      f.add(new ZkmKeys(6678205162662353432L));
      f.add(new ZkmKeys(1890808887183167525L));
      f.add(new ZkmKeys(1324039744816032523L));
      f.add(new ZkmKeys(-7049356273057951324L));
      f.add(new ZkmKeys(-3287239566923237093L));
      f.add(new ZkmKeys(888820050688807092L));
      f.add(new ZkmKeys(-6437056911671250118L));
      f.add(new ZkmKeys(-5057739398318098339L));
      f.add(new ZkmKeys(3244400870588057860L));
      f.add(new ZkmKeys(3313595245411100713L));
      f.add(new ZkmKeys(4404994015795197974L));
      f.add(new ZkmKeys(33628214247039785L));
      f.add(new ZkmKeys(-9091185383477321501L));
      f.add(new ZkmKeys(-8320135154264321428L));
      f.add(new ZkmKeys(4843009645246153509L));
      f.add(new ZkmKeys(-7489783338052321254L));
      f.add(new ZkmKeys(-910794194944958433L));
      f.add(new ZkmKeys(-635645096515778054L));
      f.add(new ZkmKeys(-1492903006073787890L));
      f.add(new ZkmKeys(6722780817034943109L));
      f.add(new ZkmKeys(-6242938033567738886L));
      f.add(new ZkmKeys(6833650863148314814L));
      f.add(new ZkmKeys(181811876340127757L));
      f.add(new ZkmKeys(3625585618806419530L));
      f.add(new ZkmKeys(-6148966589283284124L));
      f.add(new ZkmKeys(-4041751872080981128L));
      f.add(new ZkmKeys(-5534429996469774065L));
      f.add(new ZkmKeys(4560234836561617897L));
      f.add(new ZkmKeys(-8894904985306177471L));
      f.add(new ZkmKeys(8271148142601034745L));
      f.add(new ZkmKeys(6617152002790725932L));
      f.add(new ZkmKeys(-7440774166593247205L));
      f.add(new ZkmKeys(-2512983970822250409L));
      f.add(new ZkmKeys(-2496274686642873503L));
      f.add(new ZkmKeys(633928795072140039L));
      f.add(new ZkmKeys(3149430232127369872L));
      f.add(new ZkmKeys(887694155076931620L));
      f.add(new ZkmKeys(-6473420951845330027L));
      f.add(new ZkmKeys(-7808916179806106852L));
      f.add(new ZkmKeys(-3582571297272462710L));
      f.add(new ZkmKeys(-8683707296137020701L));
      f.add(new ZkmKeys(1389564857743180307L));
      f.add(new ZkmKeys(5150863137397428508L));
      f.add(new ZkmKeys(4128901239181820636L));
      f.add(new ZkmKeys(-2661204206436035668L));
      f.add(new ZkmKeys(-468572858611695025L));
      f.add(new ZkmKeys(-7601909961344794210L));
      f.add(new ZkmKeys(-3239124249019522409L));
      f.add(new ZkmKeys(8035747797767455442L));
      f.add(new ZkmKeys(7437703003598175163L));
      f.add(new ZkmKeys(9123217296369451264L));
      f.add(new ZkmKeys(-6035674288427081266L));
      f.add(new ZkmKeys(6027285388460761251L));
      f.add(new ZkmKeys(8191469914955033481L));
      f.add(new ZkmKeys(-4709733061807289393L));
      f.add(new ZkmKeys(872437927134368638L));
      f.add(new ZkmKeys(6794926631232860578L));
      f.add(new ZkmKeys(1348089819149468462L));
      f.add(new ZkmKeys(-5428704061266114360L));
      f.add(new ZkmKeys(-6502673625667034438L));
      f.add(new ZkmKeys(-4470523757611870090L));
      f.add(new ZkmKeys(-8530085531593561282L));
      f.add(new ZkmKeys(-348254582980949500L));
      f.add(new ZkmKeys(-877572400430763115L));
      f.add(new ZkmKeys(-3591121232482735110L));
      f.add(new ZkmKeys(-6827114538766511607L));
      f.add(new ZkmKeys(-7040576625469757014L));
      f.add(new ZkmKeys(-6813002666701560977L));
      f.add(new ZkmKeys(8444104402116315860L));
      f.add(new ZkmKeys(-9067701515357030253L));
      f.add(new ZkmKeys(9146816396386726733L));
      f.add(new ZkmKeys(-4498192892731620755L));
      f.add(new ZkmKeys(-1590136373676293549L));
      f.add(new ZkmKeys(3547992172109253447L));
      f.add(new ZkmKeys(3311137686144949067L));
      f.add(new ZkmKeys(2396142900337384182L));
      f.add(new ZkmKeys(8980802878369686265L));
      f.add(new ZkmKeys(8955603214220348117L));
      f.add(new ZkmKeys(1505807592934074940L));
      f.add(new ZkmKeys(-8873156244436253747L));
      f.add(new ZkmKeys(-6189901924420390317L));
      f.add(new ZkmKeys(-5868124832061343710L));
      f.add(new ZkmKeys(-7222724547580677775L));
      f.add(new ZkmKeys(8479167102421037434L));
      f.add(new ZkmKeys(-5444199051929826999L));
      f.add(new ZkmKeys(-4392694440097662084L));
      f.add(new ZkmKeys(116009780674320389L));
      f.add(new ZkmKeys(1133304788253580172L));
      f.add(new ZkmKeys(7981212298439355185L));
      f.add(new ZkmKeys(-7260062445404608397L));
      f.add(new ZkmKeys(1333634014101492728L));
      f.add(new ZkmKeys(-5282112950887382379L));
      f.add(new ZkmKeys(-5035403520899733292L));
      f.add(new ZkmKeys(7555944050590738889L));
      f.add(new ZkmKeys(8437785794296260999L));
      f.add(new ZkmKeys(4032316402034715272L));
      f.add(new ZkmKeys(-8863191349025273099L));
      f.add(new ZkmKeys(31069102160006018L));
      f.add(new ZkmKeys(-8267079123867823330L));
      f.add(new ZkmKeys(3273270887930074110L));
      f.add(new ZkmKeys(-3214085415112542115L));
      f.add(new ZkmKeys(-1094262281484175358L));
      f.add(new ZkmKeys(-7351667343108054351L));
      f.add(new ZkmKeys(-546404081701158204L));
      f.add(new ZkmKeys(3739506729593720976L));
      f.add(new ZkmKeys(-1069594611100534575L));
      f.add(new ZkmKeys(-7974936438287177592L));
      e = (int[])e.clone();
      f.add(new ZkmKeys(-939242512558892727L));
      f.add(new ZkmKeys(3279165975574381107L));
      f.add(new ZkmKeys(-2158342209786869682L));
      f.add(new ZkmKeys(621554160660456367L));
      f.add(new ZkmKeys(2280690670961541410L));
      f.add(new ZkmKeys(-1750949560831948525L));
      f.add(new ZkmKeys(-9040621950665721122L));
      f.add(new ZkmKeys(-4196573876799780404L));
      f.add(new ZkmKeys(201487101076640304L));
      f.add(new ZkmKeys(6467386109999641134L));
      f.add(new ZkmKeys(4388399806308122843L));
      f.add(new ZkmKeys(-2079331811890589548L));
      f.add(new ZkmKeys(-2346718283709693L));
      f.add(new ZkmKeys(8805217596044944002L));
      f.add(new ZkmKeys(306473816213945164L));
      f.add(new ZkmKeys(7953476079398891622L));
      f.add(new ZkmKeys(-590969179537622213L));
      f.add(new ZkmKeys(632802894074778503L));
      f.add(new ZkmKeys(-2340019781777194165L));
      f.add(new ZkmKeys(-6470500810993942104L));
      f.add(new ZkmKeys(-5989320133148866545L));
      f.add(new ZkmKeys(-4850852889001819903L));
      f.add(new ZkmKeys(-7011750680224298824L));
      f.add(new ZkmKeys(-1086379823716631708L));
      f.add(new ZkmKeys(-4659598785517196909L));
      f.add(new ZkmKeys(-6209172896606502717L));
      f.add(new ZkmKeys(-6952081831189368117L));
      f.add(new ZkmKeys(-3702057374699736804L));
      f.add(new ZkmKeys(-2064194361229362264L));
      f.add(new ZkmKeys(5026438624262320305L));
      f.add(new ZkmKeys(-7748613202598493352L));
      f.add(new ZkmKeys(1942454368845531510L));
      f.add(new ZkmKeys(-4317930247103356924L));
      f.add(new ZkmKeys(218543232742230870L));
      f.add(new ZkmKeys(3733769396610159240L));
      f.add(new ZkmKeys(-9223152140799294505L));
      f.add(new ZkmKeys(-7806664378935456868L));
      f.add(new ZkmKeys(6533254727877472553L));
      f.add(new ZkmKeys(-3809032537275040937L));
      f.add(new ZkmKeys(7083088466613424348L));
      f.add(new ZkmKeys(-3040704080536593430L));
      f.add(new ZkmKeys(4192730680225856017L));
      f.add(new ZkmKeys(-6558376638002763658L));
      f.add(new ZkmKeys(-7216893012521467413L));
      f.add(new ZkmKeys(7864768849854710603L));
      f.add(new ZkmKeys(-1103688223079713974L));
      f.add(new ZkmKeys(-4980305990268081601L));
      f.add(new ZkmKeys(-6820583458527216908L));
      f.add(new ZkmKeys(-6238281696950466059L));
      f.add(new ZkmKeys(7101382015734833673L));
      f.add(new ZkmKeys(3785926738418585608L));
      f.add(new ZkmKeys(-3063272448461534426L));
      f.add(new ZkmKeys(-3740908044698531440L));
      f.add(new ZkmKeys(-7098976543179167597L));
      f.add(new ZkmKeys(-8023225417888055137L));
      f.add(new ZkmKeys(124289887501671317L));
      f.add(new ZkmKeys(3595836897010545028L));
      f.add(new ZkmKeys(2116332208813830931L));
      f.add(new ZkmKeys(-8625870562656068777L));
      f.add(new ZkmKeys(-3542874089104567966L));
      f.add(new ZkmKeys(-4943235748068546084L));
      f.add(new ZkmKeys(5528195889266200921L));
      f.add(new ZkmKeys(8062211453342607411L));
      f.add(new ZkmKeys(-8097983187421152300L));
      f.add(new ZkmKeys(8954236972035232668L));
      f.add(new ZkmKeys(-3475604238657046155L));
      f.add(new ZkmKeys(-4411642688345843146L));
      f.add(new ZkmKeys(-2697514102569991837L));
      f.add(new ZkmKeys(-7171545246486103372L));
      f.add(new ZkmKeys(-5755264594053367270L));
      f.add(new ZkmKeys(-8616499486082579890L));
      f.add(new ZkmKeys(-7750132293342476105L));
      f.add(new ZkmKeys(-2525364560558620102L));
      f.add(new ZkmKeys(1131052988456671644L));
      f.add(new ZkmKeys(7594788015506172920L));
      e = (int[])e.clone();
      f.add(new ZkmKeys(7914017358304782681L));
      f.add(new ZkmKeys(-2142452725136588321L));
      f.add(new ZkmKeys(-8034517556305612439L));
      f.add(new ZkmKeys(2876410091123495064L));
      f.add(new ZkmKeys(8771632384187333416L));
      f.add(new ZkmKeys(5389114804827443497L));
      f.add(new ZkmKeys(6128036845188168307L));
      f.add(new ZkmKeys(-5251229857367363222L));
      f.add(new ZkmKeys(-2403682745563283276L));
      f.add(new ZkmKeys(727020257718932153L));
      f.add(new ZkmKeys(-199396546794556566L));
      f.add(new ZkmKeys(-1346787201628368228L));
      f.add(new ZkmKeys(1757724099366386158L));
      f.add(new ZkmKeys(4258207521440182817L));
      f.add(new ZkmKeys(-1767393750475255681L));
      f.add(new ZkmKeys(-1465235981073375018L));
      f.add(new ZkmKeys(-102569102596940807L));
      f.add(new ZkmKeys(-2461696487832304776L));
      f.add(new ZkmKeys(5855830310931063758L));
      f.add(new ZkmKeys(6111593173523463139L));
      f.add(new ZkmKeys(-7833144168938700590L));
      f.add(new ZkmKeys(8770506479985523112L));
      f.add(new ZkmKeys(790316457060641670L));
      f.add(new ZkmKeys(6572272798726224357L));
      f.add(new ZkmKeys(9006547492317815618L));
      f.add(new ZkmKeys(-3669983756167257520L));
      f.add(new ZkmKeys(-7564198399485435273L));
      f.add(new ZkmKeys(3890158176985562082L));
      f.add(new ZkmKeys(8118571090721265777L));
      f.add(new ZkmKeys(7349642137955504718L));
      f.add(new ZkmKeys(-8017539901462291691L));
      f.add(new ZkmKeys(2853750415351311074L));
      f.add(new ZkmKeys(5151100218313767744L));
      f.add(new ZkmKeys(381548759349156709L));
      f.add(new ZkmKeys(9189464753903329562L));
      f.add(new ZkmKeys(-533361514913238286L));
      f.add(new ZkmKeys(-5306444428068259205L));
      f.add(new ZkmKeys(183027809215312527L));
      f.add(new ZkmKeys(-1428762384756002572L));
      f.add(new ZkmKeys(1833867762732650567L));
      f.add(new ZkmKeys(7004583937821229201L));
      f.add(new ZkmKeys(-3739782143717947136L));
      f.add(new ZkmKeys(728916839678735108L));
      f.add(new ZkmKeys(-7022152646350829410L));
      f.add(new ZkmKeys(-7597495813072235684L));
      f.add(new ZkmKeys(6823033303354268494L));
      f.add(new ZkmKeys(-1910090874701442302L));
      f.add(new ZkmKeys(6556514001237082863L));
      f.add(new ZkmKeys(-8985469497523509083L));
      f.add(new ZkmKeys(-5177159827313381375L));
      f.add(new ZkmKeys(-5483774454917469406L));
      f.add(new ZkmKeys(-2444527477219741079L));
      f.add(new ZkmKeys(4199045002075410606L));
      f.add(new ZkmKeys(-6245189837676392070L));
      f.add(new ZkmKeys(5743039139599681836L));
      f.add(new ZkmKeys(4406442309031873088L));
      f.add(new ZkmKeys(2969107354291749026L));
      f.add(new ZkmKeys(592514353681726323L));
      f.add(new ZkmKeys(6216440791744594594L));
      f.add(new ZkmKeys(5430251300561543360L));
      f.add(new ZkmKeys(1935143661847435326L));
      f.add(new ZkmKeys(-4500656523964370584L));
      f.add(new ZkmKeys(-4619126858530559920L));
      f.add(new ZkmKeys(2116885490537491390L));
      f.add(new ZkmKeys(3488315049432756298L));
      f.add(new ZkmKeys(6623021628768608988L));
      f.add(new ZkmKeys(7855803551601324135L));
      f.add(new ZkmKeys(-4988639893766586000L));
      f.add(new ZkmKeys(7818651136527900947L));
      f.add(new ZkmKeys(-5863975187013942416L));
      f.add(new ZkmKeys(4425873509475072988L));
      f.add(new ZkmKeys(-5345037037289008471L));
      f.add(new ZkmKeys(9076262844532450180L));
      f.add(new ZkmKeys(-8014798205355546372L));
      f.add(new ZkmKeys(864212685591190308L));
      f.add(new ZkmKeys(-3600855084925019193L));
      f.add(new ZkmKeys(-8347999304781798665L));
      f.add(new ZkmKeys(5775250379223783711L));
      f.add(new ZkmKeys(-5969308723372023606L));
      f.add(new ZkmKeys(-3652907357386071108L));
      f.add(new ZkmKeys(-4973378900405342007L));
      f.add(new ZkmKeys(-7530022410089998013L));
      f.add(new ZkmKeys(3357129325317237430L));
      f.add(new ZkmKeys(5477661064606329801L));
      f.add(new ZkmKeys(5349880420865086052L));
      f.add(new ZkmKeys(8383915614146570663L));
      f.add(new ZkmKeys(3305409189438702559L));
      f.add(new ZkmKeys(-9221641786572135778L));
      f.add(new ZkmKeys(7953476082620117622L));
      f.add(new ZkmKeys(791442356950706966L));
      f.add(new ZkmKeys(5690776380050045611L));
      f.add(new ZkmKeys(-8641721309611353647L));
      f.add(new ZkmKeys(-6810750871199620113L));
      f.add(new ZkmKeys(7836699733529426266L));
      f.add(new ZkmKeys(6691781566716793726L));
      f.add(new ZkmKeys(-3632067624167732828L));
      f.add(new ZkmKeys(-6821709363802768780L));
      f.add(new ZkmKeys(5987388855740017492L));
      f.add(new ZkmKeys(-8367750449781427367L));
      f.add(new ZkmKeys(-5310688325348753173L));
      f.add(new ZkmKeys(-4072302776918449859L));
      f.add(new ZkmKeys(-1780049391370828915L));
      f.add(new ZkmKeys(-6854365415920718855L));
      f.add(new ZkmKeys(-1572342822584655152L));
      f.add(new ZkmKeys(212020406216431715L));
      f.add(new ZkmKeys(3650857997411471848L));
      f.add(new ZkmKeys(-7704711959956245588L));
      f.add(new ZkmKeys(1075445892896517008L));
      f.add(new ZkmKeys(-4967271593508732917L));
      f.add(new ZkmKeys(-8319846041396895387L));
      f.add(new ZkmKeys(-646643566349283064L));
      f.add(new ZkmKeys(3298523008335448992L));
      f.add(new ZkmKeys(8415705624996882668L));
      f.add(new ZkmKeys(3467775436571062553L));
      f.add(new ZkmKeys(-6610971081495394129L));
      f.add(new ZkmKeys(-6993510974514495034L));
      f.add(new ZkmKeys(-3424066494047569414L));
      f.add(new ZkmKeys(6029064013821248294L));
      f.add(new ZkmKeys(8180115783629373981L));
      f.add(new ZkmKeys(-6664053105292916033L));
      f.add(new ZkmKeys(-8990139974499658993L));
      f.add(new ZkmKeys(4346456369138272263L));
      f.add(new ZkmKeys(-6516181864387899003L));
      f.add(new ZkmKeys(-2253906539785586573L));
      f.add(new ZkmKeys(639547682952906790L));
      f.add(new ZkmKeys(-9040574692318140309L));
      f.add(new ZkmKeys(-4097466911310878221L));
      f.add(new ZkmKeys(-7983422390161380616L));
      f.add(new ZkmKeys(5252616810633167787L));
      f.add(new ZkmKeys(9017218949683982876L));
      f.add(new ZkmKeys(-4616324268240419911L));
      f.add(new ZkmKeys(2528544435621307095L));
      f.add(new ZkmKeys(-529570756838145196L));
      f.add(new ZkmKeys(-4251549534048892651L));
      f.add(new ZkmKeys(6992316577923193355L));
      f.add(new ZkmKeys(-3251765094275262428L));
      f.add(new ZkmKeys(-1478587557458781614L));
      f.add(new ZkmKeys(-96274973560698351L));
      f.add(new ZkmKeys(8100165662494083761L));
      f.add(new ZkmKeys(-3454127328773569635L));
      f.add(new ZkmKeys(4618480844426392185L));
      f.add(new ZkmKeys(-375180879750423628L));
      f.add(new ZkmKeys(-6206936395978843282L));
      f.add(new ZkmKeys(-4408507007705140828L));
      f.add(new ZkmKeys(-582068314514801696L));
      f.add(new ZkmKeys(1368265882059883479L));
      f.add(new ZkmKeys(1671749205010364521L));
      f.add(new ZkmKeys(2601922345698720076L));
      f.add(new ZkmKeys(-2980669495417613744L));
      f.add(new ZkmKeys(8235015479708459401L));
      f.add(new ZkmKeys(-6094977772165365047L));
      f.add(new ZkmKeys(-5079241080116680447L));
      f.add(new ZkmKeys(1155679409736208655L));
      f.add(new ZkmKeys(887694155093709364L));
      e = (int[])e.clone();
      f.add(new ZkmKeys(3336939295982500081L));
      f.add(new ZkmKeys(-8397417257265761908L));
      f.add(new ZkmKeys(915016046135659183L));
      f.add(new ZkmKeys(2386899655579240849L));
      f.add(new ZkmKeys(7798890475639550124L));
      f.add(new ZkmKeys(8527718214440479390L));
      f.add(new ZkmKeys(-2440577169916325528L));
      f.add(new ZkmKeys(2832573767230595112L));
      f.add(new ZkmKeys(-5597476253679510834L));
      f.add(new ZkmKeys(-1267335101273130653L));
      f.add(new ZkmKeys(2589017925930195402L));
      f.add(new ZkmKeys(-3711520595438498990L));
      f.add(new ZkmKeys(1784014515275279215L));
      f.add(new ZkmKeys(-4037226490198191200L));
      f.add(new ZkmKeys(-8139366593285426232L));
      f.add(new ZkmKeys(2496364675212832852L));
      f.add(new ZkmKeys(2605977940093268285L));
      f.add(new ZkmKeys(-7277439804859399921L));
      f.add(new ZkmKeys(-2412514156963218466L));
      f.add(new ZkmKeys(3682301934207237030L));
      f.add(new ZkmKeys(9145280376523393973L));
      f.add(new ZkmKeys(4819509029289851173L));
      f.add(new ZkmKeys(7214245727472993145L));
      f.add(new ZkmKeys(-5092367103605378857L));
      f.add(new ZkmKeys(1067572566411946223L));
      f.add(new ZkmKeys(-206708226940573497L));
      f.add(new ZkmKeys(-4232560351580843011L));
      f.add(new ZkmKeys(-8093073464089226626L));
      f.add(new ZkmKeys(1127398571039918945L));
      f.add(new ZkmKeys(6997283775978345175L));
      f.add(new ZkmKeys(6448383355647988059L));
      f.add(new ZkmKeys(5540677160433429190L));
      f.add(new ZkmKeys(-2982095882216304380L));
      f.add(new ZkmKeys(1596417564934631509L));
      f.add(new ZkmKeys(-3931509804124630158L));
      f.add(new ZkmKeys(7545232573983177337L));
      f.add(new ZkmKeys(5162218883525105961L));
      f.add(new ZkmKeys(6442499719605905425L));
      f.add(new ZkmKeys(7561090743127675234L));
      f.add(new ZkmKeys(-2204617339666865883L));
      f.add(new ZkmKeys(-2323763074916494421L));
      f.add(new ZkmKeys(-8194600672140033729L));
      f.add(new ZkmKeys(-2634315195715988533L));
      f.add(new ZkmKeys(-8645015013280439900L));
      f.add(new ZkmKeys(5912865999224222250L));
      f.add(new ZkmKeys(-1812764261635049065L));
      f.add(new ZkmKeys(5050319834516031784L));
      f.add(new ZkmKeys(-1442661970338864344L));
      f.add(new ZkmKeys(6439774186483788227L));
      f.add(new ZkmKeys(-8866366627569706759L));
      f.add(new ZkmKeys(1360594506878148616L));
      f.add(new ZkmKeys(3626818714669272021L));
      f.add(new ZkmKeys(-4530865070588651519L));
      f.add(new ZkmKeys(8781876228393493193L));
      f.add(new ZkmKeys(-6812482142497535789L));
      f.add(new ZkmKeys(-7768240460064724381L));
      f.add(new ZkmKeys(8355317696922016124L));
      f.add(new ZkmKeys(7609459999802038633L));
      f.add(new ZkmKeys(9017924699169790778L));
      f.add(new ZkmKeys(6571947615780872647L));
      f.add(new ZkmKeys(-775118280373478550L));
      f.add(new ZkmKeys(-4619467920171447777L));
      f.add(new ZkmKeys(-539346333215639233L));
      f.add(new ZkmKeys(-1119834694450868042L));
      f.add(new ZkmKeys(800381816904305194L));
      f.add(new ZkmKeys(7250428455718986269L));
      f.add(new ZkmKeys(6882397104561360899L));
      f.add(new ZkmKeys(3209676241665570851L));
      f.add(new ZkmKeys(4977772076536629487L));
      f.add(new ZkmKeys(-1042104773670194958L));
      f.add(new ZkmKeys(5346796382773668740L));
      f.add(new ZkmKeys(4502333815424410141L));
      f.add(new ZkmKeys(5732279347727852414L));
      f.add(new ZkmKeys(-5271813140465763472L));
      f.add(new ZkmKeys(-3492418693383282189L));
      f.add(new ZkmKeys(-1973955516361569901L));
      f.add(new ZkmKeys(7663643690990602298L));
      f.add(new ZkmKeys(8428018614189624233L));
      f.add(new ZkmKeys(798491621727252917L));
      f.add(new ZkmKeys(8517957137055576814L));
      f.add(new ZkmKeys(-4844705715744933453L));
      f.add(new ZkmKeys(8622212791416633744L));
      f.add(new ZkmKeys(8335915717999215357L));
      f.add(new ZkmKeys(7082080474424610839L));
      f.add(new ZkmKeys(5447136039096787107L));
      f.add(new ZkmKeys(-4767019532266341759L));
      f.add(new ZkmKeys(2569040682961558424L));
      f.add(new ZkmKeys(-4661700043020942371L));
      f.add(new ZkmKeys(-9181008131305454967L));
      f.add(new ZkmKeys(-9187030883627689377L));
      f.add(new ZkmKeys(696125396083616746L));
      f.add(new ZkmKeys(4924630709060323626L));
      f.add(new ZkmKeys(-4990743621915989635L));
      f.add(new ZkmKeys(484706075010050268L));
      f.add(new ZkmKeys(2412196334971976005L));
      f.add(new ZkmKeys(3321110301382785912L));
      f.add(new ZkmKeys(-5505447252789448266L));
      f.add(new ZkmKeys(-8439067841127372397L));
      f.add(new ZkmKeys(4805726473084851098L));
      f.add(new ZkmKeys(-1251882768423511648L));
      f.add(new ZkmKeys(-8091547083570691186L));
      f.add(new ZkmKeys(4317215932362113343L));
      f.add(new ZkmKeys(-3541369705877614251L));
      f.add(new ZkmKeys(-8155470576314117401L));
      f.add(new ZkmKeys(-8957400585723526808L));
      f.add(new ZkmKeys(4370294321128597973L));
      f.add(new ZkmKeys(5954360783135803957L));
      f.add(new ZkmKeys(-840615291011182238L));
      f.add(new ZkmKeys(-7333596987907673900L));
      f.add(new ZkmKeys(6729453424072147521L));
      f.add(new ZkmKeys(2481738590717532628L));
      f.add(new ZkmKeys(-6874157602782166266L));
      f.add(new ZkmKeys(2231102614469755270L));
      f.add(new ZkmKeys(4621872986003024867L));
      f.add(new ZkmKeys(5288552269353274260L));
      f.add(new ZkmKeys(5682207897461193015L));
      f.add(new ZkmKeys(806603437170837835L));
      f.add(new ZkmKeys(233618122046497139L));
      f.add(new ZkmKeys(4598683000040046943L));
      f.add(new ZkmKeys(-1567729612039415770L));
      f.add(new ZkmKeys(1918500251535930017L));
      f.add(new ZkmKeys(-527936914850190745L));
      f.add(new ZkmKeys(7471662694659854520L));
      f.add(new ZkmKeys(8504284275356496020L));
      f.add(new ZkmKeys(4449920733730659291L));
      f.add(new ZkmKeys(-6141421438769517621L));
      f.add(new ZkmKeys(2772379919768309762L));
      f.add(new ZkmKeys(-3541962447937068984L));
      f.add(new ZkmKeys(-5331272745474368522L));
      f.add(new ZkmKeys(-4798184374842861147L));
      f.add(new ZkmKeys(-8012109391254201464L));
      f.add(new ZkmKeys(7504673423824089573L));
      f.add(new ZkmKeys(1072068193175988992L));
      f.add(new ZkmKeys(1056016228291570031L));
      f.add(new ZkmKeys(5280727776241791363L));
      f.add(new ZkmKeys(7481682307835030010L));
      f.add(new ZkmKeys(6462193636535182202L));
      f.add(new ZkmKeys(-2197575549783381212L));
      f.add(new ZkmKeys(-4736254695442723855L));
      f.add(new ZkmKeys(-3257147400284081907L));
      f.add(new ZkmKeys(5118160747900987651L));
      f.add(new ZkmKeys(3883175904734353983L));
      f.add(new ZkmKeys(-1237836455378054252L));
      f.add(new ZkmKeys(-7898653874987855060L));
      f.add(new ZkmKeys(-488723479194105204L));
      f.add(new ZkmKeys(-1949828281843359270L));
      f.add(new ZkmKeys(-5895450570880349786L));
      f.add(new ZkmKeys(-2983278780270302710L));
      f.add(new ZkmKeys(-2899326432007357479L));
      f.add(new ZkmKeys(6167816431155138856L));
      f.add(new ZkmKeys(1058667516563956406L));
      f.add(new ZkmKeys(-180913587539070127L));
      f.add(new ZkmKeys(-8956433724187481659L));
      f.add(new ZkmKeys(-1113054018585673268L));
      f.add(new ZkmKeys(7644040182745500451L));
      f.add(new ZkmKeys(831439487788918968L));
      f.add(new ZkmKeys(-6913122317329260355L));
      f.add(new ZkmKeys(-1623110643366657505L));
      f.add(new ZkmKeys(9143248369816942712L));
      f.add(new ZkmKeys(424060871096111503L));
      f.add(new ZkmKeys(1170145838641457879L));
      f.add(new ZkmKeys(-2805537213129977451L));
      f.add(new ZkmKeys(5216475843549688462L));
      f.add(new ZkmKeys(5319138106588560350L));
      f.add(new ZkmKeys(-3704295770393065296L));
      f.add(new ZkmKeys(-525864626774574385L));
      f.add(new ZkmKeys(9019590445217609977L));
      f.add(new ZkmKeys(4365891483995810158L));
      f.add(new ZkmKeys(-1711358797676666095L));
      f.add(new ZkmKeys(2071218333260771552L));
      f.add(new ZkmKeys(-9047997842089633234L));
      f.add(new ZkmKeys(-8823055491356596027L));
      f.add(new ZkmKeys(-1024782488339856910L));
      f.add(new ZkmKeys(7832739939578911043L));
      f.add(new ZkmKeys(-4461280106921927752L));
      f.add(new ZkmKeys(-1750850255921925683L));
      f.add(new ZkmKeys(-7017646601322284363L));
      f.add(new ZkmKeys(6501124644444289315L));
      f.add(new ZkmKeys(8489560990204121496L));
      f.add(new ZkmKeys(4110314789446619829L));
      f.add(new ZkmKeys(4352388422973993139L));
      f.add(new ZkmKeys(-7894882053578431754L));
      f.add(new ZkmKeys(-4860981351962287694L));
      f.add(new ZkmKeys(-7486263867623353553L));
      f.add(new ZkmKeys(3876958323533425644L));
      f.add(new ZkmKeys(8612243771297313620L));
      f.add(new ZkmKeys(-1051967991094750330L));
      f.add(new ZkmKeys(-4874400219705046643L));
      f.add(new ZkmKeys(-3762124688325094615L));
      f.add(new ZkmKeys(-2095490679552505197L));
      f.add(new ZkmKeys(3298677551274894004L));
      f.add(new ZkmKeys(-1093528524811775994L));
      f.add(new ZkmKeys(5707843766880623523L));
      f.add(new ZkmKeys(-3162696678119564577L));
      f.add(new ZkmKeys(-1458135749763208465L));
      f.add(new ZkmKeys(-4713029621306828587L));
      f.add(new ZkmKeys(2611434085288652940L));
      f.add(new ZkmKeys(5810222478653360753L));
      f.add(new ZkmKeys(-1430142354108425435L));
      f.add(new ZkmKeys(-4549186415759566756L));
      f.add(new ZkmKeys(-735337669763008250L));
      f.add(new ZkmKeys(-977261544873682448L));
      f.add(new ZkmKeys(7209787371336393077L));
      f.add(new ZkmKeys(-3154671291398379493L));
      f.add(new ZkmKeys(904252857770476514L));
      f.add(new ZkmKeys(905157976252916660L));
      f.add(new ZkmKeys(8331917793207075731L));
      f.add(new ZkmKeys(3596962796934165396L));
      f.add(new ZkmKeys(8165264444460405735L));
      f.add(new ZkmKeys(1312064512385278377L));
      e = (int[])e.clone();
      f.add(new ZkmKeys(5211332919208182673L));
      f.add(new ZkmKeys(-8588898920893844957L));
      f.add(new ZkmKeys(4679946102151570306L));
      f.add(new ZkmKeys(-1034495730220635875L));
      f.add(new ZkmKeys(-4859997772689292397L));
      f.add(new ZkmKeys(-1220809039478703797L));
      f.add(new ZkmKeys(-6857350492508418009L));
      f.add(new ZkmKeys(-965146706287840282L));
      f.add(new ZkmKeys(-5262978412748606969L));
      f.add(new ZkmKeys(-3286113672385102965L));
      f.add(new ZkmKeys(4646399801372448934L));
      f.add(new ZkmKeys(-6059080127252117034L));
      f.add(new ZkmKeys(-5910374558354493244L));
      f.add(new ZkmKeys(1577137253010193221L));
      f.add(new ZkmKeys(-3164310640932921120L));
      f.add(new ZkmKeys(-6698704692218709526L));
      f.add(new ZkmKeys(-427135813541502135L));
      f.add(new ZkmKeys(613569832561093360L));
      f.add(new ZkmKeys(-8238941906699913147L));
      f.add(new ZkmKeys(2185879156565481671L));
      f.add(new ZkmKeys(3356528084787061449L));
      f.add(new ZkmKeys(-7488900396899030588L));
      f.add(new ZkmKeys(9099098549616955841L));
      f.add(new ZkmKeys(-4092125942462621328L));
      f.add(new ZkmKeys(1476503973618798675L));
      f.add(new ZkmKeys(-2290707975611731754L));
      f.add(new ZkmKeys(1695889058923860078L));
      f.add(new ZkmKeys(-5837521766168812855L));
      f.add(new ZkmKeys(6528078083800357037L));
      f.add(new ZkmKeys(-891975792831167711L));
      f.add(new ZkmKeys(4132598401323522210L));
      f.add(new ZkmKeys(3802670899361148932L));
      f.add(new ZkmKeys(-5395599372285973583L));
      f.add(new ZkmKeys(2186216427658466280L));
      f.add(new ZkmKeys(8088118811394785376L));
      f.add(new ZkmKeys(-6226898989583672589L));
      f.add(new ZkmKeys(-7082328988130547428L));
      f.add(new ZkmKeys(4423231265640360523L));
      f.add(new ZkmKeys(284524882123753942L));
      f.add(new ZkmKeys(6317311413129601206L));
      f.add(new ZkmKeys(3338915203414452765L));
      f.add(new ZkmKeys(-4377018981040129462L));
      f.add(new ZkmKeys(5499523726164312462L));
      f.add(new ZkmKeys(-3978400521514577731L));
      f.add(new ZkmKeys(-2025805681899912213L));
      f.add(new ZkmKeys(-1163150158632242646L));
      f.add(new ZkmKeys(-7823643346666307407L));
      f.add(new ZkmKeys(-7357494953366761435L));
      f.add(new ZkmKeys(6526337349607389383L));
      f.add(new ZkmKeys(-2645076843195120964L));
      f.add(new ZkmKeys(-7977734190199524857L));
      f.add(new ZkmKeys(-6197303019225486899L));
      f.add(new ZkmKeys(7065494246539477599L));
      f.add(new ZkmKeys(-6939926944059864122L));
      f.add(new ZkmKeys(3877985482246265510L));
      f.add(new ZkmKeys(-1710037537305699906L));
      f.add(new ZkmKeys(-8036769360414264983L));
      f.add(new ZkmKeys(3835294211723051654L));
      f.add(new ZkmKeys(1151496309674664727L));
      f.add(new ZkmKeys(5296967614911422532L));
      f.add(new ZkmKeys(3683427834114079670L));
      f.add(new ZkmKeys(-4935380640715421207L));
      f.add(new ZkmKeys(-5590725626331225662L));
      f.add(new ZkmKeys(1596267769160536203L));
      f.add(new ZkmKeys(8162263963236000214L));
      f.add(new ZkmKeys(-805763113467666012L));
      f.add(new ZkmKeys(6630751732522689213L));
      f.add(new ZkmKeys(-7617699576132609744L));
      f.add(new ZkmKeys(-1752198800953692112L));
      f.add(new ZkmKeys(-3500145042265571058L));
      f.add(new ZkmKeys(5826106155917046031L));
      f.add(new ZkmKeys(-171434479794837157L));
      f.add(new ZkmKeys(7125913857907561152L));
      f.add(new ZkmKeys(8695362521166063868L));
      f.add(new ZkmKeys(411569393054673582L));
      f.add(new ZkmKeys(-2341628095837300060L));
      f.add(new ZkmKeys(6153253106019859296L));
      f.add(new ZkmKeys(-637291172781980829L));
      f.add(new ZkmKeys(-8171996744763078009L));
      f.add(new ZkmKeys(-7697738730383910907L));
      f.add(new ZkmKeys(-4308184154594761833L));
      f.add(new ZkmKeys(-8170037657648647404L));
      f.add(new ZkmKeys(-8469334551634089534L));
      f.add(new ZkmKeys(-1555394899248068311L));
      f.add(new ZkmKeys(-3588503567660641929L));
      f.add(new ZkmKeys(1823933469424466718L));
      f.add(new ZkmKeys(-3471418049345193531L));
      f.add(new ZkmKeys(362350453781473868L));
      f.add(new ZkmKeys(2913759070747562123L));
      f.add(new ZkmKeys(6713890581413122504L));
      f.add(new ZkmKeys(-2532285642679709550L));
      f.add(new ZkmKeys(9143389583050285684L));
      f.add(new ZkmKeys(2214251430015521689L));
      f.add(new ZkmKeys(-3235872384352276455L));
      f.add(new ZkmKeys(3258036500580129518L));
      f.add(new ZkmKeys(1342617519863577188L));
      f.add(new ZkmKeys(-6388806719082722425L));
      f.add(new ZkmKeys(6089813376375739090L));
      f.add(new ZkmKeys(-1366244093092644192L));
      f.add(new ZkmKeys(-4784228383340463998L));
      f.add(new ZkmKeys(-2831487116159052939L));
      f.add(new ZkmKeys(9088617257423713238L));
      f.add(new ZkmKeys(-4970454063763962994L));
      f.add(new ZkmKeys(-1332039353563617080L));
      f.add(new ZkmKeys(8172562364045728374L));
      f.add(new ZkmKeys(516283516421063258L));
      f.add(new ZkmKeys(-6356514516710266059L));
      f.add(new ZkmKeys(-5605446941589544030L));
      f.add(new ZkmKeys(3121509036389890287L));
      f.add(new ZkmKeys(2814247200986248018L));
      f.add(new ZkmKeys(5840987831059255621L));
      f.add(new ZkmKeys(-2615343350848693607L));
      f.add(new ZkmKeys(-5756839104153341131L));
      f.add(new ZkmKeys(5207689105152223257L));
      f.add(new ZkmKeys(-6893646302148316947L));
      f.add(new ZkmKeys(6094713013076387879L));
      f.add(new ZkmKeys(-8814960658510218843L));
      f.add(new ZkmKeys(3113907328627905300L));
      f.add(new ZkmKeys(7481826222736864187L));
      f.add(new ZkmKeys(-4707481261993604785L));
      f.add(new ZkmKeys(5099055943225520914L));
      f.add(new ZkmKeys(-4801628240152372770L));
      f.add(new ZkmKeys(-5704268780883086641L));
      f.add(new ZkmKeys(8834742044810211381L));
      f.add(new ZkmKeys(7591446943723713423L));
      f.add(new ZkmKeys(2571359510420080692L));
      f.add(new ZkmKeys(-7940098236515966007L));
      f.add(new ZkmKeys(7453867964336697357L));
      f.add(new ZkmKeys(-3007613897962722975L));
      f.add(new ZkmKeys(3442710859690760562L));
      f.add(new ZkmKeys(-3450765216569134361L));
      f.add(new ZkmKeys(5518768353058244868L));
      f.add(new ZkmKeys(6716640298088259692L));
      f.add(new ZkmKeys(1021327898190246818L));
      f.add(new ZkmKeys(2392069387391697285L));
      f.add(new ZkmKeys(4898474651793553846L));
      f.add(new ZkmKeys(6044340637378732665L));
      f.add(new ZkmKeys(-2480870927227335838L));
      f.add(new ZkmKeys(-2525537934434753773L));
      f.add(new ZkmKeys(-6290891407779390534L));
      f.add(new ZkmKeys(-966579724507268143L));
      f.add(new ZkmKeys(415293291111372990L));
      f.add(new ZkmKeys(-7851525386913181624L));
      f.add(new ZkmKeys(-8410832485018270999L));
      f.add(new ZkmKeys(7676109423159754759L));
      f.add(new ZkmKeys(-8812813861868219641L));
      f.add(new ZkmKeys(1700756288518912899L));
      f.add(new ZkmKeys(707092726990551867L));
      f.add(new ZkmKeys(7685198472011324394L));
      f.add(new ZkmKeys(-631998203543279102L));
      f.add(new ZkmKeys(7687493843456477342L));
      f.add(new ZkmKeys(-4121030211904228474L));
      f.add(new ZkmKeys(-982377223497838311L));
      f.add(new ZkmKeys(7342022323323828456L));
      f.add(new ZkmKeys(7432928585026171196L));
      f.add(new ZkmKeys(-6747084685214993998L));
      f.add(new ZkmKeys(-3916965003934705282L));
      f.add(new ZkmKeys(692324588057770209L));
      f.add(new ZkmKeys(2492680207596863695L));
      f.add(new ZkmKeys(1169078387740015113L));
      f.add(new ZkmKeys(5140249878793375782L));
      e = (int[])e.clone();
      f.add(new ZkmKeys(1184337054284497137L));
      f.add(new ZkmKeys(-7503364443215588831L));
      f.add(new ZkmKeys(4414521410232173412L));
      f.add(new ZkmKeys(-8872111562607187321L));
      f.add(new ZkmKeys(-1528080429138136880L));
      f.add(new ZkmKeys(-6549103522535656742L));
      f.add(new ZkmKeys(5357140296008856228L));
      f.add(new ZkmKeys(-7366781117969899444L));
      f.add(new ZkmKeys(-6183909046247824938L));
      f.add(new ZkmKeys(-7073083618460566647L));
      f.add(new ZkmKeys(-4313505667131819710L));
      f.add(new ZkmKeys(8659532057815466576L));
      f.add(new ZkmKeys(-3347239753040600401L));
      f.add(new ZkmKeys(8014515522660252127L));
      f.add(new ZkmKeys(-8171352495008877809L));
      f.add(new ZkmKeys(2789368336115591174L));
      f.add(new ZkmKeys(2056625337622954518L));
      f.add(new ZkmKeys(-2251676222705950174L));
      f.add(new ZkmKeys(-6389686137602587968L));
      f.add(new ZkmKeys(-6222338828013108393L));
      f.add(new ZkmKeys(8158765621489761093L));
      f.add(new ZkmKeys(-6233461328203349722L));
      f.add(new ZkmKeys(8852528057368089497L));
      f.add(new ZkmKeys(9201962115594639656L));
      f.add(new ZkmKeys(7130267923801473887L));
      f.add(new ZkmKeys(-1875475512107802095L));
      f.add(new ZkmKeys(8526462297035684637L));
      f.add(new ZkmKeys(3265014664972356518L));
      f.add(new ZkmKeys(2017841065069408618L));
      f.add(new ZkmKeys(-4555171554200765632L));
      f.add(new ZkmKeys(-5920824600158447475L));
      f.add(new ZkmKeys(6129162745095010403L));
      f.add(new ZkmKeys(8239267053017751671L));
      f.add(new ZkmKeys(-4498214238325689840L));
      f.add(new ZkmKeys(-792423616711198521L));
      f.add(new ZkmKeys(-6420027285516620987L));
      f.add(new ZkmKeys(-5657648142654211711L));
      f.add(new ZkmKeys(328327247179960819L));
      f.add(new ZkmKeys(-7454803225012018249L));
      f.add(new ZkmKeys(7524488734121572935L));
      f.add(new ZkmKeys(5552889652520309126L));
      f.add(new ZkmKeys(-8858576303102453469L));
      f.add(new ZkmKeys(8223850449252555038L));
      f.add(new ZkmKeys(-8740519567671848812L));
      f.add(new ZkmKeys(501024667365415322L));
      f.add(new ZkmKeys(8855430760294101226L));
      f.add(new ZkmKeys(6533833866049093982L));
      f.add(new ZkmKeys(2610076042782562471L));
      f.add(new ZkmKeys(5124115745583151820L));
      f.add(new ZkmKeys(5372081382396450949L));
      f.add(new ZkmKeys(-7675641371480460417L));
      f.add(new ZkmKeys(5967916331712711086L));
      f.add(new ZkmKeys(-409263446617009967L));
      f.add(new ZkmKeys(-1375125333621780065L));
      f.add(new ZkmKeys(-2374893629074075429L));
      f.add(new ZkmKeys(-1863502052781266523L));
      f.add(new ZkmKeys(6321065365864567594L));
      f.add(new ZkmKeys(-538657529782609106L));
      f.add(new ZkmKeys(-533152789359109622L));
      f.add(new ZkmKeys(7797767966735067670L));
      f.add(new ZkmKeys(-3943440039510232979L));
      f.add(new ZkmKeys(3383895391902955563L));
      f.add(new ZkmKeys(1393183150404807388L));
      f.add(new ZkmKeys(-29254021672623882L));
      f.add(new ZkmKeys(-5395845070445647297L));
      f.add(new ZkmKeys(-5612229059295840020L));
      f.add(new ZkmKeys(-5878823666530256216L));
      f.add(new ZkmKeys(7766000065350699121L));
      f.add(new ZkmKeys(-6343109628037434627L));
      f.add(new ZkmKeys(-3176432330001691873L));
      f.add(new ZkmKeys(-8334323894385913561L));
      f.add(new ZkmKeys(960316777398094783L));
      f.add(new ZkmKeys(4145435135398504643L));
      f.add(new ZkmKeys(2115637434448294204L));
      f.add(new ZkmKeys(4420441274143193701L));
      f.add(new ZkmKeys(2516489633471543357L));
      f.add(new ZkmKeys(1145105984911596333L));
      f.add(new ZkmKeys(-891540634023489069L));
      f.add(new ZkmKeys(-1877714448094020840L));
      f.add(new ZkmKeys(3133914612115782373L));
      f.add(new ZkmKeys(5031349253925730602L));
      f.add(new ZkmKeys(4643019570227264269L));
      f.add(new ZkmKeys(4114198136153190658L));
      f.add(new ZkmKeys(-5866454287082850165L));
      f.add(new ZkmKeys(4291731323457286862L));
      f.add(new ZkmKeys(1637463407860480748L));
      f.add(new ZkmKeys(1181635346573312881L));
      f.add(new ZkmKeys(1084832954355185670L));
      f.add(new ZkmKeys(-4733073900965998543L));
      f.add(new ZkmKeys(-8691241845178908208L));
      f.add(new ZkmKeys(933215407749946351L));
      f.add(new ZkmKeys(6989621406412911565L));
      f.add(new ZkmKeys(-1645560253991845249L));
      f.add(new ZkmKeys(1995616628053948826L));
      f.add(new ZkmKeys(-7551307720684736317L));
      f.add(new ZkmKeys(9112202758354163855L));
      f.add(new ZkmKeys(1045770140005513637L));
      f.add(new ZkmKeys(-7828111992608859629L));
      f.add(new ZkmKeys(216934066382306212L));
      f.add(new ZkmKeys(-7614840053731588037L));
      f.add(new ZkmKeys(7810889920646810016L));
      f.add(new ZkmKeys(-7529929314559195043L));
      f.add(new ZkmKeys(5218149448988297953L));
      f.add(new ZkmKeys(3071990737045823762L));
      f.add(new ZkmKeys(-2299191958033076057L));
      f.add(new ZkmKeys(6727697841745150456L));
      f.add(new ZkmKeys(1534653806028231269L));
      f.add(new ZkmKeys(6420708155555903721L));
      f.add(new ZkmKeys(3302128316358598948L));
      f.add(new ZkmKeys(8403856684477727662L));
      f.add(new ZkmKeys(-9134592649542972941L));
      f.add(new ZkmKeys(81261101252641597L));
      f.add(new ZkmKeys(577510081438454383L));
      f.add(new ZkmKeys(2193006846204813918L));
      f.add(new ZkmKeys(7648576207495145660L));
      f.add(new ZkmKeys(-8794628250634950587L));
      f.add(new ZkmKeys(-4770138469928898411L));
      f.add(new ZkmKeys(133852506989228563L));
      f.add(new ZkmKeys(8130957192212124183L));
      f.add(new ZkmKeys(-5696934652475142009L));
      f.add(new ZkmKeys(-3673952634842365128L));
      f.add(new ZkmKeys(-7217593839246646669L));
      f.add(new ZkmKeys(-5978242251922758744L));
      f.add(new ZkmKeys(-2055142958938307660L));
      f.add(new ZkmKeys(-4095474863792059475L));
      f.add(new ZkmKeys(1512032847293768028L));
      f.add(new ZkmKeys(-4239146576541547682L));
      f.add(new ZkmKeys(-1122775033680102693L));
      f.add(new ZkmKeys(4348756670883899580L));
      f.add(new ZkmKeys(3284741668808602163L));
      f.add(new ZkmKeys(-1366747324598320751L));
      f.add(new ZkmKeys(5969042235931298734L));
      f.add(new ZkmKeys(-7309931568486412159L));
      f.add(new ZkmKeys(-2276418411026531524L));
      f.add(new ZkmKeys(3008445574707698319L));
      f.add(new ZkmKeys(-6105768621362886394L));
      f.add(new ZkmKeys(-1752001191030842659L));
      f.add(new ZkmKeys(5742893823541815379L));
      f.add(new ZkmKeys(6830872243600126040L));
      f.add(new ZkmKeys(5553263929140726542L));
      f.add(new ZkmKeys(-7669351931755919197L));
      f.add(new ZkmKeys(493670705089812749L));
      f.add(new ZkmKeys(-6226995989486169766L));
      f.add(new ZkmKeys(4078924659859698258L));
      f.add(new ZkmKeys(4505069767165075994L));
      f.add(new ZkmKeys(6219667972112393113L));
      f.add(new ZkmKeys(-2108401850094056806L));
      f.add(new ZkmKeys(4371215251903158568L));
      f.add(new ZkmKeys(3739574027536468805L));
      f.add(new ZkmKeys(3261324597179618214L));
      f.add(new ZkmKeys(5392180027064088975L));
      f.add(new ZkmKeys(4454622920106559962L));
      f.add(new ZkmKeys(7647712295142316879L));
      f.add(new ZkmKeys(6581374943146330629L));
      e = (int[])e.clone();
      f.add(new ZkmKeys(608860752646549708L));
      f.add(new ZkmKeys(1538798238444614461L));
      f.add(new ZkmKeys(-8081837210911175705L));
      f.add(new ZkmKeys(-2873426191712093508L));
      f.add(new ZkmKeys(1425765305400671145L));
      f.add(new ZkmKeys(-6032862041737548901L));
      f.add(new ZkmKeys(-5031209178975360529L));
      f.add(new ZkmKeys(-2130819433706823634L));
      f.add(new ZkmKeys(3672755009724228347L));
      f.add(new ZkmKeys(2176777679379026503L));
      f.add(new ZkmKeys(-6096895076570390175L));
      f.add(new ZkmKeys(-3819744630297132645L));
      f.add(new ZkmKeys(7988634388383937423L));
      f.add(new ZkmKeys(-3841071145042615325L));
      f.add(new ZkmKeys(602495342715814291L));
      f.add(new ZkmKeys(-8826204485530806057L));
      f.add(new ZkmKeys(-7762813860896029829L));
      f.add(new ZkmKeys(-1245113724686114123L));
      f.add(new ZkmKeys(7898240124449337723L));
      f.add(new ZkmKeys(7125963512885261275L));
      f.add(new ZkmKeys(5726379953351961256L));
      f.add(new ZkmKeys(-171139135293284344L));
      f.add(new ZkmKeys(-9101548075634680991L));
      f.add(new ZkmKeys(2333831746626374287L));
      f.add(new ZkmKeys(-895729255971204201L));
      f.add(new ZkmKeys(-976544416530503533L));
      f.add(new ZkmKeys(1684404588941759152L));
      f.add(new ZkmKeys(-1469595874274750357L));
      f.add(new ZkmKeys(-3588882885680410582L));
      f.add(new ZkmKeys(-7289088166177449047L));
      f.add(new ZkmKeys(916101569826183192L));
      f.add(new ZkmKeys(-2382107576103423224L));
      f.add(new ZkmKeys(-4673090243979187240L));
      f.add(new ZkmKeys(-89143370106587129L));
      f.add(new ZkmKeys(-6992882141304974779L));
      f.add(new ZkmKeys(-5911674236868296275L));
      f.add(new ZkmKeys(154941842025413497L));
      f.add(new ZkmKeys(-2623286960068527544L));
      f.add(new ZkmKeys(7596142479218323518L));
      f.add(new ZkmKeys(-5874615598217813543L));
      f.add(new ZkmKeys(5251578368840675381L));
      f.add(new ZkmKeys(7226668089153471440L));
      f.add(new ZkmKeys(7228352824097221453L));
      f.add(new ZkmKeys(6395111095357506232L));
      f.add(new ZkmKeys(-8896427325463506235L));
      f.add(new ZkmKeys(956510549328494900L));
      f.add(new ZkmKeys(-7050784446973400233L));
      f.add(new ZkmKeys(1423589833822905070L));
      f.add(new ZkmKeys(-8227973959660176415L));
      f.add(new ZkmKeys(-775621862714707268L));
      f.add(new ZkmKeys(-3189176134516626789L));
      f.add(new ZkmKeys(8223392627643590765L));
      f.add(new ZkmKeys(6278320564454185650L));
      f.add(new ZkmKeys(5742872273400515309L));
      f.add(new ZkmKeys(-2060310101416202232L));
      f.add(new ZkmKeys(-4680627010046598158L));
      f.add(new ZkmKeys(1023884564741065131L));
      f.add(new ZkmKeys(7597168860186383317L));
      f.add(new ZkmKeys(-1890864611976729727L));
      f.add(new ZkmKeys(-9047916496645651539L));
      f.add(new ZkmKeys(-4513323427236048398L));
      f.add(new ZkmKeys(3600246587182389746L));
      f.add(new ZkmKeys(8750042503746468331L));
      f.add(new ZkmKeys(-1543717464365933853L));
      f.add(new ZkmKeys(3883026228309512858L));
      f.add(new ZkmKeys(2449390285703664007L));
      f.add(new ZkmKeys(-8428040776993547857L));
      f.add(new ZkmKeys(-6849426053698936090L));
      f.add(new ZkmKeys(236111096870521800L));
      f.add(new ZkmKeys(-546016628289526915L));
      f.add(new ZkmKeys(-6303022269970769920L));
      f.add(new ZkmKeys(-7382960844578875043L));
      f.add(new ZkmKeys(-4274039698898683231L));
      f.add(new ZkmKeys(8774048802550989605L));
      f.add(new ZkmKeys(-8197277401836770463L));
      f.add(new ZkmKeys(7131039254850837298L));
      f.add(new ZkmKeys(7162059691690082474L));
      f.add(new ZkmKeys(5445545408304861906L));
      f.add(new ZkmKeys(6165297140185043548L));
      f.add(new ZkmKeys(8491844950230082112L));
      f.add(new ZkmKeys(-9048600841373027506L));
      f.add(new ZkmKeys(7331052777466946079L));
      f.add(new ZkmKeys(-7974792278622334310L));
      f.add(new ZkmKeys(1851897920727020158L));
      f.add(new ZkmKeys(647012124564958138L));
      f.add(new ZkmKeys(-3349776039184715274L));
      f.add(new ZkmKeys(-2493242033562508475L));
      f.add(new ZkmKeys(-7711990714280595072L));
      f.add(new ZkmKeys(-8770427409486814749L));
      f.add(new ZkmKeys(8590082680028387863L));
      f.add(new ZkmKeys(7704112924281718998L));
      f.add(new ZkmKeys(-4636932420208600529L));
      f.add(new ZkmKeys(3373844253055208293L));
      f.add(new ZkmKeys(879290301398794497L));
      f.add(new ZkmKeys(6771183147627350351L));
      f.add(new ZkmKeys(-6774554040813895461L));
      f.add(new ZkmKeys(-4042091323860010679L));
      f.add(new ZkmKeys(3921972087042517177L));
      f.add(new ZkmKeys(7704630527889764392L));
      f.add(new ZkmKeys(6025408478554948365L));
      f.add(new ZkmKeys(1806441722636476589L));
      f.add(new ZkmKeys(-2468740075461498699L));
      f.add(new ZkmKeys(2473940556339730464L));
      f.add(new ZkmKeys(-6876086771454298037L));
      f.add(new ZkmKeys(-3923318188139706271L));
      f.add(new ZkmKeys(-3095288446096147982L));
      f.add(new ZkmKeys(7476314845465102474L));
      f.add(new ZkmKeys(2693992450249730698L));
      f.add(new ZkmKeys(6798296220584569015L));
      f.add(new ZkmKeys(-263015396240753888L));
      f.add(new ZkmKeys(-8522852323897290182L));
      f.add(new ZkmKeys(-8707585951383918182L));
      f.add(new ZkmKeys(1793043357368871393L));
      e = (int[])e.clone();
      f.add(new ZkmKeys(-3461444197283686251L));
      f.add(new ZkmKeys(4807134143955873976L));
      f.add(new ZkmKeys(-7851523042461326355L));
      f.add(new ZkmKeys(-4065195857643761629L));
      f.add(new ZkmKeys(-962267810821605063L));
      f.add(new ZkmKeys(-4399503782660295795L));
      f.add(new ZkmKeys(6000658789620351893L));
      f.add(new ZkmKeys(5930943603338078281L));
      f.add(new ZkmKeys(-6460167808939828363L));
      f.add(new ZkmKeys(3677058147000902643L));
      f.add(new ZkmKeys(-614831722291944510L));
      f.add(new ZkmKeys(8351172280151950120L));
      f.add(new ZkmKeys(-7943475931941527079L));
      f.add(new ZkmKeys(6924420613225529461L));
      f.add(new ZkmKeys(-3164286838814010445L));
      f.add(new ZkmKeys(2387984159737788869L));
      f.add(new ZkmKeys(6296526994600300710L));
      f.add(new ZkmKeys(-3960255625547154460L));
      f.add(new ZkmKeys(-5931328561424878740L));
      f.add(new ZkmKeys(775483755236382843L));
      f.add(new ZkmKeys(555207221266756045L));
      f.add(new ZkmKeys(-6180053069919931730L));
      f.add(new ZkmKeys(-5868897976346136455L));
      f.add(new ZkmKeys(-6892037171991958683L));
      f.add(new ZkmKeys(-2702331895420141159L));
      f.add(new ZkmKeys(-7049658542771590313L));
      f.add(new ZkmKeys(3836764684142074400L));
      f.add(new ZkmKeys(-2430506146446982598L));
      f.add(new ZkmKeys(-5054634719524648199L));
      f.add(new ZkmKeys(1663703395699119039L));
      f.add(new ZkmKeys(-5067829650740174113L));
      f.add(new ZkmKeys(9046614835890905939L));
      f.add(new ZkmKeys(-8539715827806676470L));
      f.add(new ZkmKeys(7638910293920498625L));
      f.add(new ZkmKeys(-890844131937586764L));
      f.add(new ZkmKeys(-40926949414788990L));
      f.add(new ZkmKeys(-249619939395792590L));
      f.add(new ZkmKeys(-5488532672172322287L));
      f.add(new ZkmKeys(7165896214640010073L));
      f.add(new ZkmKeys(-4502871246851628471L));
      f.add(new ZkmKeys(1057197757231714461L));
      f.add(new ZkmKeys(-5149459003909355409L));
      f.add(new ZkmKeys(8130479026037953235L));
      f.add(new ZkmKeys(-2314626588458818688L));
      f.add(new ZkmKeys(2014628986125224236L));
      f.add(new ZkmKeys(-5613942524412022476L));
      f.add(new ZkmKeys(5866667126253722049L));
      f.add(new ZkmKeys(-2913000258076454157L));
      f.add(new ZkmKeys(8620437639820489328L));
      f.add(new ZkmKeys(-6780100961510250167L));
      f.add(new ZkmKeys(-796713972145396825L));
      f.add(new ZkmKeys(644930133360703803L));
      f.add(new ZkmKeys(-1549773655059154331L));
      f.add(new ZkmKeys(-7350078351620084816L));
      f.add(new ZkmKeys(4818604021385417700L));
      f.add(new ZkmKeys(-221343573218790706L));
      f.add(new ZkmKeys(-1889898962785044114L));
      f.add(new ZkmKeys(6296924403782699581L));
      f.add(new ZkmKeys(-9004955946749105357L));
      f.add(new ZkmKeys(-4846361370405932371L));
      f.add(new ZkmKeys(-7996156535800645394L));
      f.add(new ZkmKeys(5551066507764841140L));
      f.add(new ZkmKeys(4938234868968730638L));
      f.add(new ZkmKeys(2627896352292637460L));
      f.add(new ZkmKeys(-1261380406303782218L));
      f.add(new ZkmKeys(-2443570207869448009L));
      f.add(new ZkmKeys(504102662427450195L));
      f.add(new ZkmKeys(-6678913000451533907L));
      f.add(new ZkmKeys(4009403957431687712L));
      f.add(new ZkmKeys(-4046554540099610410L));
      f.add(new ZkmKeys(8455968085672143418L));
      f.add(new ZkmKeys(-7502468080395020283L));
      f.add(new ZkmKeys(5785574354803440332L));
      f.add(new ZkmKeys(-5074254936501161215L));
      f.add(new ZkmKeys(9138837906838935647L));
      f.add(new ZkmKeys(2299326895209980379L));
      f.add(new ZkmKeys(-4495722723204849033L));
      f.add(new ZkmKeys(-6625577925131441364L));
      f.add(new ZkmKeys(-4157507042735973415L));
      f.add(new ZkmKeys(-2037571222128627323L));
      f.add(new ZkmKeys(4274420803671488621L));
      f.add(new ZkmKeys(1635418645170012449L));
      f.add(new ZkmKeys(5802230829173787020L));
      f.add(new ZkmKeys(8095036005042534498L));
      f.add(new ZkmKeys(-7284792174324526299L));
      f.add(new ZkmKeys(-4766145518928395912L));
      f.add(new ZkmKeys(-6095554112240969106L));
      f.add(new ZkmKeys(-4355436095819383999L));
      f.add(new ZkmKeys(-3058937899006249991L));
      f.add(new ZkmKeys(-3796035834697776927L));
      f.add(new ZkmKeys(5247594128149877503L));
      f.add(new ZkmKeys(-8409874921317024892L));
      f.add(new ZkmKeys(3716267312241758650L));
      f.add(new ZkmKeys(3065980389560613012L));
      f.add(new ZkmKeys(3442026256840821672L));
      f.add(new ZkmKeys(-2823535468636067211L));
      f.add(new ZkmKeys(-7315332090600932682L));
      f.add(new ZkmKeys(-2990743966277864566L));
      f.add(new ZkmKeys(4472474823055175932L));
      f.add(new ZkmKeys(2879839360050330083L));
      f.add(new ZkmKeys(-6649476437794588236L));
      f.add(new ZkmKeys(-5226147388985197716L));
      f.add(new ZkmKeys(7477532025538480500L));
      f.add(new ZkmKeys(8652583375531886785L));
      f.add(new ZkmKeys(2833144062562167754L));
      f.add(new ZkmKeys(580051112537805436L));
      f.add(new ZkmKeys(-6351101948791092679L));
      f.add(new ZkmKeys(6582197283738003729L));
      f.add(new ZkmKeys(-2137250433187810699L));
      f.add(new ZkmKeys(-7857679624898440245L));
      f.add(new ZkmKeys(-5791304132001610891L));
      f.add(new ZkmKeys(2927705527638476828L));
      f.add(new ZkmKeys(110438609995895792L));
      f.add(new ZkmKeys(3474619570986944781L));
      f.add(new ZkmKeys(6694981521877039471L));
      f.add(new ZkmKeys(5418020031863583610L));
      f.add(new ZkmKeys(7475088522210527929L));
      f.add(new ZkmKeys(-254039018689553975L));
      f.add(new ZkmKeys(-584711976317122436L));
      f.add(new ZkmKeys(4016922054495300472L));
      f.add(new ZkmKeys(3753346792467185864L));
      f.add(new ZkmKeys(-4079230330302025082L));
      f.add(new ZkmKeys(7469239838727406077L));
      f.add(new ZkmKeys(2353014155419683586L));
      f.add(new ZkmKeys(8130064760272277829L));
      f.add(new ZkmKeys(-3317623972247567535L));
      f.add(new ZkmKeys(3907142966471571796L));
      f.add(new ZkmKeys(-493223042111205156L));
      f.add(new ZkmKeys(3927912478069838701L));
      f.add(new ZkmKeys(-7499718039606201922L));
      f.add(new ZkmKeys(-2172167981487173375L));
      f.add(new ZkmKeys(3775568098772388556L));
      f.add(new ZkmKeys(8289805484958823116L));
      f.add(new ZkmKeys(-7233543691467113983L));
      f.add(new ZkmKeys(-2867477303226726063L));
      f.add(new ZkmKeys(-1210842500021591605L));
      f.add(new ZkmKeys(-3628488169320977534L));
      f.add(new ZkmKeys(691715375450339353L));
      f.add(new ZkmKeys(-7475672001634321944L));
      f.add(new ZkmKeys(-5074867329716098738L));
      f.add(new ZkmKeys(8989836948994075458L));
      f.add(new ZkmKeys(3344528479587312577L));
      f.add(new ZkmKeys(-5489112704677463941L));
      f.add(new ZkmKeys(5682906033623557023L));
      e = new int[]{
         -45,
         -30,
         -49,
         -13,
         -4,
         -55,
         -51,
         -45,
         4,
         -32,
         -36,
         -37,
         -1,
         1,
         -41,
         -29,
         13,
         -30,
         -17,
         -17,
         -4,
         -37,
         -5,
         -16,
         4,
         -36,
         -6,
         5,
         -22,
         -14,
         -12,
         30,
         6,
         -16,
         -19,
         17,
         17,
         -1,
         1,
         16,
         -16,
         32,
         12,
         14,
         29,
         45,
         36,
         30,
         37,
         16,
         22,
         49,
         45,
         19,
         -8,
         41,
         16,
         51,
         37,
         -4,
         55,
         36,
         8,
         4
      };
   }
}
