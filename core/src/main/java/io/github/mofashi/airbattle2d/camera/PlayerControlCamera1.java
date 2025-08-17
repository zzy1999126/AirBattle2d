package io.github.mofashi.airbattle2d.camera;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Matrix4;
import jdk.internal.util.Preconditions;

/**
 * 用户控制移动相机
 */
public class PlayerControlCamera1 {
    private final OrthographicCamera camera;
    private float verticalSpeed;
    private float horizontalSpeed;
    private float zoomSpeed;         // 一秒放大/缩小倍数. 必须大于1
    private float minZoom;
    private float maxZoom;
    public KeyConfig keyConfig;

    public static class KeyConfig {
        public int upKey;
        public int downKey;
        public int leftKey;
        public int rightKey;
        public int zoomInKey;
        public int zoomOutKey;

        public KeyConfig(int upKey,
                         int downKey,
                         int leftKey,
                         int rightKey,
                         int zoomInKey,
                         int zoomOutKey) {
            this.upKey = upKey;
            this.downKey = downKey;
            this.leftKey = leftKey;
            this.rightKey = rightKey;
            this.zoomInKey = zoomInKey;
            this.zoomOutKey = zoomOutKey;
        }
    }

    /**
     * @param viewportWidth 基本宽，缩放后实际视口宽会随之变化
     * @param viewportHeight 基本长，缩放后实际视口长会随之变化
     * @param verticalSpeed 垂直速度，单位为1s移动的距离，缩放后实际速度会随之变化
     * @param horizontalSpeed 水平速度，单位为1s移动的距离，缩放后实际速度会随之变化
     * @param zoomSpeed 缩放速度，单位为1s缩放的比例，注意必须大于1.
     * @param minZoom 最小缩放比例
     * @param maxZoom 最大缩放比例
     * @param keyConfig 按键绑定
     */
    public PlayerControlCamera1(float viewportWidth,
                                float viewportHeight,
                                float verticalSpeed,
                                float horizontalSpeed,
                                float zoomSpeed,
                                float minZoom,
                                float maxZoom,
                                KeyConfig keyConfig) {
        this.camera = new OrthographicCamera(viewportWidth, viewportHeight); // 逻辑单位，不是像素
        camera.position.set(0.f, 0.f, 0.f);
        this.verticalSpeed = verticalSpeed;
        this.horizontalSpeed = horizontalSpeed;

        if (zoomSpeed <= 1) {
            throw new IllegalArgumentException("缩放速度必须大于1！");
        }
        if (minZoom <= 0 || minZoom > 1) {
            throw new IllegalArgumentException("最小缩放比例必须大于0小于等于1！");
        }
        if (maxZoom < 1) {
            throw new IllegalArgumentException("最大缩放比例必须大于等于1！");
        }

        this.zoomSpeed = zoomSpeed;
        this.minZoom = minZoom;
        this.maxZoom = maxZoom;
        this.keyConfig = keyConfig;
    }

    public void step(float dt) {
        // Get speed
        float deltaZoom = (float) Math.exp(Math.log(zoomSpeed) * dt);       // 单帧缩放比
        float zoomedVSpeed = camera.zoom * verticalSpeed;
        float zoomedHSpeed = camera.zoom * horizontalSpeed;

        // update camera
        if(Gdx.input.isKeyPressed(keyConfig.upKey)) camera.position.y += dt * zoomedVSpeed;
        if(Gdx.input.isKeyPressed(keyConfig.downKey)) camera.position.y -= dt * zoomedVSpeed;
        if(Gdx.input.isKeyPressed(keyConfig.leftKey)) camera.position.x -= dt * zoomedHSpeed;
        if(Gdx.input.isKeyPressed(keyConfig.rightKey)) camera.position.x += dt * zoomedHSpeed;

        // 缩放
        if(Gdx.input.isKeyPressed(keyConfig.zoomInKey)) camera.zoom /= deltaZoom;
        if(Gdx.input.isKeyPressed(keyConfig.zoomOutKey)) camera.zoom *= deltaZoom;
        camera.zoom = MathUtils.clamp(camera.zoom, minZoom, maxZoom);

        camera.update();
    }

    /**
     * 获取view和projection组合矩阵
     */
    public Matrix4 combined() {
        return camera.combined;
    }

}
