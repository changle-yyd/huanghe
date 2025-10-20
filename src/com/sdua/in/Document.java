package com.sdua.in;

/**
 * 文献遗产子类，继承Heritage
 */
public class Document extends Heritage {
    // 文献特有属性（如：文献类型：古籍、书信）
    private String docType;

    // 子类构造方法
    public Document(String id, String name, String location, int year, String docType) {
        super(id, name, location, year);
        this.docType = docType;
    }

    // 重写：计算文献遗产的保护等级（按年份判断，逻辑与建筑不同）
    @Override
    public String calculateLevel() {
        if (getYear() > 500) {
            return "国家级保护遗产";
        } else {
            return "市级保护遗产";
        }
    }

    // 重写：展示文献遗产详细信息
    @Override
    public void showInfo() {
        System.out.println("=== 文献遗产信息 ===");
        System.out.println("编号：" + getId());
        System.out.println("名称：" + getName());
        System.out.println("地区：" + getLocation());
        System.out.println("创作年份：" + getYear());
        System.out.println("文献类型：" + docType);
        System.out.println("保护等级：" + calculateLevel());
        System.out.println("-------------------");
    }
}