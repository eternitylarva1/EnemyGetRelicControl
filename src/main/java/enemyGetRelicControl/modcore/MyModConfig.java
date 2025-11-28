package enemyGetRelicControl.modcore;


import basemod.EasyConfigPanel;
import enemyGetRelicControl.helpers.ModHelper;

public class MyModConfig extends EasyConfigPanel {
    public MyModConfig() {
        super(EnemyGetRelicControl.MyModID, ModHelper.makePath(MyModConfig.class.getSimpleName()));
        setNumberRange("NumberStart",1,99);
        setNumberRange("NumberRange",1,99);
    }
public static int NumberStart=1;
    public static int NumberRange=1;
    public static boolean Congyouwangzuo=false;
}
