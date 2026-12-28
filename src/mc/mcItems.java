package mc;

import arc.graphics.Color;
import arc.struct.Seq;
import mindustry.type.Item;

public class mcItems {
    
    public static Item
    item_planks, item_cobblestone, item_raw_iron, item_iron, item_diamond, item_decay_arrow,
    item_harming_arrow, item_poison_arrow, item_slowness_arrow, item_weakness_arrow,
    item_arrow, item_iron_arrow, item_diamond_arrow, item_blaze_powder, item_coal,
    item_emerald, item_enchanted_arrow, item_feather, item_flint, item_glass,
    item_gravel, item_gunpowder, item_nether_wart, item_obsidian, item_potion_harming,
    item_potion_decay, item_potion_slowness, item_potion_weakness, item_potion_poison,
    item_redstone, item_sand, item_tnt;

    public static void load(){

        item_planks = new Item("item-planks", Color.valueOf("e0b28d")){{
            cost = 1;
        }};
        item_cobblestone = new Item("item-cobblestone", Color.valueOf("95abd9")){{
            cost = 1.2f;
            name: Cobblestone
            hardness: 0
            lowPriority: true
            research: item_planks
        }};

        item_arrow = new Item("item-arrow", Color.valueOf("95abd9")){{
            cost = 1;
        }};
        
        item_blaze_powder = new Item("item-blaze-powder", Color.valueOf("95abd9")){{
            cost = 1;
        }};

        item_coal = new Item("item-coal", Color.valueOf("95abd9")){{
            cost = 1;
            name: Coal
flammability: 0.5
hardness: 1
research: item_cobblestone
        }};

        item_diamond = new Item("item-diamond", Color.valueOf("95abd9")){{
            cost = 1;
            name: Diamond
hardness: 4
research: item_iron
        }};

        item_emerald = new Item("item-emerald", Color.valueOf("95abd9")){{
            cost = 1;
        }};

        item_feather = new Item("item-feather", Color.valueOf("95abd9")){{
            cost = 1;
        }};

        item_flint = new Item("item-flint", Color.valueOf("95abd9")){{
            cost = 1;
        }};

        item_glass = new Item("item-glass", Color.valueOf("95abd9")){{
            cost = 1;
        }};

        item_gravel = new Item("item-gravel", Color.valueOf("95abd9")){{
            cost = 1;
        }};

        item_gunpowder = new Item("item-gunpowder", Color.valueOf("95abd9")){{
            cost = 1;
        }};

        item_iron = new Item("item-iron", Color.valueOf("95abd9")){{
            cost = 1;
        }};

        item_nether_wart = new Item("item-nether-wart", Color.valueOf("95abd9")){{
            cost = 1;
        }};

        item_obsidian = new Item("item-obsidian", Color.valueOf("95abd9")){{
            cost = 1;
        }};

        item_potion_decay = new Item("item-potion-decay", Color.valueOf("95abd9")){{
            cost = 1;
        }};

        item_potion_harming = new Item("item-potion-harming", Color.valueOf("95abd9")){{
            cost = 1;
        }};

        item_potion_poison = new Item("item-potion-poision", Color.valueOf("95abd9")){{
            cost = 1;
        }};

        item_potion_slowness = new Item("item-potion-slowness", Color.valueOf("95abd9")){{
            cost = 1;
        }};

        item_potion_weakness = new Item("item-potion-weakness", Color.valueOf("95abd9")){{
            cost = 1;
        }};

        item_raw_iron = new Item("item-raw-iron", Color.valueOf("95abd9")){{
            cost = 1;
            name: Raw Iron
hardness: 3
research: item_coal
        }};

        item_redstone = new Item("item-redstone", Color.valueOf("95abd9")){{
            cost = 1;
        }};

        item_sand = new Item("item-sand", Color.valueOf("95abd9")){{
            cost = 1;
        }};

        item_tnt = new Item("item-tnt", Color.valueOf("95abd9")){{
            cost = 1;
        }};
       // Seq<Item> heavyIndustry = Seq.with(tenbris, motis, shadesteel, elnarDust, annealedSilver, glassMallows, iampsi, quartzStrata, likestoneSediments, cruciblePlating, aspectPipe);
      //  heavyIndustry.each(i -> i.databaseTag = "heavy-industry");
      //  Seq<Item> arsenal = Seq.with(aspectBomb, gunpowder);
       // arsenal.each(i -> i.databaseTag = "arsenal");
       // Seq<Item> meldological = Seq.with(meldShard, larvalPlating, stonyParticulate);
       // meldological.each(i -> i.databaseTag = "meldy");
    };
}