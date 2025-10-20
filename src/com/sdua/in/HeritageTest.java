package com.sdua.in;

/**
 * 测试类，运行整个系统
 * 小白理解：主程序入口，创建遗产对象并测试功能，体现多态
 */
public class HeritageTest {
    public static void main(String[] args) {
        // 1. 创建不同类型的遗产对象（多态：父类引用指向子类对象）
        HeritageService luoyang = new Building(
                "B001", "洛阳龙门石窟", "河南洛阳", 494, "石窟建筑"
        );
        HeritageService shanxi = new Document(
                "D001", "《永乐大典》副本", "山西太原", 1403, "古籍"
        );
        HeritageService henan = new Artwork(
                "A001", "唐三彩马", "河南郑州", 650, "陶瓷"
        );

        // 2. 统一调用方法（多态：同一方法，不同子类有不同实现）
        System.out.println("=== 黄河流域文化遗产数字档案系统 ===");
        luoyang.showInfo();   // 调用建筑的showInfo()
        shanxi.showInfo();    // 调用文献的showInfo()
        henan.showInfo();     // 调用艺术品的showInfo()

        // 3. 使用instanceof关键字（判断对象的实际类型）
        if (luoyang instanceof Building) {
            // 先判断类型，再安全转型（避免直接转型可能出现的错误）
            Building luoyangBuilding = (Building) luoyang;
            System.out.println("\n提示：" + luoyangBuilding.getName() + " 是建筑遗产，类型验证通过");
        } else {
            System.out.println("\n提示：该遗产不是建筑类型");
        }

// 4. 测试setter方法的验证功能（修改年份为负数，看是否报错）
// 先判断是否能转型，再执行操作（小白重点：转型前必须确认类型，否则会报错）
        if (luoyang instanceof Building) {
            Building longmen = (Building) luoyang; // 安全转型
            System.out.println("\n尝试修改[" + longmen.getName() + "]的年份为-494：");
            longmen.setYear(-494); // 非法年份，会提示修改失败

            // 补充：测试合法年份修改
            System.out.println("尝试修改[" + longmen.getName() + "]的年份为493：");
            longmen.setYear(493); // 合法年份，修改成功
            System.out.println("修改后年份：" + longmen.getYear());
        } else {
            System.out.println("\n无法修改年份：该对象不是建筑类型，不能转型为Building");
        }
    }
}