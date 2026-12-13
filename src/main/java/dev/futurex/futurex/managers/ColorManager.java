package dev.futurex.futurex.managers;

import java.awt.Color;
import java.util.HashMap;
import java.util.List;

public class ColorManager {
   public HashMap<Class<?>, Color> abstractColorRegistry = new HashMap<>();
   public HashMap<String, Color> colorRegistry = new HashMap<>();

   public void registerAbstractColor(Class<?> clazz, Color color) {
      this.abstractColorRegistry.put(clazz, color);
   }

   public void registerAbstractColorList(List<Class<?>> clazz, Color color) {
      for (Class<?> aClass : clazz) {
         this.abstractColorRegistry.put(aClass, color);
      }
   }

   public void registerColor(String identifier, Color color) {
      this.colorRegistry.put(identifier, color);
   }

   public void registerColorList(List<String> identifiers, Color color) {
      for (String identifier : identifiers) {
         this.colorRegistry.put(identifier, color);
      }
   }
}
