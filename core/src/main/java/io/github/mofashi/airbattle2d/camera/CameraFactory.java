package io.github.mofashi.airbattle2d.camera;


import com.badlogic.gdx.Input;

/**
 * 接受外部数据格式创建世界对象的工厂. 暂时还未实现，用测试方法临时创建一些对象凑合
 */
public class CameraFactory {
    /**
     * 临时测试方法
     */
    public static PlayerControlCamera1 testCreate() {
        return new PlayerControlCamera1(
            40,
            30,
            40,
            30,
            2,
            0.2f,
            5,
            new PlayerControlCamera1.KeyConfig(
                Input.Keys.W,
                Input.Keys.S,
                Input.Keys.A,
                Input.Keys.D,
                Input.Keys.CAPS_LOCK,
                Input.Keys.SHIFT_LEFT
            )
        );
    }
}
