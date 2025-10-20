package com.sdua.in;

/**
 * 建筑遗产子类，继承Heritage
 * 小白理解：具体遗产类型，重写父类的抽象方法，实现自己的逻辑
 */
public class Building extends Heritage {
    // 建筑特有属性（如：建筑类型：宫殿、古城墙）
    private String buildingType;

    // 子类构造方法（必须调用父类构造，用super关键字）
    public Building(String id, String name, String location, int year, String buildingType) {
        super(id, name, location, year); // 调用父类构造，初始化公共属性
        this.buildingType = buildingType;
    }

    // 重写：计算建筑遗产的保护等级（按年份判断）
    @Override
    public String calculateLevel() {
        if (getYear() > 1000) { // 父类的getYear()方法获取年份
            return "国家级保护遗产";
        } else {
            return "省级保护遗产";
        }
    }

    // 重写：展示建筑遗产详细信息
    @Override
    public void showInfo() {
        System.out.println("=== 建筑遗产信息 ===");
        System.out.println("编号：" + getId());
        System.out.println("名称：" + getName());
        System.out.println("地区：" + getLocation());
        System.out.println("建造年份：" + getYear());
        System.out.println("建筑类型：" + buildingType);
        System.out.println("保护等级：" + calculateLevel());
        System.out.println("-------------------");
    }
}