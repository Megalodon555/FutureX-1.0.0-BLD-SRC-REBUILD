package dev.futurex.futurex.managers;

import dev.futurex.futurex.mixin.MixinInterface;

public class AnimationManager implements MixinInterface {
   public int time;
   public boolean initialState;
   public AnimationManager.State previousState = AnimationManager.State.Static;
   public AnimationManager.State currentState = AnimationManager.State.Static;
   public long currentStateStart = 0L;

   public AnimationManager(int time, boolean initialState) {
      this.time = time;
      this.initialState = initialState;
      if (initialState) {
         this.previousState = AnimationManager.State.Expanding;
      }
   }

   public void tick() {
      if (this.currentState != AnimationManager.State.Static && System.currentTimeMillis() - this.currentStateStart > this.time) {
         this.previousState = this.currentState;
         this.currentState = AnimationManager.State.Static;
         if (this.previousState == AnimationManager.State.Retracting) {
            this.initialState = false;
         }
      }
   }

   public double getAnimationFactor() {
      if (this.currentState == AnimationManager.State.Expanding) {
         return (double)(System.currentTimeMillis() - this.currentStateStart) / this.time;
      } else if (this.currentState == AnimationManager.State.Retracting) {
         return (double)(this.time - (System.currentTimeMillis() - this.currentStateStart)) / this.time;
      } else {
         return this.previousState == AnimationManager.State.Expanding ? 1.0 : 0.0;
      }
   }

   public boolean getState() {
      return this.initialState;
   }

   public void setState(boolean value) {
      if (value) {
         this.currentState = AnimationManager.State.Expanding;
         this.initialState = true;
      } else {
         this.currentState = AnimationManager.State.Retracting;
      }

      this.currentStateStart = System.currentTimeMillis();
   }

   public void setStateHard(boolean value) {
      if (value) {
         this.currentState = AnimationManager.State.Expanding;
         this.initialState = true;
         this.currentStateStart = System.currentTimeMillis();
      } else {
         this.previousState = AnimationManager.State.Retracting;
         this.currentState = AnimationManager.State.Static;
         this.initialState = false;
      }
   }

   public void toggle() {
      this.setState(!this.getState());
   }

   public static enum State {
      Expanding,
      Retracting,
      Static;
   }
}
