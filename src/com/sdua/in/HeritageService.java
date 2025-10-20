package com.sdua.in;
    /**
     * 文化遗产服务接口，定义标准操作
     * 小白理解：接口是"规则"，所有遗产都要按这个规则实现功能
     */
    public interface HeritageService {
        // 计算保护等级（如：国家级、省级）
        String calculateLevel();
        // 展示遗产详细信息
        void showInfo();
    }
