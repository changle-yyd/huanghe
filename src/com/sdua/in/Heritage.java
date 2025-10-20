package com.sdua.in;

/**
 * 文化遗产抽象基类，封装公共属性和方法
 * 小白理解：抽象类是"模板"，包含所有遗产共有的东西，不能直接创建对象
 */
public abstract class Heritage implements HeritageService {
    // 私有属性（封装：外部不能直接修改，只能通过get/set方法）
    private String id;       // 遗产编号
    private String name;     // 遗产名称
    private String location; // 所在地区（如：河南洛阳）
    private int year;        // 建造/创作年份

    // 构造方法（创建子类对象时，先执行父类构造）
    public Heritage(String id, String name, String location, int year) {
        this.id = id;
        this.name = name;
        this.location = location;
        // 调用验证方法，确保年份合法
        if (validateYear(year)) {
            this.year = year;
        } else {
            this.year = 0; // 非法年份设为0
            System.out.println("年份不合法（需为正数），已设为默认值0");
        }
    }

    // 封装：getter方法（获取私有属性值）
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public int getYear() {
        return year;
    }

    // 封装：setter方法（修改私有属性值，带数据验证）
    public void setYear(int year) {
        if (validateYear(year)) {
            this.year = year;
        } else {
            System.out.println("年份不合法，修改失败");
        }
    }

    // 私有验证方法（仅内部使用，验证年份是否为正数）
    private boolean validateYear(int year) {
        return year > 0;
    }

    // 抽象方法（子类必须重写，因为每个遗产计算等级的逻辑不同）
    @Override
    public abstract String calculateLevel();

    // 抽象方法（子类必须重写，展示的信息不同）
    @Override
    public abstract void showInfo();
}
