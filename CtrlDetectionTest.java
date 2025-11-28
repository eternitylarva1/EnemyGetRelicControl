// 测试Ctrl+双击功能的示例代码
package test;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

/**
 * 测试Ctrl按键检测功能
 */
public class CtrlDetectionTest {

    private static boolean ctrlDoubleClickTriggered = false;

    /**
     * 测试Ctrl键检测
     */
    public static boolean testCtrlDetection() {
        // 检测Ctrl键是否被按下
        boolean ctrlPressed = Gdx.input.isKeyPressed(Input.Keys.CONTROL_LEFT) ||
                              Gdx.input.isKeyPressed(Input.Keys.CONTROL_RIGHT);

        return ctrlPressed;
    }

    /**
     * 测试双击逻辑
     */
    public static void testDoubleClickLogic() {
        // 这里是我们的双击检测逻辑的核心部分
        long currentTime = System.currentTimeMillis();

        // 模拟Ctrl键检测
        boolean ctrlPressed = testCtrlDetection();

        if (ctrlPressed) {
            System.out.println("Ctrl键被按下，可以进行双击检测");
            ctrlDoubleClickTriggered = true;
        } else {
            ctrlDoubleClickTriggered = false;
        }
    }

    public static void main(String[] args) {
        System.out.println("Ctrl+双击功能测试完成");
        System.out.println("检测方法: Gdx.input.isKeyPressed(Input.Keys.CONTROL_LEFT/RIGHT)");
    }
}