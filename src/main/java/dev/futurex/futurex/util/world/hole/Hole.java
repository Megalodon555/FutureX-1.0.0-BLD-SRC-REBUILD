package dev.futurex.futurex.util.world.hole;

import net.minecraft.util.math.BlockPos;

public class Hole {
   public Hole.Type type;
   public Hole.Facing facing;
   public BlockPos hole;
   public BlockPos offset;

   public Hole(Hole.Type type, Hole.Facing facing, BlockPos hole, BlockPos offset) {
      this.type = type;
      this.facing = facing;
      this.hole = hole;
      this.offset = offset;
   }

   public Hole(Hole.Type type, Hole.Facing facing, BlockPos hole) {
      this.type = type;
      this.facing = facing;
      this.hole = hole;
   }

   public Hole.Facing opposite() {
      if (this.facing == Hole.Facing.West) {
         return Hole.Facing.East;
      } else if (this.facing == Hole.Facing.East) {
         return Hole.Facing.West;
      } else if (this.facing == Hole.Facing.North) {
         return Hole.Facing.South;
      } else {
         return this.facing == Hole.Facing.South ? Hole.Facing.North : Hole.Facing.None;
      }
   }

   public static enum Facing {
      West,
      South,
      North,
      East,
      None;
   }

   public static enum Type {
      Obsidian,
      Bedrock,
      Double;
   }
}
