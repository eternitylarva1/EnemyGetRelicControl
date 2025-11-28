package enemyGetRelicControl.modcore;


import EnemiesGetRelicsMod.EnemyRelicLibrary;
import EnemiesGetRelicsMod.EnemyRelics.AbstractEnemyRelic;
import EnemiesGetRelicsMod.EnemyRelics.ER_MagicFlower;
import EnemiesGetRelicsMod.EnemyRelics.ER_TungstenRod;
import EnemiesGetRelicsMod.actions.AddRelicAction;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.helpers.ImageMaster;
import com.megacrit.cardcrawl.localization.UIStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import basemod.*;
import basemod.helpers.RelicType;
import basemod.interfaces.*;
import com.badlogic.gdx.Gdx;
import com.evacipated.cardcrawl.modthespire.lib.SpireConfig;
import com.evacipated.cardcrawl.modthespire.lib.SpireInitializer;
import com.google.gson.Gson;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.Keyword;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.localization.RelicStrings;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.relics.MarkOfTheBloom;
import com.megacrit.cardcrawl.rooms.AbstractRoom;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;


import static EnemiesGetRelicsMod.BasicMod.modID;
import static com.megacrit.cardcrawl.core.Settings.language;
import static com.megacrit.cardcrawl.core.Settings.seed;


@SpireInitializer
public class EnemyGetRelicControl implements StartActSubscriber,PostDungeonInitializeSubscriber,PostInitializeSubscriber,EditKeywordsSubscriber,OnStartBattleSubscriber, PostBattleSubscriber , EditStringsSubscriber, EditRelicsSubscriber,OnPlayerTurnStartSubscriber { // 实现接口
    public EnemyGetRelicControl() {
        BaseMod.subscribe(this); // 告诉basemod你要订阅事件
    }
    public static int turn=0;
    public static final String MyModID = "enemyGetRelicControl";
    ModPanel settingsPanel = new ModPanel();
    public static SpireConfig config;
    public static boolean hasselected=false;
    public static boolean isfakefire;
    public static HashMap<Integer,Boolean> firemap=new HashMap<>();

    public static void initialize() throws IOException {

        new EnemyGetRelicControl();


    }

    // 当basemod开始注册mod卡牌时，便会调用这个函数

    @Override
    public void receiveStartAct() {

    }

    @Override
    public void receiveEditRelics() {

    }

    @Override
    public void receiveEditStrings() {
        String lang;
        if (language == Settings.GameLanguage.ZHS) {
            lang = "ZHS"; // 如果语言设置为简体中文，则加载ZHS文件夹的资源
        } else {
            lang = "ENG"; // 如果没有相应语言的版本，默认加载英语
        }
    BaseMod.loadCustomStringsFile(RelicStrings.class, "enemyGetRelicControl/localization/" + lang + "/relics.json");
        BaseMod.loadCustomStringsFile(PowerStrings.class, "enemyGetRelicControl/localization/" + lang + "/powers.json");
        BaseMod.loadCustomStringsFile(UIStrings.class, "enemyGetRelicControl/localization/" + lang + "/ui.json");
    }
    public static float getYPos(float y) {
        return Settings.HEIGHT/(2160/y);
    }
    public static float getXPos(float x) {
        return Settings.WIDTH/(3840/x);
    }
    ArrayList<AbstractEnemyRelic> nonBossOptions = new ArrayList();;
    @Override
    public void receivePostInitialize() {
        nonBossOptions.addAll(EnemyRelicLibrary.pool);
        nonBossOptions.addAll(EnemyRelicLibrary.bossList);
        for (AbstractEnemyRelic relic:nonBossOptions){
            BaseMod.addRelic(relic,RelicType.SHARED);
        }
        BaseMod.registerModBadge(ImageMaster.loadImage("enemyGetRelicControl/images/relics/img.png"),MyModID,"Dieyou", "敌人将获得你的第一个获得的有效遗物（设置里可以调整范围和数量）", new MyModConfig());

    }




    @Override
    public void receiveOnBattleStart(AbstractRoom abstractRoom) {

        for (AbstractMonster monster : AbstractDungeon.getCurrRoom().monsters.monsters) {

            AbstractDungeon.actionManager.addToTop(new AbstractGameAction() {
                int relicadded=0;
                @Override
                public void update() {
                    List<AbstractRelic> TureRelics = new ArrayList<>(AbstractDungeon.player.relics);
                    if(MyModConfig.Congyouwangzuo) {
                        Collections.reverse(TureRelics);
                    }
                    for (AbstractRelic playerrelic:TureRelics){
                        if (AbstractDungeon.player.relics.indexOf(playerrelic)<MyModConfig.NumberStart-1){
                            System.out.println(playerrelic.relicId+AbstractDungeon.player.relics.indexOf(playerrelic));
                            continue;

                        }
                        if (relicadded>=MyModConfig.NumberRange){
                            continue;
                        }
                    for(AbstractEnemyRelic relic:nonBossOptions){
                           if (relic.baseRelic.relicId==playerrelic.relicId){
                                AbstractEnemyRelic copy=relic.makeCopy();
                               copy.instantObtain(monster,false);
                               copy.atBattleStart();
                               relicadded++;
                               break;
                           }
                       }
                    }
                    isDone=true;
                }
            });
        }


    }
    

    @Override
    public void receiveEditKeywords() {
        Gson gson = new Gson();
        String lang = "ENG";
        if (language == Settings.GameLanguage.ZHS) {
            lang = "ZHS";
        }

        String json = Gdx.files.internal("enemyGetRelicControl/localization/" + lang + "/keywords.json")
                .readString(String.valueOf(StandardCharsets.UTF_8));
        Keyword[] keywords = gson.fromJson(json, Keyword[].class);

    }

    @Override
    public void receiveOnPlayerTurnStart() {


    }

    @Override
    public void receivePostBattle(AbstractRoom abstractRoom) {

    }



    @Override
    public void receivePostDungeonInitialize() {
    }
}