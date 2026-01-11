package fr.bts.iris.slam.systems;

import fr.bts.iris.slam.capabilities.Enchantable;

public class FireEnchantment implements Enchantable{
   private final int value;
   private final String prefix = "Flaming";
   private Enchantable next;
   public FireEnchantment(int value){
       if (value < 0 ) {
           throw new IllegalArgumentException ("Fire value cannot be negative");
       }
      this.value=value;
   }
   @Override
   public int modifyValue(int baseValue){
       int newValue = baseValue + value;
       if (next!=null)
       {
           return next.modifyValue(newValue);
       }
       return newValue;
   }
   @Override
   public String modifyName(String baseName)
   {
       String newName= prefix +" "+ baseName;
       if (next!=null)
       {
           return  next.modifyName(baseName);
       }
       return newName;
   }
   @Override
  public void setNext(Enchantable next){
       this.next = next;
   }

}
