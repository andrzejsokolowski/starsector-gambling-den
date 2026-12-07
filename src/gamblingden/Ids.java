package gamblingden;

/** Shared string constants. Kept in one place so a rename can't drift. */
public class Ids {

    public static final String MOD_ID = "gambling_den";

    /** Bar event id, matching the row in data/campaign/bar_events.csv. */
    public static final String BAR_EVENT_ID = "gd_den";

    /** Vanilla special item id for a hull mod blueprint chip. */
    public static final String MODSPEC = "modspec";

    /** Keys into the sector's persistent data. Plain numbers only, so uninstalling the
     *  mod leaves nothing behind that the save can't read. */
    public static final String KEY_TOKENS = "gd_tokens";
    public static final String KEY_PULLS = "gd_pulls";
    public static final String KEY_WINS = "gd_wins";
    /** Credits paid out as prizes in this save, every game together (a Long). Rule Book - Renewed's Lucky
     *  Streak reads it; keep the key. */
    public static final String KEY_CREDITS_WON = "gd_creditsWon";
    /** Boolean.TRUE while Rule Book - Renewed's Lucky Streak golden level is on: games take no tokens. Rule Book
     *  sets and clears it; keep the key. */
    public static final String KEY_FREE_PLAY = "gd_freePlay";
    public static final String KEY_REELS = "gd_reels";
    public static final String KEY_STAKE = "gd_stake";

    public static final String CONFIG_PATH = "data/config/gambling_den.json";
}
