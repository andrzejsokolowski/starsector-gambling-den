package gamblingden.economy;

import java.util.Map;

import com.fs.starfarer.api.Global;

import gamblingden.Config;
import gamblingden.Ids;

/**
 * The player's tokens, their record at the machine, and how they like it set up.
 *
 * Everything is stored as a plain Integer in the sector's persistent data rather than as a
 * saved object of our own, so removing the mod leaves nothing in the save that the game
 * cannot read back.
 */
public class TokenBank {

    private static int get(String key) {
        Map<String, Object> data = Global.getSector().getPersistentData();
        Object o = data.get(key);
        if (o instanceof Number) return (int) Math.max(0L, Math.min(Integer.MAX_VALUE, ((Number) o).longValue()));
        return 0;
    }

    private static void set(String key, int value) {
        Global.getSector().getPersistentData().put(key, value);
    }

    public static int getTokens() {
        return get(Ids.KEY_TOKENS);
    }

    public static int addTokens(int amount) {
        int paid = Math.max(0, Math.min(amount, Integer.MAX_VALUE - getTokens()));
        set(Ids.KEY_TOKENS, getTokens() + paid);
        return paid;
    }

    /** Balance the games see in free play: large, with room left below Integer.MAX_VALUE for payouts. */
    private static final int FREE_PLAY_BALANCE = 1000000000;

    /** True while the save's free play flag is set (Rule Book - Renewed's Lucky Streak golden level). */
    public static boolean isFreePlay() {
        return Boolean.TRUE.equals(Global.getSector().getPersistentData().get(Ids.KEY_FREE_PLAY));
    }

    /** Whether a game costing this many tokens can start: always in free play. */
    public static boolean canAfford(long cost) {
        return isFreePlay() || getTokens() >= cost;
    }

    /** The balance a game checks its bets against: the tokens, or a large number in free play. */
    public static int playableBalance() {
        return isFreePlay() ? Math.max(getTokens(), FREE_PLAY_BALANCE) : getTokens();
    }

    /** Takes the tokens if they are there. Returns false and takes nothing if they are not. In free play it takes nothing and returns true. */
    public static boolean spendTokens(int amount) {
        if (amount <= 0) return false;
        if (isFreePlay()) return true;
        if (getTokens() < amount) return false;
        set(Ids.KEY_TOKENS, getTokens() - amount);
        return true;
    }

    public static void recordPull(boolean won) {
        set(Ids.KEY_PULLS, (int) Math.min(Integer.MAX_VALUE, (long) get(Ids.KEY_PULLS) + 1));
        if (won) set(Ids.KEY_WINS, (int) Math.min(Integer.MAX_VALUE, (long) get(Ids.KEY_WINS) + 1));
    }

    /** Adds credits paid out as a prize to the save's running total (a plain Long, see Ids.KEY_CREDITS_WON). */
    public static void recordCreditsWon(long amount) {
        if (amount <= 0) return;
        Map<String, Object> data = Global.getSector().getPersistentData();
        Object o = data.get(Ids.KEY_CREDITS_WON);
        long before = o instanceof Number ? Math.max(0L, ((Number) o).longValue()) : 0L;
        data.put(Ids.KEY_CREDITS_WON, before > Long.MAX_VALUE - amount ? Long.MAX_VALUE : before + amount);
    }

    public static int getTotalPulls() {
        return get(Ids.KEY_PULLS);
    }

    public static int getTotalWins() {
        return get(Ids.KEY_WINS);
    }

    /** How the player last left the machine set up. */
    public static int getReels() {
        int reels = get(Ids.KEY_REELS);
        if (reels < 1) reels = Config.REELS_DEFAULT;
        return Math.min(Config.REELS_MAX, Math.max(1, reels));
    }

    public static void setReels(int reels) {
        set(Ids.KEY_REELS, Math.min(Config.REELS_MAX, Math.max(1, reels)));
    }

    public static int getStake() {
        int stake = get(Ids.KEY_STAKE);
        return Math.min(Config.STAKE_COUNT - 1, Math.max(0, stake));
    }

    public static void setStake(int stake) {
        set(Ids.KEY_STAKE, Math.min(Config.STAKE_COUNT - 1, Math.max(0, stake)));
    }

}
