// SPDX-License-Identifier: GPL-3.0-or-later
package play;

public final class Settings
{
    // misc settings
    public static boolean highlightPreviousMove = true;
    public static boolean blackOnBottom = false;
    public static boolean showBotStatsInHistory = true;

    // history/PGN vars
    public static String eventPGN = "bot test";
    public static boolean restartTimerOnBotGame = true;
    public static boolean addSavedFenInHistory = true;
    public static boolean saveBotStatsDepth = true;
    public static boolean saveBotStatsTime = true;

    // debug menu settings
        // bot
        public static boolean showBotRootScores = false;
        public static boolean exactRootScores = false; // true = exact root score (slower)
        public static boolean showBotPV = true;
        public static boolean showBotTimeLimit = false;
        public static boolean showBotMoveTime = true;
        public static boolean showBotSelfEval = true;
        public static boolean showBotDepthReached = true;
        public static boolean showBotMovesAnalysed = true;

        // standard
        public static boolean showEval = false;
        public static boolean showEvalBreakDown = false;
        public static boolean showGameLength = true;
}
