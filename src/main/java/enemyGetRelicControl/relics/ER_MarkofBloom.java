//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package enemyGetRelicControl.relics;

import EnemiesGetRelicsMod.BasicMod;
import EnemiesGetRelicsMod.EnemyRelicLibrary;
import EnemiesGetRelicsMod.EnemyRelics.AbstractEnemyRelic;
import EnemiesGetRelicsMod.actions.FlashAction;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.UIStrings;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.relics.MagicFlower;
import com.megacrit.cardcrawl.relics.MarkOfTheBloom;

import java.util.ArrayList;

public class ER_MarkofBloom extends AbstractEnemyRelic {
    private static final UIStrings uiStrings;
    public static final String[] TEXT;
    private boolean turn1;
    public static final int HEAL_AMT = 50;

    public ER_MarkofBloom() {
        this(new MarkOfTheBloom()w);
    }

    public ER_MarkofBloom(AbstractRelic baseRelic) {
        super(baseRelic);
    }

    public void atBattleStart() {
        this.turn1 = true;
    }

    public void atTurnStart() {
        if (this.turn1) {
            this.flash();
            this.addToBot(new RelicAboveCreatureAction(this.owner, this));
            this.addToBot(new AbstractGameAction() {
                public void update() {
                    ArrayList<AbstractEnemyRelic> res = EnemyRelicLibrary.tagPool(ER_MarkofBloom.this.owner, EnemyRelicTags.HEAL);
                    if (!res.isEmpty()) {
                        ((AbstractEnemyRelic)res.get(AbstractDungeon.mapRng.random(0, res.size() - 1))).instantObtain(ER_MarkofBloom.this.owner, true);
                    }

                    this.isDone = true;
                }
            });
        }

        this.turn1 = false;
    }

    public void onEquip() {
        this.flash();
        this.addToBot(new RelicAboveCreatureAction(this.owner, this));
        this.addToBot(new AbstractGameAction() {
            public void update() {
                ArrayList<AbstractEnemyRelic> res = EnemyRelicLibrary.tagPool(ER_MarkofBloom.this.owner, EnemyRelicTags.HEAL);
                if (!res.isEmpty()) {
                    ((AbstractEnemyRelic)res.get(AbstractDungeon.mapRng.random(0, res.size() - 1))).instantObtain(ER_MarkofBloom.this.owner, true);
                }

                this.isDone = true;
            }
        });
        this.turn1 = false;
    }

    public int onEnemyHealed(int healAmount) {
        this.addToBot(new FlashAction(this));
        this.addToBot(new RelicAboveCreatureAction(this.owner, this));
        return 0;
    }

    public AbstractEnemyRelic makeCopy() {
        return new ER_MarkofBloom();
    }

    public String getUpdatedDescription() {
        return TEXT[0] + 50 + TEXT[1];
    }

    static {
        uiStrings = CardCrawlGame.languagePack.getUIString(BasicMod.makeID("MagicFlower"));
        TEXT = uiStrings.TEXT;
    }
}
