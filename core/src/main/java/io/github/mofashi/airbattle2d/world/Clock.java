package io.github.mofashi.airbattle2d.world;

/**
 * 倒计时
 */
public class Clock {
    public float time;      // 倒计时总时长
    private float left;       // 剩余时长

    /**
     * 默认以0剩余时间初始化，需要倒计时请首先refresh.
     * @param time 倒计时总时长
     */
    public Clock(float time) {
        this.time = time;
        this.left = 0.f;
    }

    public void step(float dt) {
        left -= dt;
    }

    public float getLeft() {
        return left;
    }

    public boolean isOver() {
        return left <= 0;
    }

    public void refresh() {
        left = time;
    }
}
