package dev.futurex.futurex.util.world;

import dev.futurex.futurex.mixin.MixinInterface;

public class Timer implements MixinInterface {
   public long time = -1L;

   public long getMS(long time) {
      return time / 1000000L;
   }

   public boolean passed(long time, Timer.Format format) {
      switch (format) {
         case System:
            return this.getMS(System.nanoTime() - this.time) >= time;
         case Ticks:
            return mc.field_71439_g.field_70173_aa % (int)time == 0;
         default:
            return true;
      }
   }

   public boolean reach(long time, Timer.Format format) {
      switch (format) {
         case System:
            return this.getMS(System.nanoTime() - this.time) <= time;
         case Ticks:
            return mc.field_71439_g.field_70173_aa % (int)time != 0;
         default:
            return true;
      }
   }

   public boolean sleep(long time) {
      if (System.nanoTime() / 1000000L - time >= time) {
         this.reset();
         return true;
      } else {
         return false;
      }
   }

   public void reset() {
      this.time = System.nanoTime();
   }

   public static enum Format {
      System,
      Ticks;
   }
}
