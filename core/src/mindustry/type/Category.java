package mindustry.type;

import arc.struct.Seq;

public class Category{
    /** Offensive turrets. */
    public static final Category turret = new Category("turret"),
    /** Blocks that produce raw resources, such as drills. */
    production = new Category("production"),
    /** Blocks that move items around. */
    distribution = new Category("distribution"),
    /** Blocks that move liquids around. */
    liquid = new Category("liquid"),
    /** Blocks that generate or transport power. */
    power = new Category("power"),
    /** Walls and other defensive structures. */
    defense = new Category("defense"),
    /** Blocks that craft things. */
    crafting = new Category("crafting"),
    /** Blocks that create units. */
    units = new Category("units"),
    /** Things for storage or passive effects. */
    effect = new Category("effect"),
    /** Blocks related to logic. */
    logic = new Category("logic");

    public static final Seq<Category> all = new Seq<>();
    public static Category[] tempAll = new Category[0];

    private static int lastOrd = 0;

    public final String name;

    public final int ordinal;

    public Category(String name){
        this.name = name;
        this.ordinal = lastOrd++;
        all.add(this);
        tempAll = all.toArray();
    }

    public Category prev(){
        return all.get((ordinal() - 1 + all.size) % all.size);
    }

    public Category next(){
        return all.get((ordinal() + 1) % all.size);
    }

    public String name(){
        return this.name;
    }

    public int ordinal(){
        return ordinal;
    }

    public static Category[] values(){
        return tempAll;
    }
}
