package com.nihon.kana;

import java.util.ArrayList;
import java.util.List;

/**
 * 日本50音資料類別
 * 包含平假名(ひらがな)和片假名(カタカナ)以及對應的羅馬拼音
 */
public class KanaData {

    /**
     * 假名類型枚舉
     */
    public enum KanaType {
        HIRAGANA_BASIC("平假名 - 清音"),
        HIRAGANA_DAKUTEN("平假名 - 濁音"),
        HIRAGANA_HANDAKUTEN("平假名 - 半濁音"),
        KATAKANA_BASIC("片假名 - 清音"),
        KATAKANA_DAKUTEN("片假名 - 濁音"),
        KATAKANA_HANDAKUTEN("片假名 - 半濁音"),
        ALL("全部");

        private final String displayName;

        KanaType(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }
    }

    /**
     * 假名項目類別
     */
    public static class KanaItem {
        private final String kana;
        private final String romaji;

        public KanaItem(String kana, String romaji) {
            this.kana = kana;
            this.romaji = romaji;
        }

        public String getKana() {
            return kana;
        }

        public String getRomaji() {
            return romaji;
        }
    }

    // 平假名 - 清音
    private static final KanaItem[] HIRAGANA_BASIC = {
        new KanaItem("あ", "a"), new KanaItem("い", "i"), new KanaItem("う", "u"), new KanaItem("え", "e"), new KanaItem("お", "o"),
        new KanaItem("か", "ka"), new KanaItem("き", "ki"), new KanaItem("く", "ku"), new KanaItem("け", "ke"), new KanaItem("こ", "ko"),
        new KanaItem("さ", "sa"), new KanaItem("し", "shi"), new KanaItem("す", "su"), new KanaItem("せ", "se"), new KanaItem("そ", "so"),
        new KanaItem("た", "ta"), new KanaItem("ち", "chi"), new KanaItem("つ", "tsu"), new KanaItem("て", "te"), new KanaItem("と", "to"),
        new KanaItem("な", "na"), new KanaItem("に", "ni"), new KanaItem("ぬ", "nu"), new KanaItem("ね", "ne"), new KanaItem("の", "no"),
        new KanaItem("は", "ha"), new KanaItem("ひ", "hi"), new KanaItem("ふ", "fu"), new KanaItem("へ", "he"), new KanaItem("ほ", "ho"),
        new KanaItem("ま", "ma"), new KanaItem("み", "mi"), new KanaItem("む", "mu"), new KanaItem("め", "me"), new KanaItem("も", "mo"),
        new KanaItem("や", "ya"), new KanaItem("ゆ", "yu"), new KanaItem("よ", "yo"),
        new KanaItem("ら", "ra"), new KanaItem("り", "ri"), new KanaItem("る", "ru"), new KanaItem("れ", "re"), new KanaItem("ろ", "ro"),
        new KanaItem("わ", "wa"), new KanaItem("を", "wo"), new KanaItem("ん", "n")
    };

    // 平假名 - 濁音
    private static final KanaItem[] HIRAGANA_DAKUTEN = {
        new KanaItem("が", "ga"), new KanaItem("ぎ", "gi"), new KanaItem("ぐ", "gu"), new KanaItem("げ", "ge"), new KanaItem("ご", "go"),
        new KanaItem("ざ", "za"), new KanaItem("じ", "ji"), new KanaItem("ず", "zu"), new KanaItem("ぜ", "ze"), new KanaItem("ぞ", "zo"),
        new KanaItem("だ", "da"), new KanaItem("ぢ", "ji"), new KanaItem("づ", "zu"), new KanaItem("で", "de"), new KanaItem("ど", "do"),
        new KanaItem("ば", "ba"), new KanaItem("び", "bi"), new KanaItem("ぶ", "bu"), new KanaItem("べ", "be"), new KanaItem("ぼ", "bo")
    };

    // 平假名 - 半濁音
    private static final KanaItem[] HIRAGANA_HANDAKUTEN = {
        new KanaItem("ぱ", "pa"), new KanaItem("ぴ", "pi"), new KanaItem("ぷ", "pu"), new KanaItem("ぺ", "pe"), new KanaItem("ぽ", "po")
    };

