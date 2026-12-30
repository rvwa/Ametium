package com.ametium;

public enum TooltipCorner {
   TopLeft(0, 0),
   TopRight(8, 0),
   BottomLeft(0, 8),
   BottomRight(8, 8),
   Center(4, 4);

   final int X;
   final int Q;

   private TooltipCorner(int var3, int var4) {
      this.X = var3;
      this.Q = var4;
   }
}
