package mc.content;

import arc.graphics.Color;
import arc.struct.Seq;
import mindustry.type.Item;

public class mcItems {
    
    public static Item
    item_ind0b_cobblestone, item_ind0a_planks;

    public static void load(){

        item_ind0b_cobblestone = new Item("cobblestone", Color.valueOf("e0b28d")){{
            cost = 1;
        }};
        item_ind0a_planks = new Item("planks", Color.valueOf("95abd9")){{
            cost = 1.2f;
        }};
        

       // Seq<Item> heavyIndustry = Seq.with(tenbris, motis, shadesteel, elnarDust, annealedSilver, glassMallows, iampsi, quartzStrata, likestoneSediments, cruciblePlating, aspectPipe);
      //  heavyIndustry.each(i -> i.databaseTag = "heavy-industry");
      //  Seq<Item> arsenal = Seq.with(aspectBomb, gunpowder);
       // arsenal.each(i -> i.databaseTag = "arsenal");
       // Seq<Item> meldological = Seq.with(meldShard, larvalPlating, stonyParticulate);
       // meldological.each(i -> i.databaseTag = "meldy");
    };
}