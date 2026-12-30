package com.ametium;

import com.mojang.blaze3d.buffers.GpuBuffer;

public record NametagBuffers() {
   private final GpuBuffer g8;
   private final GpuBuffer gw;

   NametagBuffers(GpuBuffer var1, GpuBuffer var2) {
      this.g8 = var1;
      this.gw = var2;
   }
}
