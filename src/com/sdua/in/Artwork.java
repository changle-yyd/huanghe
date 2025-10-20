package com.sdua.in;

/**
 * 艺术品遗产子类，继承Heritage
 */
public class Artwork extends Heritage {
    // 艺术品特有属性（如：材质：陶瓷、青铜）
    private String material;

    // 子类构造方法
    public Artwork(String id, String name, String location, int year, String material) {
        super(id, name, location, year);
        this.material = material;
    }

    // 重写：计算艺术品遗产的保护等级
    @Override
    public String calculateLevel() {
        if (getYear() > 800) {
            return "国家级保护遗产";
        } else {
            return "省级保护遗产";
        }
    }

    // 重写：展示艺术品遗产详细信息
    @Override
    public void showInfo() {
        System.out.println("=== 艺术品遗产信息 ===");
        System.out.println("编号：" + getId());
        System.out.println("名称：" + getName());
        System.out.println("地区：" + getLocation());
        System.out.println("创作年份：" + getYear());
        System.out.println("材质：" + material);
        System.out.println("保护等级：" + calculateLevel());
        System.out.println("-------------------");
    }
}