    // 片假名 - 清音
    private static final KanaItem[] KATAKANA_BASIC = {
        new KanaItem("ア", "a"), new KanaItem("イ", "i"), new KanaItem("ウ", "u"), new KanaItem("エ", "e"), new KanaItem("オ", "o"),
        new KanaItem("カ", "ka"), new KanaItem("キ", "ki"), new KanaItem("ク", "ku"), new KanaItem("ケ", "ke"), new KanaItem("コ", "ko"),
        new KanaItem("サ", "sa"), new KanaItem("シ", "shi"), new KanaItem("ス", "su"), new KanaItem("セ", "se"), new KanaItem("ソ", "so"),
        new KanaItem("タ", "ta"), new KanaItem("チ", "chi"), new KanaItem("ツ", "tsu"), new KanaItem("テ", "te"), new KanaItem("ト", "to"),
        new KanaItem("ナ", "na"), new KanaItem("ニ", "ni"), new KanaItem("ヌ", "nu"), new KanaItem("ネ", "ne"), new KanaItem("ノ", "no"),
        new KanaItem("ハ", "ha"), new KanaItem("ヒ", "hi"), new KanaItem("フ", "fu"), new KanaItem("ヘ", "he"), new KanaItem("ホ", "ho"),
        new KanaItem("マ", "ma"), new KanaItem("ミ", "mi"), new KanaItem("ム", "mu"), new KanaItem("メ", "me"), new KanaItem("モ", "mo"),
        new KanaItem("ヤ", "ya"), new KanaItem("ユ", "yu"), new KanaItem("ヨ", "yo"),
        new KanaItem("ラ", "ra"), new KanaItem("リ", "ri"), new KanaItem("ル", "ru"), new KanaItem("レ", "re"), new KanaItem("ロ", "ro"),
        new KanaItem("ワ", "wa"), new KanaItem("ヲ", "wo"), new KanaItem("ン", "n")
    };

    // 片假名 - 濁音
    private static final KanaItem[] KATAKANA_DAKUTEN = {
        new KanaItem("ガ", "ga"), new KanaItem("ギ", "gi"), new KanaItem("グ", "gu"), new KanaItem("ゲ", "ge"), new KanaItem("ゴ", "go"),
        new KanaItem("ザ", "za"), new KanaItem("ジ", "ji"), new KanaItem("ズ", "zu"), new KanaItem("ゼ", "ze"), new KanaItem("ゾ", "zo"),
        new KanaItem("ダ", "da"), new KanaItem("ヂ", "ji"), new KanaItem("ヅ", "zu"), new KanaItem("デ", "de"), new KanaItem("ド", "do"),
        new KanaItem("バ", "ba"), new KanaItem("ビ", "bi"), new KanaItem("ブ", "bu"), new KanaItem("ベ", "be"), new KanaItem("ボ", "bo")
    };

    // 片假名 - 半濁音
    private static final KanaItem[] KATAKANA_HANDAKUTEN = {
        new KanaItem("パ", "pa"), new KanaItem("ピ", "pi"), new KanaItem("プ", "pu"), new KanaItem("ペ", "pe"), new KanaItem("ポ", "po")
    };

    /**
     * 根據類型取得假名列表
     */
    public List<KanaItem> getKanaByType(KanaType type) {
        List<KanaItem> result = new ArrayList<>();

        switch (type) {
            case HIRAGANA_BASIC:
                for (KanaItem item : HIRAGANA_BASIC) result.add(item);
                break;
            case HIRAGANA_DAKUTEN:
                for (KanaItem item : HIRAGANA_DAKUTEN) result.add(item);
                break;
            case HIRAGANA_HANDAKUTEN:
                for (KanaItem item : HIRAGANA_HANDAKUTEN) result.add(item);
                break;
            case KATAKANA_BASIC:
                for (KanaItem item : KATAKANA_BASIC) result.add(item);
                break;
            case KATAKANA_DAKUTEN:
                for (KanaItem item : KATAKANA_DAKUTEN) result.add(item);
                break;
            case KATAKANA_HANDAKUTEN:
                for (KanaItem item : KATAKANA_HANDAKUTEN) result.add(item);
                break;
            case ALL:
                for (KanaItem item : HIRAGANA_BASIC) result.add(item);
                for (KanaItem item : HIRAGANA_DAKUTEN) result.add(item);
                for (KanaItem item : HIRAGANA_HANDAKUTEN) result.add(item);
                for (KanaItem item : KATAKANA_BASIC) result.add(item);
                for (KanaItem item : KATAKANA_DAKUTEN) result.add(item);
                for (KanaItem item : KATAKANA_HANDAKUTEN) result.add(item);
                break;
        }

        return result;
    }
}

